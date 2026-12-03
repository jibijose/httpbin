package com.jibi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.jibi.model.SystemInfoModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

/**
 * The type System info controller test.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SystemInfoControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private RestClient restClient;

    /**
     * Test system info json.
     *
     * @throws Exception the exception
     */
    @Test
    void testSystemInfoJson() throws Exception {
        ResponseEntity<SystemInfoModel> response =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/system/info")
                        .accept(MediaType.APPLICATION_JSON)
                        .retrieve()
                        .toEntity(SystemInfoModel.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());

        assertNotNull(response.getBody().getCpu());
        assertNotNull(response.getBody().getOs());
        assertNotNull(response.getBody().getMemory());
        assertNotNull(response.getBody().getDisks());
    }

    /**
     * Test system info xml.
     *
     * @throws Exception the exception
     */
    @Test
    void testSystemInfoXml() throws Exception {
        ResponseEntity<SystemInfoModel> response =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/system/info")
                        .accept(MediaType.APPLICATION_XML)
                        .retrieve()
                        .toEntity(SystemInfoModel.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_XML, response.getHeaders().getContentType());

        assertNotNull(response.getBody().getCpu());
        assertNotNull(response.getBody().getOs());
        assertNotNull(response.getBody().getMemory());
        assertNotNull(response.getBody().getDisks());
    }
}
