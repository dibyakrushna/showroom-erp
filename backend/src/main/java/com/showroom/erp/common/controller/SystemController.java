package com.showroom.erp.common.controller;

import com.showroom.erp.common.constants.ApiConstants;
import com.showroom.erp.common.response.ApiResponse;
import com.showroom.erp.common.util.SystemValidationRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(ApiConstants.SYSTEM_BASE_PATH)
@Tag(name = "System", description = "Infrastructure verification endpoints")
public class SystemController {

    @GetMapping("/ping")
    @Operation(summary = "Ping backend infrastructure", description = "Returns a standardized API response confirming the backend is running.")
    public ResponseEntity<ApiResponse<Map<String, String>>> ping() {
        Map<String, String> payload = Map.of(
                "service", "showroom-erp-backend",
                "status", "UP"
        );
        return ResponseEntity.ok(ApiResponse.success("Showroom ERP backend is running", payload));
    }

    @PostMapping("/validate")
    @Operation(summary = "Validate infrastructure DTO", description = "Demonstrates and tests Jakarta Validation and standardized responses.")
    public ResponseEntity<ApiResponse<SystemValidationRequest>> validate(
            @Valid @RequestBody SystemValidationRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.success("Validation passed", request));
    }
}
