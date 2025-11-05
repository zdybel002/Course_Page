package com.zdybel.course.coursemanagment.service;


import com.zdybel.course.coursemanagment.entity.Courses;
import com.zdybel.course.coursemanagment.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository){
        this.repository = repository;
    }


    public List<Courses> findAll() {
        return repository.findAll();
    }
}
