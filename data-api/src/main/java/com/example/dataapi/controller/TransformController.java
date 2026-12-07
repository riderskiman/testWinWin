
package com.example.dataapi.controller;

import com.example.dataapi.dto.TransformRequest;
import com.example.dataapi.dto.TransformResponse;
import com.example.dataapi.service.TransformService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TransformController {

    private final TransformService transformService;

    public TransformController(TransformService transformService) {
        this.transformService = transformService;
    }

    @PostMapping("/transform")
    public ResponseEntity<TransformResponse> transform(
            @RequestBody TransformRequest request) {

        String result = transformService.transform(request.getText());

        return ResponseEntity.ok(new TransformResponse(result));
    }
}
