package com.mapping.service.impl;

import com.mapping.dto.CourseDTO;
import com.mapping.dto.StudentDTO;
import com.mapping.entity.Course;
import com.mapping.entity.Student;
import com.mapping.exception.CourseNotFoundException;
import com.mapping.exception.StudentNotFoundException;
import com.mapping.repository.StudentRepository;
import com.mapping.repository.impl.StudentRepositoryImpl;
import com.mapping.service.StudentService;
import com.mapping.util.MapperUtil;

import java.util.Objects;

public class StudentServiceImpl implements StudentService {

    private static StudentRepository studentRepository;

    public StudentServiceImpl() {
        studentRepository = new StudentRepositoryImpl();
    }

    @Override
    public void saveStudent(StudentDTO studentDTO) {
        Student student = MapperUtil.convertStudentDtoToEntity(studentDTO);
        studentRepository.saveStudent(student);
    }

    @Override
    public StudentDTO findStudent(int studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }
        return MapperUtil.convertStudentEntityToDtoWithoutCourse(student);
    }

    @Override
    public StudentDTO findStudentWithCourse(int studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }
        return MapperUtil.convertStudentEntityToDto(student);
    }

    @Override
    public void updateCourserDetails(int studentId, int courseId, String courseName) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found");
        }
        studentRepository.updateCourseDetails(studentId,courseId, courseName);
    }

    @Override
    public void deleteStudent(int studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found");
        }
        studentRepository.deleteStudent(studentId);
    }

    @Override
    public void addCourse(int studentId, CourseDTO courseDTO) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found");
        }
        Course course=MapperUtil.convertCourseDtoToEntity(courseDTO);
        course.setStudent(student);
        studentRepository.addCourse(studentId,course);
    }

    @Override
    public void deleteCourse(int studentId, int courseId) throws StudentNotFoundException, CourseNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found");
        }else if (Objects.isNull(student.getCourseList().stream().filter(course ->courseId==course.getId() ).findFirst().isEmpty())) {
            throw  new CourseNotFoundException("");
        }else {
            studentRepository.deleteCourse(studentId,courseId);
        }
    }
}
