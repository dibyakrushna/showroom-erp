package com.showroom.erp.common;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.showroom.erp.PostgresIntegrationTestSupport;
import com.showroom.erp.common.util.SystemValidationRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SystemEndpointIntegrationTest extends PostgresIntegrationTestSupport {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void healthEndpointReturnsUpWithoutSensitiveDetails() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.components").doesNotExist());
    }

    @Test
    void infoEndpointReturnsAppMetadata() throws Exception {
        mockMvc.perform(get("/actuator/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.app.name").value("Showroom ERP"));
    }

    @Test
    void envActuatorEndpointIsNotExposed() throws Exception {
        mockMvc.perform(get("/actuator/env"))
                .andExpect(status().isNotFound());
    }

    @Test
    void openApiDocsAndSwaggerUiAreAccessible() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Showroom ERP API"))
                .andExpect(jsonPath("$.info.description").value("EV Dealership and Showroom Management System"));

        mockMvc.perform(get("/swagger-ui/index.html"))
                .andExpect(status().isOk());
    }

    @Test
    void pingEndpointReturnsStandardizedApiResponse() throws Exception {
        mockMvc.perform(get("/api/v1/system/ping"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Showroom ERP backend is running"))
                .andExpect(jsonPath("$.data.service").value("showroom-erp-backend"))
                .andExpect(jsonPath("$.data.status").value("UP"))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    void validateEndpointAcceptsValidRequest() throws Exception {
        SystemValidationRequest request = new SystemValidationRequest(
                "EV Test",
                "test@showroom.com",
                2,
                0
        );

        mockMvc.perform(post("/api/v1/system/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Validation passed"))
                .andExpect(jsonPath("$.data.name").value("EV Test"))
                .andExpect(jsonPath("$.data.email").value("test@showroom.com"));
    }

    @Test
    void validateEndpointRejectsInvalidRequestWithFieldErrors() throws Exception {
        SystemValidationRequest invalid = new SystemValidationRequest(
                "A",
                "not-an-email",
                0,
                -5
        );

        mockMvc.perform(post("/api/v1/system/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.errors.name").exists())
                .andExpect(jsonPath("$.errors.email").exists())
                .andExpect(jsonPath("$.errors.quantity").exists())
                .andExpect(jsonPath("$.errors.discount").exists())
                .andExpect(jsonPath("$.path").value("/api/v1/system/validate"))
                .andExpect(jsonPath("$.timestamp").exists());
    }
}
