package com.zdybel.course.coursemanagment.repository;


import com.zdybel.course.coursemanagment.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Courses, Long> {

}
