package com.mapping.util;

import com.mapping.dto.CourseDTO;
import com.mapping.dto.StudentDTO;
import com.mapping.entity.Course;
import com.mapping.entity.Student;

import java.util.List;
import java.util.stream.Collectors;

public class MapperUtil {
    private MapperUtil() {

    }

    public static StudentDTO convertStudentEntityToDto(Student student) {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.getId());
        studentDTO.setFirstname(student.getFirstname());
        studentDTO.setLastname(student.getLastname());
        studentDTO.setGender(student.getGender());
        studentDTO.setCity(student.getCity());
        studentDTO.setState(student.getState());
        studentDTO.setMobileNumber(student.getMobileNumber());
        studentDTO.setEmailId(student.getEmailId());
        List<CourseDTO> courseDTOList = student.getCourseList().stream()
                .map(MapperUtil::convertCourseEntityToDtoWithoutStudent)
                .collect(Collectors.toList());
        studentDTO.setCourseDTOList(courseDTOList);
        return studentDTO;
    }


    public static CourseDTO convertCourseEntityToDtoWithoutStudent(Course course) {
        CourseDTO courseDTO = new CourseDTO();
        courseDTO.setId(course.getId());
        courseDTO.setCourseName(course.getCourseName());
        courseDTO.setEnrollmentDate(course.getEnrollmentDate());
        courseDTO.setCourseType(course.getCourseType());
        courseDTO.setGrade(course.getGrade());
        return courseDTO;
    }

    public static CourseDTO convertCourseEntityToDto(Course course) {
        CourseDTO courseDTO = new CourseDTO();
        courseDTO.setId(course.getId());
        courseDTO.setCourseName(course.getCourseName());
        courseDTO.setEnrollmentDate(course.getEnrollmentDate());
        courseDTO.setCourseType(course.getCourseType());
        courseDTO.setGrade(course.getGrade());
        courseDTO.setStudentDTO(convertStudentEntityToDtoWithoutCourse(course.getStudent()));
        return courseDTO;
    }

    public static StudentDTO convertStudentEntityToDtoWithoutCourse(Student student) {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.getId());
        studentDTO.setFirstname(student.getFirstname());
        studentDTO.setLastname(student.getLastname());
        studentDTO.setGender(student.getGender());
        studentDTO.setCity(student.getCity());
        studentDTO.setState(student.getState());
        studentDTO.setMobileNumber(student.getMobileNumber());
        studentDTO.setEmailId(student.getEmailId());
        return studentDTO;
    }

    public static Student convertStudentDtoToEntity(StudentDTO studentDTO) {
        Student student = new Student();
        student.setFirstname(studentDTO.getFirstname());
        student.setLastname(studentDTO.getLastname());
        student.setGender(studentDTO.getGender());
        student.setCity(studentDTO.getCity());
        student.setState(studentDTO.getState());
        student.setMobileNumber(studentDTO.getMobileNumber());
        student.setEmailId(studentDTO.getEmailId());
        List<Course> courseList = studentDTO.getCourseDTOList().stream().map(courseDTO -> {
            Course pet = convertCourseDtoToEntity(courseDTO);
            pet.setStudent(student);
            return pet;
        }).collect(Collectors.toList());
        student.setCourseList(courseList);
        return student;
    }


    public static Course convertCourseDtoToEntity(CourseDTO courseDTO) {
        Course course = new Course();
        course.setCourseName(courseDTO.getCourseName());
        course.setEnrollmentDate(courseDTO.getEnrollmentDate());
        course.setCourseType(courseDTO.getCourseType());
        course.setGrade(courseDTO.getGrade());
        return course;
    }
}