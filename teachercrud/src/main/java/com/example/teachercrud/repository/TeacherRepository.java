package com.example.teachercrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.teachercrud.model.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
