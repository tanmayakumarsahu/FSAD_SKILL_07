package com.fsad.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fsad.student.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}