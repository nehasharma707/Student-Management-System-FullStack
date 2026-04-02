package com.student.student_management;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    // 🔥 SEARCH SUPPORT
    List<Student> findByNameContainingIgnoreCase(String name);
}