package com.springjpa.jpa.repository;

import com.springjpa.jpa.entity.Course;
import com.springjpa.jpa.entity.CourseMaterial;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CourseMaterialRepositoryTest {
    @Autowired
    private CourseMaterialRepository repository;

    @Test
    public void SaveCourseMaterial() {

        Course course =
                Course.builder()
                        .title(".com")
                        .credit(6)
                        .build();
        CourseMaterial courseMaterial =
                CourseMaterial.builder()
                        .url("www.sgadcms.com")
                        .course(course)
                        .build();

        repository.save(courseMaterial);
    }
public  void  printAllCourseMaterials(){
    List<CourseMaterial> courseMaterials = repository.findAll();
    System.out.println("courseMaterials = "+ courseMaterials);
}
}