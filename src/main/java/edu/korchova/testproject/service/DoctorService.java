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
import edu.korchova.testproject.request.DoctorPageRequest;
import edu.korchova.testproject.request.DoctorUpdateRequest;
import edu.korchova.testproject.response.ApiResponse;
import edu.korchova.testproject.response.BaseMetaData;
import edu.korchova.testproject.response.PaginationMetaData;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    //-------------------------  response impl ------------------------------
    public ApiResponse<BaseMetaData, Doctor> getByIdAsApiResponse(String id) {

        Doctor doctorPersisted = doctorRepository.findById(id).orElse(null);

        if (doctorPersisted != null) {
            BaseMetaData meta = BaseMetaData.builder()
                    .code(200)
                    .success(true)
                    .build();

            return new ApiResponse<>(meta, doctorPersisted);
        }

        BaseMetaData meta = BaseMetaData.builder()
                .code(404)
                .success(false)
                .errorMessage("Not found")
                .build();

        return new ApiResponse<>(meta);
    }

    public ApiResponse<BaseMetaData, Doctor> getAllAsApiResponse() {
        List<Doctor> doctors = doctorRepository.findAll();

        BaseMetaData meta = BaseMetaData.builder()
                .code(200)
                .success(true)
                .build();

        return new ApiResponse<>(meta, doctors);
    }

    public ApiResponse<BaseMetaData, Doctor> updateAsApiResponse(Doctor doctor) {
        if (!doctorRepository.existsById(doctor.getId())) {
            BaseMetaData meta = BaseMetaData.builder()
                    .code(404)
                    .success(false)
                    .errorMessage("Doctor not found")
                    .build();

            return new ApiResponse<>(meta);
        }

        Doctor updated = doctorRepository.save(doctor);

        BaseMetaData meta = BaseMetaData.builder()
                .code(200)
                .success(true)
                .build();

        return new ApiResponse<>(meta, updated);
    }

    public ApiResponse<PaginationMetaData, Doctor> getDoctorsPage(DoctorPageRequest request) {

        Pageable pageable = PageRequest.of(request.page(), request.size(),
                Sort.by(Sort.Direction.DESC, "id"));

        Page<Doctor> page = doctorRepository.findAll(pageable);

        PaginationMetaData metaData = new PaginationMetaData();
        metaData.setCode(200);
        metaData.setSuccess(true);
        metaData.setErrorMessage(null);
        metaData.setNumber(page.getNumber());
        metaData.setSize(page.getSize());
        metaData.setTotalElements(page.getTotalElements());
        metaData.setTotalPages(page.getTotalPages());
        metaData.setFirst(page.isFirst());
        metaData.setLast(page.isLast());

        if (request.page() >= page.getTotalPages() && page.getTotalPages() > 0) {
            metaData.setErrorMessage("Requested page is out of range");
            return new ApiResponse<>(metaData, new ArrayList<>());
        }


        if (page.getTotalElements() == 0) {
            metaData.setErrorMessage("No doctors found");
            return new ApiResponse<>(metaData, new ArrayList<>());
        }

        metaData.setErrorMessage(null);

        return new ApiResponse<>(metaData, page.getContent());
    }


    public void deleteAllDoctors() {
        doctorRepository.deleteAll();
    }


}
