package com.hargun.bfhl.controller;

import com.hargun.bfhl.dto.BfhlRequest;
import com.hargun.bfhl.dto.BfhlResponse;
import com.hargun.bfhl.service.BfhlService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
@Tag(name = "BFHL Controller", description = "Endpoints for data processing and classification")
@CrossOrigin(origins = "*")
public class BfhlController {

    private final BfhlService bfhlService;

    @Autowired
    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping
    @Operation(summary = "Process and classify data array", description = "Classifies numeric values (even/odd), alphabets, and special characters, sums numbers, and returns a processed concatenated string.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully processed data",
                    content = @Content(schema = @Schema(implementation = BfhlResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request payload",
                    content = @Content(schema = @Schema(implementation = com.hargun.bfhl.exception.ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = com.hargun.bfhl.exception.ErrorResponse.class)))
    })
    public ResponseEntity<BfhlResponse> processData(@Valid @RequestBody BfhlRequest request) {
        BfhlResponse response = bfhlService.processData(request);
        return ResponseEntity.ok(response);
    }
}
