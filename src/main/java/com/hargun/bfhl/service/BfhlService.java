package com.hargun.bfhl.service;

import com.hargun.bfhl.dto.BfhlRequest;
import com.hargun.bfhl.dto.BfhlResponse;

public interface BfhlService {
    BfhlResponse processData(BfhlRequest request);
}
