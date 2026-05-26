package com.example.english2cn.controller;

import com.example.english2cn.service.TranslateService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TranslateController.class)
public class TranslateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TranslateService translateService;

    @Test
    public void testTranslateEndpoint() throws Exception {
        when(translateService.translate("Hello")).thenReturn("你好");

        mockMvc.perform(post("/translate")
                .contentType("application/json")
                .content("{\"text\":\"Hello\"}"))
            .andExpect(status().isOk())
            .andExpect(content().json("{\"translation\":\"你好\"}"));
    }
}
