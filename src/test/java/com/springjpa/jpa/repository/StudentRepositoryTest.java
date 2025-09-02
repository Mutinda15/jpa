package com.springjpa.jpa.repository;

import com.springjpa.jpa.entity.Guardian;
import com.springjpa.jpa.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    public void saveStudent() {
        Guardian guardian = Guardian.builder()
                .name("Bottas")
                .email("perez@gmail.com")
                .mobile("2547000000")
                .build();

        Student student = Student.builder()
                .emailId("mutindashadrack15@gmail.com")
                .firstname("Shadrack")
                .lastname("Mutinda")
                .guardian(guardian)
                .build();

        studentRepository.save(student);
    }

    @Test
    public void saveStudentWithGuardian() {
        Guardian guardian = Guardian.builder()
                .name("Hamilton")
                .email("hamilton@gmail.com")
                .mobile("254711111111")
                .build();

        Student student = Student.builder()
                .firstname("Bertha")
                .lastname("Muthoni")
                .emailId("bertha@gmail.com")
                .guardian(guardian)
                .build();

        studentRepository.save(student);
    }

    @Test
    public void printAllStudent() {
        List<Student> studentList = studentRepository.findAll();
        System.out.println("studentList = " + studentList);
    }

    @Test
    public void printStudentByFirstName() {
        List<Student> students = studentRepository.findByFirstname("Shadrack");
        System.out.println("students = " + students);
    }

    @Test
    public void printStudentByFirstNameContaining() {
        List<Student> students = studentRepository.findByFirstnameContaining("sh");
        System.out.println("students = " + students);
    }

    @Test
    public void printStudentBasedOnGuardianName() {
        List<Student> students = studentRepository.findByGuardian_Name("Hamilton");
        System.out.println("students = " + students);
    }

    @Test
    public  void printgetStudentByEmailAddress(){
       Student student =
               studentRepository.getStudentByEmailAddress(
                       "mutindashadrack15@gmail.com"
               );
        System.out.println(" student = " + student);

    }
}
