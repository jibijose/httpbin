package com.jibi.controller;

import static org.hamcrest.CoreMatchers.anyOf;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

/**
 * The type Status codes controller test.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StatusCodesControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private RestClient restClient;

    /**
     * Test 200 status code.
     *
     * @throws Exception the exception
     */
    @Test
    void test200StatusCode() throws Exception {
        ResponseEntity<Void> responseEntity =
                restClient
                        .get()
                        .uri("http://localhost:" + port + "/status/200")
                        .retrieve()
                        .toBodilessEntity();
        assertEquals(HttpStatus.OK.value(), responseEntity.getStatusCode().value());
    }

    /**
     * Test 400 status code.
     *
     * @throws Exception the exception
     */
    @Test
    void test400StatusCode() throws Exception {
        ResponseEntity<Void> responseEntity =
                restClient
                        .get()
                        .uri("http://localhost:" + port + "/status/400")
                        .retrieve()
                        .toBodilessEntity();
        assertEquals(HttpStatus.BAD_REQUEST.value(), responseEntity.getStatusCode().value());
    }

    /**
     * Test 500 status code.
     *
     * @throws Exception the exception
     */
    @Test
    void test500StatusCode() throws Exception {
        ResponseEntity<Void> responseEntity =
                restClient
                        .get()
                        .uri("http://localhost:" + port + "/status/500")
                        .retrieve()
                        .toBodilessEntity();
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), responseEntity.getStatusCode().value());
    }

    /**
     * Test incorrect status code.
     *
     * @throws Exception the exception
     */
    @Test
    void testIncorrectStatusCode() throws Exception {
        ResponseEntity<Void> responseEntity =
                restClient
                        .get()
                        .uri("http://localhost:" + port + "/status/999")
                        .retrieve()
                        .toBodilessEntity();
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), responseEntity.getStatusCode().value());
    }

    /**
     * Test 200400500 status random code.
     *
     * @throws Exception the exception
     */
    @Test
    void test200400500StatusRandomCode(ApplicationContext ctx) throws Exception {
        ResponseEntity<Void> responseEntity =
                restClient
                        .get()
                        .uri("http://localhost:" + port + "/status/random/200,400,500")
                        .retrieve()
                        .toBodilessEntity();
        org.hamcrest.MatcherAssert.assertThat(
                responseEntity.getStatusCode().value(), anyOf(is(200), is(400), is(500)));
        assertNotNull(ctx);
    }

    /**
     * Test 999 status random code.
     *
     * @throws Exception the exception
     */
    @Test
    void test999StatusRandomCode() throws Exception {
        ResponseEntity<Void> responseEntity =
                restClient
                        .get()
                        .uri("http://localhost:" + port + "/status/random/999")
                        .retrieve()
                        .toBodilessEntity();
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), responseEntity.getStatusCode().value());
    }
}
