package edu.korchova.testproject;

/*
    @author Віталіна
    @project test_prpject
    @class LoggingTest
    @version 1.0.0
    @since 05.04.2026 - 18-56
*/

import edu.korchova.testproject.model.Doctor;
import edu.korchova.testproject.request.DoctorPageRequest;
import edu.korchova.testproject.response.ApiResponse;
import edu.korchova.testproject.response.PaginationMetaData;
import edu.korchova.testproject.service.DoctorService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(OutputCaptureExtension.class)
@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LoggingTest {

    @Autowired
    private DoctorService underTest;


    @Test
    void testLoggingOutputBeforeMethodGetById(CapturedOutput output) {
        // given
        Doctor doctor =  underTest.getById("69c95595b54e64196282d3a8");
        //when
        assertNotNull(doctor);
        // then
        assertTrue(output.toString().contains("Entering method:"));
        assertTrue(output.toString().contains("DoctorService.getById"));
        assertTrue(output.toString().contains("69c95595b54e64196282d3a8"));
    }

    @Test
    void testLoggingOutputAfterMethodGetById(CapturedOutput output) {
        Doctor doctor =  underTest.getById("69c95595b54e64196282d3a8");
        assertNotNull(doctor);
        assertTrue(output.toString().contains("DoctorService.getById"));
        assertTrue(output.toString().contains("completed successfully"));
        assertTrue(output.toString().contains("69c95595b54e64196282d3a8"));
        assertTrue(output.toString().contains("Spore"));
    }


    @Test
    void testLoggingOutputBeforeMethodGetItemsPage(CapturedOutput output) {
        DoctorPageRequest request = new DoctorPageRequest(0,5);
        ApiResponse<PaginationMetaData, Doctor> page =  underTest.getDoctorsPage(request);
        assertNotNull(page);
        assertTrue(output.toString().contains("DoctorService.getDoctorsPage"));
        assertTrue(output.toString().contains("0"));
        assertTrue(output.toString().contains("5"));
    }


    @Test
    void testLoggingWhenResultIsNull(CapturedOutput output) {
    // given
        String fakeId = "non_existing_id";

    // when
        Doctor doctor = underTest.getById(fakeId);

    // then
        Assertions.assertNull(doctor);

        String logs = output.toString();

        assertTrue(logs.contains("getById"));
        assertTrue(logs.contains("completed"));
        assertTrue(logs.contains("null"));


    }

    @Test
    void testLoggingArgumentsInBeforeAdvice(CapturedOutput output) {
    // given
        String id = "69c95595b54e64196282d3a8";

    // when
        underTest.getById(id);

    // then
        String logs = output.toString();

        assertTrue(logs.contains("getById"));
        assertTrue(logs.contains(id));
        assertTrue(logs.contains("arguments"));


    }



}