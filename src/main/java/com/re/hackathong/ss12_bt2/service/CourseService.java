package com.re.hackathong.ss12_bt2.service;

import com.re.hackathong.ss12_bt2.model.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {

    List<Course> findAll();

    Optional<Course> findById(Long id);

    Course create(Course course);

    Optional<Course> update(Long id, Course course);

    boolean delete(Long id);
}

