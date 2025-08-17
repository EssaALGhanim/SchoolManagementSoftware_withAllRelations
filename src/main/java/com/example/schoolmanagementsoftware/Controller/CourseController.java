package com.example.schoolmanagementsoftware.Controller;

import com.example.schoolmanagementsoftware.Api.ApiResponse;
import com.example.schoolmanagementsoftware.Model.Course;
import com.example.schoolmanagementsoftware.Model.Student;
import com.example.schoolmanagementsoftware.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/course")
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(courseService.getAllCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course) {
        courseService.addCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@RequestBody @Valid Course course,@PathVariable Integer id) {
        courseService.updateCourse(course, id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Course updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id) {
        courseService.deleteCourse(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Course deleted successfully"));
    }

    @PostMapping("/assign/teacher")
    public ResponseEntity<?> assignTeacherToCourse(Integer course_id, Integer teacher_id) {
        courseService.assignTeacherToCourse(course_id, teacher_id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Teacher assigned to course successfully"));
    }

   @GetMapping("/get/teacher/{id}")
    public ResponseEntity<?> getAllTeachersOfCourse(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK.value()).body(courseService.getAllTeachersOfCourse(id));
    }

    @GetMapping("/get/students/{id}")
    public ResponseEntity<?> getStudentsInCourse(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK.value()).body(courseService.getStudentsInCourse(id));
    }



}
