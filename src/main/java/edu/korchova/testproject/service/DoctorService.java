package edu.korchova.testproject.service;

/*
    @author Віталіна
    @project testProject
    @class DoctorService
    @version 1.0.0
    @since 03.04.2025 - 19-12
*/

import edu.korchova.testproject.model.Doctor;
import edu.korchova.testproject.repository.DoctorRepository;
import edu.korchova.testproject.request.DoctorCreateRequest;
import edu.korchova.testproject.request.DoctorUpdateRequest;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

    private List<Doctor> doctors = new ArrayList<>(Arrays.asList(
            new Doctor("1", "Alice", "O98hnoiwer", "therapist"),
            new Doctor("2", "Max", "9324sdfd", "surgeon"),
            new Doctor("3", "Lisa", "i443njdngkf", "therapist")
            ));


//    @PostConstruct
//    void init(){
//        doctorRepository.deleteAll();
//        doctorRepository.saveAll(doctors);
//    }

    //Crud

    public List<Doctor> getAll(){
        return  doctorRepository.findAll();
    }
    public Doctor getById(String id){
        return doctorRepository.findById(id).orElse(null);
    }
    public Doctor create(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public  Doctor update(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public Doctor create(DoctorCreateRequest request) {
        if (doctorRepository.existsByCode(request.code())) {
            throw new IllegalArgumentException("Code already exists");
        }
        Doctor doctor = mapToDoctor(request);
        return doctorRepository.save(doctor);
    }
    public Doctor update(DoctorUpdateRequest request) {
        Doctor doctorPersisted = doctorRepository.findById(request.id()).orElseThrow(
                () -> new IllegalArgumentException("Doctor not found")
        );

        if (!request.code().equals(doctorPersisted.getCode())
                && doctorRepository.existsByCode(request.code())) {
            throw new IllegalArgumentException("Code already exists");
        }

        doctorPersisted.setName(request.name());
        doctorPersisted.setCode(request.code());
        doctorPersisted.setDescription(request.description());

        return doctorRepository.save(doctorPersisted);
    }



    public void delById(String id) {
        doctorRepository.deleteById(id);
    }

    private Doctor mapToDoctor(DoctorCreateRequest request) {
        Doctor doctor = new Doctor(request.name(), request.code(), request.description());
        return doctor;
    }
}
