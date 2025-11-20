package kz.bitlab.springboot.Main.controller;


import kz.bitlab.springboot.Main.dtos.FileDTO;
import kz.bitlab.springboot.Main.service.impl.FileServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/file")
public class FileController {

    private final FileServiceImpl fileServiceImpl;

    @PostMapping(value = "/upload")
    public String upload(@RequestParam("file") MultipartFile file, @RequestParam("lesson_id") Long lessonId){
        return fileServiceImpl.uploadFile(file, lessonId);
    }


    @GetMapping(value = "/download/{file}")
    public ResponseEntity<ByteArrayResource> download(@PathVariable("file") String fileName){
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+fileName+"\"")
                .body(fileServiceImpl.downloadFile(fileName));
    }


    @GetMapping(value = "/list")

    public List<FileDTO> getFileList(){

        return fileServiceImpl.getFileList();

    }

}
