package com.example.student_management;



import org.springframework.data.jpa.repository.JpaRepository;

import model.Student;


public interface StudentRepository extends JpaRepository<Student, Long> {
}