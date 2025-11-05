package com.zdybel.course.coursemanagment.controller;


import com.zdybel.course.coursemanagment.entity.Courses;
import com.zdybel.course.coursemanagment.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class CourseController {

    private final CourseService courseServiceservice;

    public CourseController(CourseService courseServiceservice){
        this.courseServiceservice = courseServiceservice;
    }

//    @GetMapping("/all/{id}") // Użyj GET do pobierania danych
//    public ResponseEntity<List<Courses>> findAllByPath(@PathVariable Long id) {
//        return ResponseEntity.ok(courseServiceservice.findAll(id));
//    }

//    @GetMapping("/all") // Użyj GET do pobierania danych
//    public ResponseEntity<List<Courses>> findAll() {
//        return ResponseEntity.ok(courseServiceservice.findAll());
//    }

    @GetMapping("/all")
    public ResponseEntity<List<Courses>> findAll() {
        // ResponseEntity.ok() automatycznie ustawia status HTTP 200 (OK)
        // i umieszcza listę w ciele odpowiedzi.
        return ResponseEntity.ok(courseServiceservice.findAll());
    }

}
