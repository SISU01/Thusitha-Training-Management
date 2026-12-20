
package com.thusitha.backend.service;

import com.thusitha.backend.dto.EnrollmentRequest;
import com.thusitha.backend.dto.EnrollmentResponse;
import com.thusitha.backend.entity.Course;
import com.thusitha.backend.entity.Enrollment;
import com.thusitha.backend.entity.Student;
import com.thusitha.backend.exception.CourseNotFoundException;
import com.thusitha.backend.exception.DuplicateEnrollmentException;
import com.thusitha.backend.exception.EnrollmentNotFoundException;
import com.thusitha.backend.exception.StudentNotFoundException;
import com.thusitha.backend.repository.CourseRepository;
import com.thusitha.backend.repository.EnrollmentRepository;
import com.thusitha.backend.repository.StudentRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            StudentRepository studentRepository,
            CourseRepository courseRepository
    ) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public EnrollmentResponse createEnrollment(EnrollmentRequest request) {

        if (enrollmentRepository.existsByStudentIdAndCourseId(
                request.getStudentId(), request.getCourseId())) {
            throw new DuplicateEnrollmentException();
        }

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() ->
                        new StudentNotFoundException(request.getStudentId()));

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() ->
                        new CourseNotFoundException(request.getCourseId()));

        BigDecimal paidAmount = request.getPaidAmount();

        if (paidAmount.compareTo(course.getFee()) > 0) {
            throw new IllegalArgumentException(
                    "Paid amount cannot exceed course fee");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(request.getEnrollmentDate());
        enrollment.setStatus(
                request.getStatus() == null ? "ACTIVE" : request.getStatus());
        enrollment.setTotalFee(course.getFee());
        enrollment.setPaidAmount(paidAmount);

        return convertToResponse(enrollmentRepository.save(enrollment));
    }

    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> getAllEnrollments(Pageable pageable) {
        return enrollmentRepository.findAll(pageable)
                .map(this::convertToResponse);
    }

    @Transactional(readOnly = true)
    public EnrollmentResponse getEnrollmentById(Long id) {
        Enrollment enrollment = findEnrollment(id);
        return convertToResponse(enrollment);
    }

    public EnrollmentResponse updateEnrollment(
            Long id, EnrollmentRequest request) {

        Enrollment enrollment = findEnrollment(id);

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() ->
                        new StudentNotFoundException(request.getStudentId()));

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() ->
                        new CourseNotFoundException(request.getCourseId()));

        boolean changedRegistration =
                !enrollment.getStudent().getId().equals(request.getStudentId())
                        || !enrollment.getCourse().getId().equals(request.getCourseId());

        if (changedRegistration &&
                enrollmentRepository.existsByStudentIdAndCourseId(
                        request.getStudentId(), request.getCourseId())) {
            throw new DuplicateEnrollmentException();
        }

        BigDecimal paidAmount = request.getPaidAmount();

        if (paidAmount.compareTo(course.getFee()) > 0) {
            throw new IllegalArgumentException(
                    "Paid amount cannot exceed course fee");
        }

        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(request.getEnrollmentDate());
        enrollment.setStatus(
                request.getStatus() == null ? "ACTIVE" : request.getStatus());
        enrollment.setTotalFee(course.getFee());
        enrollment.setPaidAmount(paidAmount);

        return convertToResponse(enrollmentRepository.save(enrollment));
    }

    public void deleteEnrollment(Long id) {
        Enrollment enrollment = findEnrollment(id);
        enrollmentRepository.delete(enrollment);
    }

    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> getEnrollmentsByStudent(
            Long studentId, Pageable pageable) {

        if (!studentRepository.existsById(studentId)) {
            throw new StudentNotFoundException(studentId);
        }

        return enrollmentRepository.findByStudentId(studentId, pageable)
                .map(this::convertToResponse);
    }

    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> getEnrollmentsByCourse(
            Long courseId, Pageable pageable) {

        if (!courseRepository.existsById(courseId)) {
            throw new CourseNotFoundException(courseId);
        }

        return enrollmentRepository.findByCourseId(courseId, pageable)
                .map(this::convertToResponse);
    }

    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> getEnrollmentsByStatus(
            String status, Pageable pageable) {

        return enrollmentRepository.findByStatusIgnoreCase(status, pageable)
                .map(this::convertToResponse);
    }

    private Enrollment findEnrollment(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(id));
    }

    private EnrollmentResponse convertToResponse(Enrollment enrollment) {

        Student student = enrollment.getStudent();
        Course course = enrollment.getCourse();

        String studentName = student.getFirstName() + " "
                + student.getLastName();

        return new EnrollmentResponse(
                enrollment.getId(),
                student.getId(),
                studentName,
                course.getId(),
                course.getCourseName(),
                course.getCourseCode(),
                enrollment.getEnrollmentDate(),
                enrollment.getStatus(),
                enrollment.getTotalFee(),
                enrollment.getPaidAmount(),
                enrollment.getBalance()
        );
    }
}
