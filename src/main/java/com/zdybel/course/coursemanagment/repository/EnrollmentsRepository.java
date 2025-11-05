package com.zdybel.course.coursemanagment.repository;

import com.zdybel.course.coursemanagment.entity.Enrollments;
import com.zdybel.course.coursemanagment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentsRepository extends JpaRepository<Enrollments, Long> {

//    /**
//     * Znajduje wszystkie zapisy (Enrollments) dla danego obiektu User.
//     * Spring Data JPA automatycznie tworzy zapytanie:
//     * SELECT e FROM Enrollments e WHERE e.user = ?1
//     */
//    List<Enrollments> findByUser(User user);

    /**
     * Alternatywnie, jeśli używasz tylko ID użytkownika (częściej używane w Controllerze/Service):
     */
    List<Enrollments> findByUserId(Long userId);
}