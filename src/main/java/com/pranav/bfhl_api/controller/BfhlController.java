package com.pranav.bfhl_api.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import lombok.RequiredArgsConstructor;
import com.pranav.bfhl_api.service.BfhlService;
import com.pranav.bfhl_api.dto.ResponseDTO;
import com.pranav.bfhl_api.dto.RequestDTO;

@RestController
@RequestMapping("/bfhl")
@RequiredArgsConstructor
public class BfhlController {

    private final BfhlService bfhlService;

    @PostMapping
    public ResponseEntity<ResponseDTO> process(
            @RequestBody RequestDTO requestDTO){

        return ResponseEntity.ok(
                bfhlService.process(requestDTO)
        );
    }
}