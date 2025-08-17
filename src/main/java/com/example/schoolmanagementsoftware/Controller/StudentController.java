package com.example.schoolmanagementsoftware.Controller;

import com.example.schoolmanagementsoftware.Model.Student;
import com.example.schoolmanagementsoftware.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllStudents(){
        return ResponseEntity.status(HttpStatus.OK.value()).body(studentService.getAllStudents());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student){
        studentService.addStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body("Student added successfully");
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@RequestBody @Valid Student student, @PathVariable Integer id){
        studentService.updateStudent(student, id);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Student updated successfully");
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Student deleted successfully");
    }

    @PutMapping("/assign/course/{course_id}/{student_id}")
    public ResponseEntity<?> assignCourseToStudent(@PathVariable Integer student_id, @PathVariable Integer course_id){
        studentService.assignCourseToStudent(student_id, course_id);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Student assigned to course successfully");
    }
    @PutMapping("/change-major/{student_id}/{major}")
    public ResponseEntity<?> changeStudentMajor(@PathVariable Integer student_id,@PathVariable String major){
        studentService.changeStudentMajor(student_id, major);
        return ResponseEntity.status(HttpStatus.OK.value()).body("Student major changed successfully");
    }

}
