package com.example.teachercrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.teachercrud.model.Teacher;
import com.example.teachercrud.repository.TeacherRepository;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherRepository teacherRepository;

    // POST /teachers
    @PostMapping
    public Teacher addTeacher(@RequestBody Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    // GET /teachers
    @GetMapping
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    // PUT /teachers/{id}
    @PutMapping("/{id}")
    public Teacher updateTeacher(@PathVariable Long id,
                                 @RequestBody Teacher updatedTeacher) {

        Teacher teacher = teacherRepository.findById(id).orElseThrow();
        teacher.setName(updatedTeacher.getName());
        teacher.setSubject(updatedTeacher.getSubject());
        return teacherRepository.save(teacher);
    }

    // DELETE /teachers/{id}
    @DeleteMapping("/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        teacherRepository.deleteById(id);
        return "Teacher deleted successfully";
    }
}
