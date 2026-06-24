package com.pranav.bfhl_api.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import lombok.RequiredArgsConstructor;
import com.pranav.bfhl_api.service.BfhlService;
import com.pranav.bfhl_api.dto.ResponseDTO;
import com.pranav.bfhl_api.dto.RequestDTO;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class BfhlController {

    private final BfhlService bfhlService;

    @PostMapping("/bfhl")
    public ResponseEntity<ResponseDTO> process(
            @RequestBody RequestDTO requestDTO){

        return ResponseEntity.ok(
                bfhlService.process(requestDTO)
        );
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health(){
        return ResponseEntity.ok(
                Map.of("status", "healthy")
        );
    }
}