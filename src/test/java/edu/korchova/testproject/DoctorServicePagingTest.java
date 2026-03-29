package edu.korchova.testproject;

import edu.korchova.testproject.model.Doctor;
import edu.korchova.testproject.request.DoctorPageRequest;
import edu.korchova.testproject.response.ApiResponse;
import edu.korchova.testproject.response.PaginationMetaData;
import edu.korchova.testproject.service.DoctorService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/*
    @author Віталіна
    @project test_prpject
    @class DoctorServicePagingTest
    @version 1.0.0
    @since 29.03.2026 - 18-02
*/
@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DoctorServicePagingTest {
    @Autowired
    private DoctorService underTest;

    List<Doctor> doctors = new ArrayList<>();

    @BeforeAll
    static void beforeAll() {
    }

    @BeforeEach
    void setUp() {
    }
    @AfterEach
    void tearsDown(){
    }

    @Test
    void whenHappyPathThenOk(){
        // given
        DoctorPageRequest request = new DoctorPageRequest(0,5);
        // when
        ApiResponse<PaginationMetaData, Doctor> response = underTest.getDoctorsPage(request);
        //then
        assertNotNull(response);
        assertNotNull(response.getMeta());

        assertEquals(200, response.getMeta().getCode());
        assertTrue(response.getMeta().isSuccess());
        assertNull(response.getMeta().getErrorMessage());

        assertEquals(0, response.getMeta().getNumber());
        assertEquals(5, response.getMeta().getSize());
        assertEquals(30, response.getMeta().getTotalElements());
        assertEquals(6, response.getMeta().getTotalPages());
        assertTrue(response.getMeta().isFirst());
        assertFalse(response.getMeta().isLast());

        assertNotNull(response.getData());
        assertFalse(response.getData().isEmpty());
        assertEquals(5, response.getData().size());
        assertEquals("69c943c6b54e64196282d3a7", response.getData().get(0).getId());
    }

    @Test
    void whenSizeIs_7_AndPageIs_4_ThenIsLast_TrueAndSizeEquals_2() {
        // given
        DoctorPageRequest request = new DoctorPageRequest(4, 7);

        // when
        ApiResponse<PaginationMetaData, Doctor> response = underTest.getDoctorsPage(request);

        // then
        assertNotNull(response);
        assertNotNull(response.getMeta());

        assertEquals(200, response.getMeta().getCode());
        assertTrue(response.getMeta().isSuccess());
        assertNull(response.getMeta().getErrorMessage());

        assertEquals(4, response.getMeta().getNumber());
        assertEquals(7, response.getMeta().getSize());
        assertEquals(30, response.getMeta().getTotalElements());
        assertEquals(5, response.getMeta().getTotalPages());
        assertFalse(response.getMeta().isFirst());
        assertTrue(response.getMeta().isLast());

        assertNotNull(response.getData());
        assertEquals(2, response.getData().size());
    }


//    @Test
//    void whenTheListIsEmptyThenErrorMessageHasTheWarning() {
//        // given
//        DoctorPageRequest request = new DoctorPageRequest(0, 5);
//
//        underTest.deleteAllDoctors();
//        // when
//        ApiResponse<PaginationMetaData, Doctor> response = underTest.getDoctorsPage(request);
//
//        // then
//        assertNotNull(response);
//        assertNotNull(response.getMeta());
//
//        assertEquals(200, response.getMeta().getCode());
//        assertTrue(response.getMeta().isSuccess());
//        assertNotNull(response.getMeta().getErrorMessage());
//        assertEquals("No doctors found", response.getMeta().getErrorMessage());
//
//        assertTrue(response.getData().isEmpty());
//    }


//    @Test
//    void whenTheListIsEmptyThenMetadataAndDataAreNotNull() {
//        // given — пустий список лікарів
//        underTest.deleteAllDoctors();
//        DoctorPageRequest request = new DoctorPageRequest(0, 5);
//
//        // when
//        ApiResponse<PaginationMetaData, Doctor> response = underTest.getDoctorsPage(request);
//
//        // then
//        assertNotNull(response);
//        assertNotNull(response.getMeta());
//        assertNotNull(response.getData());
//
//        assertEquals(0, response.getData().size());
//        assertEquals(0, response.getMeta().getTotalElements());
//        assertEquals(0, response.getMeta().getTotalPages());
//        assertTrue(response.getMeta().isFirst());
//        assertTrue(response.getMeta().isLast());
//    }


    @Test
    void whenPageValueIsOutOfRangeThenErrorMessageHasTheWarning() {
        // given
        DoctorPageRequest request = new DoctorPageRequest(100, 5);

        // when
        ApiResponse<PaginationMetaData, Doctor> response = underTest.getDoctorsPage(request);

        // then
        assertNotNull(response);
        assertNotNull(response.getMeta());

        assertEquals(200, response.getMeta().getCode());
        assertTrue(response.getMeta().isSuccess());
        assertNotNull(response.getMeta().getErrorMessage());
        assertEquals("Requested page is out of range", response.getMeta().getErrorMessage());

        assertTrue(response.getData().isEmpty());
    }

    @Test
    void whenPageIsMiddleThenIsFirstFalseAndIsLastFalse() {
        // given
        DoctorPageRequest request = new DoctorPageRequest(2, 5);

        // when
        ApiResponse<PaginationMetaData, Doctor> response = underTest.getDoctorsPage(request);

        // then
        assertNotNull(response);
        assertNotNull(response.getMeta());

        assertEquals(200, response.getMeta().getCode());
        assertTrue(response.getMeta().isSuccess());
        assertNull(response.getMeta().getErrorMessage());

        assertEquals(2, response.getMeta().getNumber());
        assertEquals(5, response.getMeta().getSize());
        assertEquals(30, response.getMeta().getTotalElements());
        assertEquals(6, response.getMeta().getTotalPages());

        assertFalse(response.getMeta().isFirst());
        assertFalse(response.getMeta().isLast());

        assertNotNull(response.getData());
        assertEquals(5, response.getData().size());
    }

    @Test
    void whenSortedByIdDescThenFirstElementHasGreatestId() {
        // given
        DoctorPageRequest request = new DoctorPageRequest(0, 5);

        // when
        ApiResponse<PaginationMetaData, Doctor> response = underTest.getDoctorsPage(request);

        // then
        assertNotNull(response);
        assertNotNull(response.getData());

        List<Doctor> doctors = response.getData();

        assertFalse(doctors.isEmpty());
        assertEquals(5, doctors.size());


        for (int i = 0; i < doctors.size() - 1; i++) {
            String currentId = doctors.get(i).getId();
            String nextId = doctors.get(i + 1).getId();

            assertTrue(currentId.compareTo(nextId) >= 0);
        }
    }


}
