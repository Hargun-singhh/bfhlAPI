package com.hargun.bfhl.service.impl;

import com.hargun.bfhl.dto.BfhlRequest;
import com.hargun.bfhl.dto.BfhlResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class BfhlServiceImplTest {

    private BfhlServiceImpl bfhlService;

    @BeforeEach
    void setUp() {
        bfhlService = new BfhlServiceImpl();
        ReflectionTestUtils.setField(bfhlService, "firstname", "hargun");
        ReflectionTestUtils.setField(bfhlService, "lastname", "singh");
        ReflectionTestUtils.setField(bfhlService, "dob", "24062026");
        ReflectionTestUtils.setField(bfhlService, "email", "your_email@example.com");
        ReflectionTestUtils.setField(bfhlService, "rollNumber", "YOUR_ROLL_NUMBER");
    }

    @Test
    void testProcessData_Success() {
        BfhlRequest request = BfhlRequest.builder()
                .data(Arrays.asList("a", "1", "334", "4", "R", "$"))
                .build();

        BfhlResponse response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertEquals("hargun_singh_24062026", response.getUserId());
        assertEquals("your_email@example.com", response.getEmail());
        assertEquals("YOUR_ROLL_NUMBER", response.getRollNumber());
        assertEquals(Arrays.asList("1"), response.getOddNumbers());
        assertEquals(Arrays.asList("334", "4"), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
        assertEquals(Arrays.asList("$"), response.getSpecialCharacters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    void testProcessData_ConcatStringLogic() {
        BfhlRequest request = BfhlRequest.builder()
                .data(Arrays.asList("A", "ABCD", "DOE"))
                .build();

        BfhlResponse response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertEquals("EoDdCbAa", response.getConcatString());
    }

    @Test
    void testProcessData_EmptyData() {
        BfhlRequest request = BfhlRequest.builder()
                .data(Collections.emptyList())
                .build();

        BfhlResponse response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    void testProcessData_NullData() {
        BfhlRequest request = BfhlRequest.builder().data(null).build();

        assertThrows(IllegalArgumentException.class, () -> bfhlService.processData(request));
    }

    @Test
    void testProcessData_NullRequest() {
        assertThrows(IllegalArgumentException.class, () -> bfhlService.processData(null));
    }
}
