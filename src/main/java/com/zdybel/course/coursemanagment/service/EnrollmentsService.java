package com.zdybel.course.coursemanagment.service;

import com.zdybel.course.coursemanagment.DTO.EnrollmentCourseNameDTO;
import com.zdybel.course.coursemanagment.entity.Enrollments;
import com.zdybel.course.coursemanagment.repository.EnrollmentsRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;

import java.util.List;


// com.zdybel.course.coursemanagment.service.EnrollmentsService

import com.zdybel.course.coursemanagment.repository.EnrollmentsRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentsService {

    private final EnrollmentsRepository enrollmentsRepository;

    // Wstrzyknięcie zależności przez konstruktor
    public EnrollmentsService(EnrollmentsRepository enrollmentsRepository) {
        this.enrollmentsRepository = enrollmentsRepository;
    }

    /**
     * Pobiera wszystkie zapisy dla konkretnego ID użytkownika.
     * @param userId ID użytkownika
     * @return Lista obiektów Enrollments
     */
//    public List<Enrollments> getEnrollmentsByUserId(Long userId) {
//        // Używamy metody zdefiniowanej w Repozytorium
//        return enrollmentsRepository.findByUserId(userId);
//    }


    public List<EnrollmentCourseNameDTO> getCourseNamesByUserId(Long userId) {

        // enrollmentsRepository.findByUserId(userId) teraz zwróci obiekty Enrollments,
        // które mają już załadowane powiązane obiekty Course.
        return enrollmentsRepository.findByUserId(userId).stream()
                .map(enrollment -> new EnrollmentCourseNameDTO(
                        enrollment.getCourse().getCourseName(),
                        enrollment.getCourse().getAuthor(),
                        enrollment.getCourse().getPrice()
                ))
                .collect(Collectors.toList());
    }
}
