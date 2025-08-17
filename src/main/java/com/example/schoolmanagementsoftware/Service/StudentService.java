package com.example.schoolmanagementsoftware.Service;


import com.example.schoolmanagementsoftware.Api.ApiException;
import com.example.schoolmanagementsoftware.Model.Course;
import com.example.schoolmanagementsoftware.Model.Student;
import com.example.schoolmanagementsoftware.Repository.CourseRepository;
import com.example.schoolmanagementsoftware.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
    public void addStudent(Student student){
        studentRepository.save(student);
    }
    public void updateStudent(Student student, Integer id){
        Student oldStudent = studentRepository.findStudentById(id);
        if (oldStudent == null){
            throw new ApiException("Student not found");
        }
        oldStudent.setAge(student.getAge());
        oldStudent.setName(student.getName());
        oldStudent.setMajor(student.getMajor());
        studentRepository.save(oldStudent);
    }

    public void deleteStudent(Integer id){
        Student oldStudent = studentRepository.findStudentById(id);
        if (oldStudent == null){
            throw new ApiException("Student not found");
        }
        studentRepository.delete(oldStudent);
    }

    public void assignCourseToStudent(Integer student_id, Integer course_id){
        Student student = studentRepository.findStudentById(student_id);
        Course course = courseRepository.findCourseById(course_id);
        if (student == null || course == null){
            throw new ApiException("Student or Course not found");
        }
        student.getCourses().add(course);
        course.getStudents().add(student);
        courseRepository.save(course);
        studentRepository.save(student);
    }

    public void changeStudentMajor(Integer student_id, String major){
        Student student = studentRepository.findStudentById(student_id);
        if (student == null){
            throw new ApiException("Student not found");
        }
        student.setCourses(null);
        student.setMajor(major);
        studentRepository.save(student);
    }


}
