package com.jibi.controller;

import static org.hamcrest.CoreMatchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

/**
 * The type Request controller test.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class RequestControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private RestClient restClient;

    /**
     * Test request headers json.
     *
     * @throws Exception the exception
     */
    @Test
    void testRequestHeadersJson() throws Exception {
        ResponseEntity<Map> response =
                restClient
                        .get()
                        .uri("http://localhost:" + port + "/request/headers")
                        .accept(MediaType.APPLICATION_JSON)
                        .retrieve()
                        .toEntity(Map.class);
        assertEquals(response.getStatusCode().value(), HttpStatus.OK.value());
        org.hamcrest.MatcherAssert.assertThat(
                response.getHeaders().getContentType().toString(),
                containsString(MediaType.APPLICATION_JSON_VALUE.toString()));
    }
}
