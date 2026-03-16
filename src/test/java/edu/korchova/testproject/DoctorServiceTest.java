package edu.korchova.testproject;

/*
    @author Віталіна
    @project test_prpject
    @class DoctorServiceTest
    @version 1.0.0
    @since 16.03.2026 - 20-08
*/
import edu.korchova.testproject.model.Doctor;
import edu.korchova.testproject.repository.DoctorRepository;
import edu.korchova.testproject.service.DoctorService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class DoctorServiceTest {


    @Autowired
    private DoctorService underTest;
    @Autowired
    private DoctorRepository doctorRepository;

    List<Doctor> items = new ArrayList<>();

    @BeforeAll
    static void beforeAll() {

    }

    @BeforeEach
    void setUp() {
//        doctorRepository.deleteAll();
//        List<Doctor> doctors = new ArrayList<>();
//        doctors.add(new Doctor("Vitalina","jiorj9045", "therapist"));
//        doctorRepository.saveAll(doctors);
    }
    @AfterEach
    void tearsDown(){
    }


    @Test
    void whenGetAllItemsListThenSizeIs30() {
        int size = underTest.getAll().size();
        assertEquals(30, size);
    }
}
