package com.zdybel.course.coursemanagment.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "courses", schema = "managment",catalog = "courses" )
public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "courses_id_gen")
    @SequenceGenerator(name = "courses_id_gen", sequenceName = "Courses_id_seq", allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "course_name", length = Integer.MAX_VALUE)
    private String courseName;

    @Column(name = "author", length = Integer.MAX_VALUE)
    private String author;

    @Column(name = "price")
    private Long price;

}