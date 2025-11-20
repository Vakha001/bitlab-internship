package kz.bitlab.springboot.Main.repositories;


import kz.bitlab.springboot.Main.entity.UploadFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FileRepository extends JpaRepository<UploadFile,Long> {
}
