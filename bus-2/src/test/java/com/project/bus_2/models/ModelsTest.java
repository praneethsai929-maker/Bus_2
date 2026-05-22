package com.project.bus_2.models;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

import java.nio.file.AccessDeniedException;

import static org.assertj.core.api.Assertions.assertThat;

class ModelsTest {

    // --- ResponseModel ---

    @Test
    @DisplayName("ResponseModel: no-arg constructor sets defaults")
    void responseModel_noArgConstructor() {
        ResponseModel<String> model = new ResponseModel<>();
        assertThat(model.getStatusCode()).isEqualTo(0);
        assertThat(model.getMessage()).isNull();
        assertThat(model.getResponse()).isNull();
    }

    @Test
    @DisplayName("ResponseModel: all-arg constructor stores all fields")
    void responseModel_allArgConstructor() {
        ResponseModel<String> model = new ResponseModel<>(200, "OK", "data");
        assertThat(model.getStatusCode()).isEqualTo(200);
        assertThat(model.getMessage()).isEqualTo("OK");
        assertThat(model.getResponse()).isEqualTo("data");
    }

    @Test
    @DisplayName("ResponseModel: setters update fields")
    void responseModel_setters() {
        ResponseModel<Integer> model = new ResponseModel<>();
        model.setStatusCode(404);
        model.setMessage("Not Found");
        model.setResponse(42);

        assertThat(model.getStatusCode()).isEqualTo(404);
        assertThat(model.getMessage()).isEqualTo("Not Found");
        assertThat(model.getResponse()).isEqualTo(42);
    }

    @Test
    @DisplayName("ResponseModel: supports generic types")
    void responseModel_supportsGenerics() {
        ResponseModel<Object> nullModel = new ResponseModel<>(200, "ok", null);
        assertThat(nullModel.getResponse()).isNull();
    }

    // --- ReservationApiException ---

    @Test
    @DisplayName("ReservationApiException: stores status and message")
    void reservationApiException_storesFields() {
        ReservationApiException ex = new ReservationApiException(HttpStatus.NOT_FOUND, "Bus not found");
        assertThat(ex.getStatus()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(ex.getMessage()).isEqualTo("Bus not found");
    }

    @Test
    @DisplayName("ReservationApiException: is a RuntimeException")
    void reservationApiException_extendsRuntimeException() {
        ReservationApiException ex = new ReservationApiException(HttpStatus.BAD_REQUEST, "error");
        assertThat(ex).isInstanceOf(RuntimeException.class);
    }

    @Test
    @DisplayName("ReservationApiException: getMessage returns custom message")
    void reservationApiException_getMessage() {
        String msg = "Seat already booked";
        ReservationApiException ex = new ReservationApiException(HttpStatus.CONFLICT, msg);
        assertThat(ex.getMessage()).isEqualTo(msg);
    }

    @Test
    @DisplayName("ReservationApiException: different HTTP statuses are preserved")
    void reservationApiException_preservesStatus() {
        assertThat(new ReservationApiException(HttpStatus.OK, "ok").getStatus()).isEqualTo(HttpStatus.OK);
        assertThat(new ReservationApiException(HttpStatus.INTERNAL_SERVER_ERROR, "err").getStatus())
                .isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // --- ErrorDetails ---

    @Test
    @DisplayName("ErrorDetails: setters and getters work correctly")
    void errorDetails_settersAndGetters() {
        ErrorDetails details = new ErrorDetails();
        details.setErrorCode(404);
        details.setErrorMessage("Not found");
        details.setDevErrorMessage("uri=/api/bus/all");
        details.setTimeStamp(12345L);

        assertThat(details.getErrorCode()).isEqualTo(404);
        assertThat(details.getErrorMessage()).isEqualTo("Not found");
        assertThat(details.getDevErrorMessage()).isEqualTo("uri=/api/bus/all");
        assertThat(details.getTimeStamp()).isEqualTo(12345L);
    }

    // --- DefaultExceptionHandler ---

    @Test
    @DisplayName("DefaultExceptionHandler: handles ReservationApiException with BAD_REQUEST")
    void defaultExceptionHandler_handlesReservationApiException() {
        DefaultExceptionHandler handler = new DefaultExceptionHandler();
        ReservationApiException ex = new ReservationApiException(HttpStatus.BAD_REQUEST, "invalid input");
        WebRequest request = new ServletWebRequest(new MockHttpServletRequest("GET", "/api/bus/add"));

        var response = handler.handleReservationApiException(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getErrorCode()).isEqualTo(HttpStatus.BAD_REQUEST.value());
        assertThat(response.getBody().getErrorMessage()).isEqualTo("invalid input");
        assertThat(response.getBody().getTimeStamp()).isGreaterThan(0);
    }

    @Test
    @DisplayName("DefaultExceptionHandler: handles AccessDeniedException with UNAUTHORIZED")
    void defaultExceptionHandler_handlesAccessDeniedException() throws Exception {
        DefaultExceptionHandler handler = new DefaultExceptionHandler();
        AccessDeniedException ex = new AccessDeniedException("Access denied");
        WebRequest request = new ServletWebRequest(new MockHttpServletRequest("GET", "/api/bus/all"));

        var response = handler.handleAccessDeniedException(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getErrorMessage()).isEqualTo("Access denied");
        assertThat(response.getBody().getTimeStamp()).isGreaterThan(0);
    }

    @Test
    @DisplayName("DefaultExceptionHandler: handles generic Exception with BAD_REQUEST")
    void defaultExceptionHandler_handlesGenericException() {
        DefaultExceptionHandler handler = new DefaultExceptionHandler();
        Exception ex = new Exception("Something went wrong");
        WebRequest request = new ServletWebRequest(new MockHttpServletRequest("POST", "/api/bus/add"));

        var response = handler.handleGlobalException(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getErrorMessage()).isEqualTo("Something went wrong");
        assertThat(response.getBody().getTimeStamp()).isGreaterThan(0);
    }
}
