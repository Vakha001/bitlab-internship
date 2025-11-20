package kz.bitlab.springboot.Main.service;

import kz.bitlab.springboot.Main.dtos.FileDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileService {

    String uploadFile(MultipartFile file);

    void downloadFile(String fileName);

    List<FileDTO> getFileList();
}
