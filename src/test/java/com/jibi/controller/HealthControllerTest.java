package com.jibi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.jibi.model.HealthModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

/**
 * The type Health controller test.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HealthControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private RestClient restClient;

    /**
     * Test json health.
     *
     * @throws Exception the exception
     */
    @Test
    void testJsonHealth() throws Exception {
        ResponseEntity<HealthModel> response =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/health")
                        .accept(MediaType.APPLICATION_JSON)
                        .retrieve()
                        .toEntity(HealthModel.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
        assertEquals("up", response.getBody().getStatus());
    }

    /**
     * Test xml health.
     *
     * @throws Exception the exception
     */
    @Test
    void testXmlHealth() throws Exception {
        ResponseEntity<HealthModel> response =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/health")
                        .accept(MediaType.APPLICATION_XML)
                        .retrieve()
                        .toEntity(HealthModel.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_XML, response.getHeaders().getContentType());
        assertEquals("up", response.getBody().getStatus());
    }
}
