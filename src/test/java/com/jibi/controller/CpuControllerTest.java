package com.jibi.controller;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.client.RestClient;

/**
 * The type Cpu controller test.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CpuControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private RestClient restClient;

    /**
     * Test cpu all processors.
     *
     * @throws Exception the exception
     */
    @Test
    void testCpuAllProcessors() throws Exception {
        assertThat(
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/cpu/all/20/2")
                        .retrieve()
                        .body(Void.class));
    }

    /**
     * Test cpu single processor.
     *
     * @throws Exception the exception
     */
    @Test
    void testCpuSingleProcessor() throws Exception {
        assertThat(
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/cpu/single/20/2")
                        .retrieve()
                        .body(Void.class));
    }
}
