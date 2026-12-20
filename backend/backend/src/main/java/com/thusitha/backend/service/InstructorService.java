package com.thusitha.backend.service;

import com.thusitha.backend.dto.InstructorRequest;
import com.thusitha.backend.dto.InstructorResponse;
import com.thusitha.backend.entity.Instructor;
import com.thusitha.backend.exception.DuplicateInstructorException;
import com.thusitha.backend.exception.InstructorNotFoundException;
import com.thusitha.backend.repository.InstructorRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    // Create a new instructor
    @Transactional
    public InstructorResponse createInstructor(InstructorRequest request) {

        if (instructorRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateInstructorException();
        }

        Instructor instructor = new Instructor();

        instructor.setFirstName(request.getFirstName());
        instructor.setLastName(request.getLastName());
        instructor.setEmail(request.getEmail());
        instructor.setPhone(request.getPhone());
        instructor.setSpecialization(request.getSpecialization());

        Instructor savedInstructor = instructorRepository.save(instructor);

        return mapToResponse(savedInstructor);
    }

    // Get all instructors with pagination
    @Transactional(readOnly = true)
    public Page<InstructorResponse> getAllInstructors(Pageable pageable) {

        return instructorRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    // Get instructor by ID
    @Transactional(readOnly = true)
    public InstructorResponse getInstructorById(Long id) {

        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new InstructorNotFoundException(id));

        return mapToResponse(instructor);
    }

    // Update instructor
    @Transactional
    public InstructorResponse updateInstructor(Long id, InstructorRequest request) {

        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new InstructorNotFoundException(id));

        boolean emailChanged = !instructor.getEmail().equalsIgnoreCase(request.getEmail());

        if (emailChanged && instructorRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateInstructorException();
        }

        instructor.setFirstName(request.getFirstName());
        instructor.setLastName(request.getLastName());
        instructor.setEmail(request.getEmail());
        instructor.setPhone(request.getPhone());
        instructor.setSpecialization(request.getSpecialization());

        Instructor updatedInstructor = instructorRepository.save(instructor);

        return mapToResponse(updatedInstructor);
    }

    // Delete instructor
    @Transactional
    public void deleteInstructor(Long id) {

        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new InstructorNotFoundException(id));

        instructorRepository.delete(instructor);
    }

    // Search instructors
    @Transactional(readOnly = true)
    public Page<InstructorResponse> searchInstructors(String keyword, Pageable pageable) {

        return instructorRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        keyword,
                        keyword,
                        keyword,
                        pageable
                )
                .map(this::mapToResponse);
    }

    // Convert Entity to Response DTO
    private InstructorResponse mapToResponse(Instructor instructor) {

        return new InstructorResponse(
                instructor.getId(),
                instructor.getFirstName(),
                instructor.getLastName(),
                instructor.getEmail(),
                instructor.getPhone(),
                instructor.getSpecialization()
        );
    }
}