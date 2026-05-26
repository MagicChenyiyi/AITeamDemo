package com.example.english2cn.controller;

import com.example.english2cn.model.TranslateRequest;
import com.example.english2cn.model.TranslateResponse;
import com.example.english2cn.service.TranslateService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TranslateController {

    private final TranslateService translateService;

    public TranslateController(TranslateService translateService) {
        this.translateService = translateService;
    }

    @PostMapping(path = "/translate", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public TranslateResponse translate(@RequestBody TranslateRequest request) {
        return new TranslateResponse(translateService.translate(request.text()));
    }
}
