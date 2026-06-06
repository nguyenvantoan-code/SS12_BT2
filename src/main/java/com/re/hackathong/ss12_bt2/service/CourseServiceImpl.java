package com.re.hackathong.ss12_bt2.service;

import com.re.hackathong.ss12_bt2.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CourseServiceImpl implements CourseService {

    private static final Logger logger = LoggerFactory.getLogger(CourseServiceImpl.class);

    private final List<Course> courses = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(1);

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    @Override
    public Optional<Course> findById(Long id) {
        return courses.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    @Override
    public Course create(Course course) {
        long id = seq.getAndIncrement();
        course.setId(id);
        courses.add(course);
        logger.info("Created course with id={}", course.getId());
        return course;
    }

    @Override
    public Optional<Course> update(Long id, Course course) {
        Optional<Course> existing = findById(id);
        if (existing.isPresent()) {
            Course c = existing.get();
            c.setCourseName(course.getCourseName());
            c.setInstructor(course.getInstructor());
            c.setDurationHours(course.getDurationHours());
            c.setFee(course.getFee());
            logger.info("Updated course with id={}", id);
            return Optional.of(c);
        } else {
            logger.warn("Course not found for update, id={}", id);
            return Optional.empty();
        }
    }

    @Override
    public boolean delete(Long id) {
        Optional<Course> existing = findById(id);
        if (existing.isPresent()) {
            courses.remove(existing.get());
            logger.info("Deleted course with id={}", id);
            return true;
        } else {
            logger.warn("Course not found for delete, id={}", id);
            return false;
        }
    }
}

