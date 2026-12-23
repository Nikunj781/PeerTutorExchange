package edu.sst.peertutoringexchange.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpServletRequest;
import edu.sst.peertutoringexchange.dto.ErrorResponse;

class GlobalExceptionHandlerTest {
    @Test
    void unexpectedExceptionReturnsSafeInternalServerError() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/api/profiles/1");

        var response = handler.catchAll(new IllegalStateException("sensitive detail"), request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        ErrorResponse body = response.getBody();
        assertEquals(500, body.status());
        assertEquals("Internal server error", body.message());
        assertEquals("/api/profiles/1", body.path());
        assertEquals(java.util.Map.of(), body.errors());
    }
}
