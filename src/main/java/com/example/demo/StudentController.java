package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class StudentController {

   List<Student> students=new ArrayList<>();
    @PostMapping("/poststud")
    public String poststud(@RequestBody Student student) {
        students.add(student);
        return "Student added successfully";
    }
    @GetMapping("/getstud")
    public List<Student> getstud(){
        return students;
    }
    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {

        students.removeIf(s -> s.getId() == id);
        return "Student deleted";
    }
}