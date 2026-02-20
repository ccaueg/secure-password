package com.caue.securepassword.controller;

import com.caue.securepassword.dto.BodyRequest;
import com.caue.securepassword.dto.FailureResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PasswordController {

    @PostMapping(name = "/validate-password")
    public ResponseEntity<FailureResponse> validatePassword(@RequestBody BodyRequest request) {
        return ResponseEntity.noContent().build();
    }
}
