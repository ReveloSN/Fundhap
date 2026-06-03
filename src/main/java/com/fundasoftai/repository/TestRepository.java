package com.fundasoftai.repository;

import com.fundasoftai.model.Test;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TestRepository extends MongoRepository<Test, String> {

    List<Test> findByActivo(Boolean activo);

    List<Test> findByArea(String area);
}
