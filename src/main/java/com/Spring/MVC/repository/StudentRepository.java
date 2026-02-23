package com.Spring.MVC.repository;

import com.Spring.MVC.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// JpaRepository provides save(), findAll(), findById() automatically
public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsById(long id);
}
