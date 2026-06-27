package com.chawla2504.bfhl.service;

import com.chawla2504.bfhl.dto.BfhlRequest;
import com.chawla2504.bfhl.dto.BfhlResponse;
import com.chawla2504.bfhl.dto.HealthResponse;

public interface BfhlService {

    BfhlResponse processData(BfhlRequest request);

    HealthResponse getHealth();
}
