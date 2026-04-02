package com.student.student_management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@RestController
@RequestMapping("/students")
@CrossOrigin
public class StudentController {

    @Autowired
    private StudentRepository repo;

    // ✅ ADD student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repo.save(student);
    }

    // ✅ GET all students
    @GetMapping
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // ✅ GET student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // ✅ UPDATE student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {

        return repo.findById(id).map(student -> {
            student.setName(updatedStudent.getName());
            return repo.save(student);
        }).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // ✅ DELETE student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        if (!repo.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }

        repo.deleteById(id);
        return "Student deleted successfully!";
    }

    // 🔥 PAGINATION
    @GetMapping("/paged")
    public Page<Student> getStudentsPaged(
            @RequestParam int page,
            @RequestParam int size) {

        return repo.findAll(PageRequest.of(page, size));
    }

    // 🔥 SORTING
    @GetMapping("/sorted")
    public List<Student> getSortedStudents(@RequestParam String field) {
        return repo.findAll(Sort.by(field));
    }

    // 🔥 SEARCH
    @GetMapping("/search")
    public List<Student> searchStudents(@RequestParam String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    // 🔥 COUNT
    @GetMapping("/count")
    public long getStudentCount() {
        return repo.count();
    }

    // 🔥 EXISTS CHECK
    @GetMapping("/exists/{id}")
    public boolean existsStudent(@PathVariable int id) {
        return repo.existsById(id);
    }

    // 🔥 DELETE ALL
    @DeleteMapping("/deleteAll")
    public String deleteAllStudents() {
        repo.deleteAll();
        return "All students deleted!";
    }
}