package com.chawla2504.bfhl.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.chawla2504.bfhl.config.BfhlProperties;
import com.chawla2504.bfhl.dto.BfhlRequest;
import com.chawla2504.bfhl.dto.BfhlResponse;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BfhlServiceImplTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        BfhlProperties properties = new BfhlProperties();
        service = new BfhlServiceImpl(properties);
    }

    @Test
    void processDataExampleA() {
        BfhlResponse response = service.processData(
                new BfhlRequest(Arrays.asList("a", "1", "334", "4", "R", "$")));

        assertTrue(response.isSuccess());
        assertEquals("john_doe_17091999", response.getUserId());
        assertEquals("john@xyz.com", response.getEmail());
        assertEquals("ABCD123", response.getRollNumber());
        assertEquals(Collections.singletonList("1"), response.getOddNumbers());
        assertEquals(Arrays.asList("334", "4"), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
        assertEquals(Collections.singletonList("$"), response.getSpecialCharacters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    void processDataExampleB() {
        BfhlResponse response = service.processData(new BfhlRequest(
                Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b")));

        assertTrue(response.isSuccess());
        assertEquals(Collections.singletonList("5"), response.getOddNumbers());
        assertEquals(Arrays.asList("2", "4", "92"), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "Y", "B"), response.getAlphabets());
        assertEquals(Arrays.asList("&", "-", "*"), response.getSpecialCharacters());
        assertEquals("103", response.getSum());
        assertEquals("ByA", response.getConcatString());
    }

    @Test
    void processDataExampleC() {
        BfhlResponse response = service.processData(
                new BfhlRequest(Arrays.asList("A", "ABCD", "DOE")));

        assertTrue(response.isSuccess());
        assertEquals(Collections.emptyList(), response.getOddNumbers());
        assertEquals(Collections.emptyList(), response.getEvenNumbers());
        assertEquals(Collections.singletonList("A"), response.getAlphabets());
        assertEquals(Collections.emptyList(), response.getSpecialCharacters());
        assertEquals("0", response.getSum());
        assertEquals("A", response.getConcatString());
    }

    @Test
    void getHealthReturnsSuccess() {
        assertTrue(service.getHealth().isSuccess());
        assertEquals("john_doe_17091999", service.getHealth().getUserId());
    }
}
