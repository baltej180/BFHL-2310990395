package com.pranav.bfhl_api.service;

import com.pranav.bfhl_api.dto.RequestDTO;
import com.pranav.bfhl_api.dto.ResponseDTO;

public interface BfhlService {

    ResponseDTO process(RequestDTO requestDTO);

}
