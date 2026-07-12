package com.mapping.service;

import com.mapping.dto.CourseDTO;
import com.mapping.dto.StudentDTO;
import com.mapping.exception.CourseNotFoundException;
import com.mapping.exception.StudentNotFoundException;

public interface StudentService {
    void saveStudent(StudentDTO studentDTO);

    StudentDTO findStudent(int studentId) throws StudentNotFoundException;

    StudentDTO findStudentWithCourse(int studentId) throws StudentNotFoundException;

    void updateCourserDetails(int studentId, int courseId, String courseName) throws StudentNotFoundException;

    void deleteStudent(int studentId) throws StudentNotFoundException;

    void addCourse(int studentId, CourseDTO courseDTO) throws StudentNotFoundException;

    void deleteCourse(int studentId, int courseId) throws StudentNotFoundException, CourseNotFoundException;
}
