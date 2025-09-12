package com.mrearsbig.model.config;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class UserExceptionTest {

    @Test
    void constructorWithCodeAndMessage_setsFieldsCorrectly() {
        String code = "ERR001";
        String message = "User error occurred";
        UserException ex = new UserException(code, message);

        assertEquals(code, ex.getCode());
        assertEquals(message, ex.getMessage());
        assertNull(ex.getErrors());
    }

    @Test
    void allArgsConstructor_setsAllFieldsCorrectly() {
        String code = "ERR002";
        String message = "Another error";
        Map<String, String> errors = new HashMap<>();
        errors.put("field", "must not be null");

        UserException ex = new UserException(code, errors);

        assertEquals(code, ex.getCode());
        assertEquals(errors, ex.getErrors());
        // getMessage() comes from RuntimeException, which is not set in this constructor
        assertNull(ex.getMessage());
    }
}