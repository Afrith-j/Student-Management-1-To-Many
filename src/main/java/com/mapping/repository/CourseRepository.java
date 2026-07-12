package com.mapping.repository;

import com.mapping.entity.Course;

public interface CourseRepository {


    Course findCourse(int courseId);

    Course findWithCourse(int courseId);
}