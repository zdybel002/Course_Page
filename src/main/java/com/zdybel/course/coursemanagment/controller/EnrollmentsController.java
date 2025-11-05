package com.zdybel.course.coursemanagment.controller;

import com.zdybel.course.coursemanagment.DTO.EnrollmentCourseNameDTO;
import com.zdybel.course.coursemanagment.entity.Enrollments;
import com.zdybel.course.coursemanagment.service.EnrollmentsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.config.Task;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/enroll")
@CrossOrigin(origins = "http://localhost:3000")
public class EnrollmentsController {

    private EnrollmentsService enrollmentsService;

    public EnrollmentsController(EnrollmentsService enrollmentsService){
        this.enrollmentsService = enrollmentsService;
    }



    @GetMapping("/user/{userId}/course-names")
    public ResponseEntity<List<EnrollmentCourseNameDTO>> getCourseNames(@PathVariable Long userId) {

        List<EnrollmentCourseNameDTO> courseNames = enrollmentsService.getCourseNamesByUserId(userId);

        if (courseNames.isEmpty()) {
            // Jeśli lista jest pusta, zwracamy 404 (Not Found) lub 204 (No Content)
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(courseNames);
    }


}
