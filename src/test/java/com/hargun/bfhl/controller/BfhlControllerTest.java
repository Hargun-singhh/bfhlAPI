package com.hargun.bfhl.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hargun.bfhl.dto.BfhlRequest;
import com.hargun.bfhl.dto.BfhlResponse;
import com.hargun.bfhl.service.BfhlService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BfhlController.class)
class BfhlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BfhlService bfhlService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testPostBfhl_Success() throws Exception {
        BfhlRequest request = BfhlRequest.builder()
                .data(Arrays.asList("a", "1", "334", "4", "R", "$"))
                .build();

        BfhlResponse response = BfhlResponse.builder()
                .isSuccess(true)
                .userId("hargun_singh_24062026")
                .email("your_email@example.com")
                .rollNumber("YOUR_ROLL_NUMBER")
                .oddNumbers(Arrays.asList("1"))
                .evenNumbers(Arrays.asList("334", "4"))
                .alphabets(Arrays.asList("A", "R"))
                .specialCharacters(Arrays.asList("$"))
                .sum("339")
                .concatString("Ra")
                .build();

        Mockito.when(bfhlService.processData(Mockito.any(BfhlRequest.class))).thenReturn(response);

        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.user_id").value("hargun_singh_24062026"))
                .andExpect(jsonPath("$.email").value("your_email@example.com"))
                .andExpect(jsonPath("$.roll_number").value("YOUR_ROLL_NUMBER"))
                .andExpect(jsonPath("$.odd_numbers[0]").value("1"))
                .andExpect(jsonPath("$.even_numbers[0]").value("334"))
                .andExpect(jsonPath("$.even_numbers[1]").value("4"))
                .andExpect(jsonPath("$.alphabets[0]").value("A"))
                .andExpect(jsonPath("$.alphabets[1]").value("R"))
                .andExpect(jsonPath("$.special_characters[0]").value("$"))
                .andExpect(jsonPath("$.sum").value("339"))
                .andExpect(jsonPath("$.concat_string").value("Ra"));
    }

    @Test
    void testPostBfhl_ValidationError() throws Exception {
        BfhlRequest request = BfhlRequest.builder().data(null).build();

        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success").value(false))
                .andExpect(jsonPath("$.error_message").exists());
    }

    @Test
    void testPostBfhl_EmptyPayload() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success").value(false))
                .andExpect(jsonPath("$.error_message").exists());
    }
}
