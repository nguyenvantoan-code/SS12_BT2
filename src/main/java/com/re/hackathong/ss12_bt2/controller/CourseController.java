package com.re.hackathong.ss12_bt2.controller;

import com.re.hackathong.ss12_bt2.model.Course;
import com.re.hackathong.ss12_bt2.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private static final Logger logger = LoggerFactory.getLogger(CourseController.class);

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAll() {
        logger.info("GET /api/courses called");
        try {
            List<Course> list = courseService.findAll();
            return ResponseEntity.ok(list);
        } catch (RuntimeException ex) {
            logger.error("RuntimeException in getAll: {}", ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable Long id) {
        logger.info("GET /api/courses/{} called", id);
        try {
            return courseService.findById(id)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (RuntimeException ex) {
            logger.error("RuntimeException in getById id={}: {}", id, ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Course> create(@RequestBody Course course) {
        logger.info("POST /api/courses called");
        try {
            Course created = courseService.create(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException ex) {
            logger.error("RuntimeException in create: {}", ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(@PathVariable Long id, @RequestBody Course course) {
        logger.info("PUT /api/courses/{} called", id);
        try {
            return courseService.update(id, course)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (RuntimeException ex) {
            logger.error("RuntimeException in update id={}: {}", id, ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        logger.info("DELETE /api/courses/{} called", id);
        try {
            boolean deleted = courseService.delete(id);
            if (deleted) return ResponseEntity.noContent().build();
            else return ResponseEntity.notFound().build();
        } catch (RuntimeException ex) {
            logger.error("RuntimeException in delete id={}: {}", id, ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

