
package com.example.studentcrud.controller;

import com.example.studentcrud.model.Student;
import com.example.studentcrud.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/students")
public class StudentController {

 private final StudentService service;

 public StudentController(StudentService service){
  this.service = service;
 }

 @PostMapping
 public ResponseEntity<Student> add(@RequestBody Student s){
  return ResponseEntity.ok(service.addStudent(s));
 }

 @GetMapping
 public ResponseEntity<List<Student>> getAll(){
  return ResponseEntity.ok(service.getAllStudents());
 }

 @PutMapping("/{id}")
 public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student s){
  return ResponseEntity.ok(service.updateStudent(id,s));
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> delete(@PathVariable Long id){
  service.deleteStudent(id);
  return ResponseEntity.noContent().build();
 }
}
