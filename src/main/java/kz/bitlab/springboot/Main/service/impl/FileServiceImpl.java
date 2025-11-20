package kz.bitlab.springboot.Main.service.impl;


import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import kz.bitlab.springboot.Main.dtos.FileDTO;
import kz.bitlab.springboot.Main.entity.Lesson;
import kz.bitlab.springboot.Main.entity.UploadFile;
import kz.bitlab.springboot.Main.mapper.FileMapper;
import kz.bitlab.springboot.Main.repositories.FileRepository;
import kz.bitlab.springboot.Main.repositories.LessonRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileServiceImpl {


    private final LessonRepository lessonRepository;
    private final MinioClient  minioClient;
    private final FileRepository fileRepository;
    private final FileMapper fileMapper;

    @Value("${minio.bucket}")
    private String bucket;

    public String uploadFile(MultipartFile file, Long lessonId) {

        try {

            UploadFile uploadFile = new UploadFile();
            uploadFile.setFileSize(file.getSize());
            uploadFile.setMimeType(file.getContentType());
            uploadFile.setName(file.getOriginalFilename());

            Optional<Lesson> lesson = lessonRepository.findById(lessonId);

            if (lesson.isPresent()) {
                uploadFile.setLesson(lesson.get());
            } else {
                throw new RuntimeException("Lesson not found");
            }


            uploadFile = fileRepository.save(uploadFile);


            String fileName = DigestUtils.sha1Hex(uploadFile.getId() + " My_file") + "." + FilenameUtils.getExtension(file.getOriginalFilename());

            if (uploadFile.getId() != null) {

                uploadFile.setUrl(fileName);


                minioClient.putObject(
                        PutObjectArgs
                                .builder()
                                .bucket(bucket)
                                .object(fileName)
                                .stream(file.getInputStream(), file.getSize(), -1)
                                .contentType(file.getContentType())
                                .build()
                );

                fileRepository.save(uploadFile);

                return "File uploaded successfully";

            }


            }catch(Exception e){
                log.error(e.getMessage());
            }

            return "Some errors on uploading file";


    }


    public ByteArrayResource downloadFile(String url){

        try{

            GetObjectArgs getObjectArgs = GetObjectArgs
                    .builder()
                    .bucket(bucket)
                    .object(url)
                    .build();

            InputStream stream = minioClient.getObject(getObjectArgs);
            byte[] byteArray = IOUtils.toByteArray(stream);
            stream.close();

            return new ByteArrayResource(byteArray);

        }catch (Exception e){
            log.error("Error downloading file",e);
        }

        return null;
    }

    public List<FileDTO> getFileList(){
        return fileMapper.toDtoList(fileRepository.findAll());
    }

}
