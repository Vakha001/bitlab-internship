package kz.bitlab.springboot.Main.mapper;


import kz.bitlab.springboot.Main.dtos.FileDTO;
import kz.bitlab.springboot.Main.entity.UploadFile;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FileMapper {


    FileDTO toDto(UploadFile uploadFile);

    UploadFile toEntity(FileDTO fileDTO);

    List<FileDTO> toDtoList(List<UploadFile> uploadFiles);
}
