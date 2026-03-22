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
import edu.korchova.testproject.response.ApiResponse;
import edu.korchova.testproject.response.BaseMetaData;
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


//    @Test
//    void whenGetAllItemsListThenSizeIs30() {
//        int size = underTest.getAll().size();
//        assertEquals(30, size);
//    }

    @Test
    void whenDoctorIsPresentThenReturnAsOkApiResponse() {
        // given
        String id = "69b8508538302af2aea5d3d6";
        // when
        Doctor doctor = underTest.getById(id);
        ApiResponse<BaseMetaData, Doctor> response = underTest.getByIdAsApiResponse(id);
        //then
        assertNotNull(response);
        assertFalse(response.getData().isEmpty());
        assertNotNull(response.getData().get(0));
        assertTrue(response.getMeta().isSuccess());
        assertEquals(200, response.getMeta().getCode());
        assertNull(response.getMeta().getErrorMessage());
        assertEquals(doctor, response.getData().get(0));
    }

    @Test
    void whenDoctorNotExistsThenReturn404Response() {

        String id = "wrong_id";

        ApiResponse<BaseMetaData, Doctor> response =
                underTest.getByIdAsApiResponse(id);

        assertNotNull(response);
        assertFalse(response.getMeta().isSuccess());
        assertEquals(404, response.getMeta().getCode());
        assertEquals("Not found", response.getMeta().getErrorMessage());

        assertTrue(response.getData().isEmpty());
    }

    @Test
    void whenGetAllAsApiResponseThenReturnOk() {
        ApiResponse<BaseMetaData, Doctor> response = underTest.getAllAsApiResponse();

        assertNotNull(response);
        assertTrue(response.getMeta().isSuccess());
        assertEquals(200, response.getMeta().getCode());
        assertNotNull(response.getData());
    }
    @Test
    void whenUpdateExistingDoctorThenReturnOk() {

        Doctor doctor = doctorRepository.findAll().get(0);
        doctor.setName("Updated");

        ApiResponse<BaseMetaData, Doctor> response = underTest.updateAsApiResponse(doctor);

        assertTrue(response.getMeta().isSuccess());
        assertEquals(200, response.getMeta().getCode());
        assertEquals("Updated", response.getData().get(0).getName());
    }

    @Test
    void whenDoctorExistsThenErrorMessageIsNull() {

        String id = "69b8508538302af2aea5d3d6";

        ApiResponse<BaseMetaData, Doctor> response =
                underTest.getByIdAsApiResponse(id);

        assertNull(response.getMeta().getErrorMessage());
    }

    @Test
    void whenUpdateDoctorThenReturnUpdatedDoctor() {

        Doctor doctor = doctorRepository.findAll().get(0);
        doctor.setName("UpdatedName");

        ApiResponse<BaseMetaData, Doctor> response =
                underTest.updateAsApiResponse(doctor);

        assertEquals("UpdatedName",
                response.getData().get(0).getName());
    }

    @Test
    void whenUpdateDoctorNotExistsThenReturn404() {

        Doctor doctor = new Doctor("999", "Ghost", "000", "none");

        ApiResponse<BaseMetaData, Doctor> response =
                underTest.updateAsApiResponse(doctor);

        assertFalse(response.getMeta().isSuccess());
        assertEquals(404, response.getMeta().getCode());
    }
}
