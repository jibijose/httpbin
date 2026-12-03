package com.jibi.controller;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.AnyOf.anyOf;
import static org.hamcrest.core.Is.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.jibi.model.UploadInfoModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

/**
 * The type Upload download controller test.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UploadDownloadControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private RestClient restClient;

    /**
     * Test upload json.
     *
     * @throws Exception the exception
     */
    @Test
    void testUploadJson() throws Exception {
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new ClassPathResource("file/other/txt/10KB.txt"));

        ResponseEntity<UploadInfoModel> response =
                this.restClient
                        .post()
                        .uri("http://localhost:" + port + "/upload")
                        .contentType(MediaType.MULTIPART_FORM_DATA)
                        .accept(MediaType.APPLICATION_JSON)
                        .body(body)
                        .retrieve()
                        .toEntity(UploadInfoModel.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
        assertNotNull(response.getBody());
        assertEquals("success", response.getBody().getStatus());
    }

    /**
     * Test upload xml.
     *
     * @throws Exception the exception
     */
    @Test
    void testUploadXml() throws Exception {
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new ClassPathResource("file/other/txt/10KB.txt"));

        ResponseEntity<UploadInfoModel> response =
                this.restClient
                        .post()
                        .uri("http://localhost:" + port + "/upload")
                        .contentType(MediaType.MULTIPART_FORM_DATA)
                        .accept(MediaType.APPLICATION_XML)
                        .body(body)
                        .retrieve()
                        .toEntity(UploadInfoModel.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_XML, response.getHeaders().getContentType());
        assertNotNull(response.getBody());
        assertEquals("success", response.getBody().getStatus());
    }

    /**
     * Test download.
     *
     * @throws Exception the exception
     */
    @Test
    void testDownload() throws Exception {
        byte[] bytes =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/download")
                        .retrieve()
                        .body(byte[].class);
        assertThat(
                bytes.length,
                anyOf(
                        is(1),
                        is(10),
                        is(100),
                        is(1024),
                        is(1024 * 10),
                        is(1024 * 100),
                        is(1024 * 1024),
                        is(1024 * 1024 * 10)));
    }

    /**
     * Test download size.
     *
     * @throws Exception the exception
     */
    @Test
    void testDownloadSize() throws Exception {
        byte[] bytes = null;
        bytes =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/download/1B")
                        .retrieve()
                        .body(byte[].class);
        assertThat(bytes.length, anyOf(is(1)));
        bytes =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/download/10B")
                        .retrieve()
                        .body(byte[].class);
        assertThat(bytes.length, anyOf(is(10)));
        bytes =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/download/100B")
                        .retrieve()
                        .body(byte[].class);
        assertThat(bytes.length, anyOf(is(100)));
        bytes =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/download/1KB")
                        .retrieve()
                        .body(byte[].class);
        assertThat(bytes.length, anyOf(is(1024)));
        bytes =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/download/10KB")
                        .retrieve()
                        .body(byte[].class);
        assertThat(bytes.length, anyOf(is(1024 * 10)));
        bytes =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/download/100KB")
                        .retrieve()
                        .body(byte[].class);
        assertThat(bytes.length, anyOf(is(1024 * 100)));
        bytes =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/download/1MB")
                        .retrieve()
                        .body(byte[].class);
        assertThat(bytes.length, anyOf(is(1024 * 1024)));
        bytes =
                this.restClient
                        .get()
                        .uri("http://localhost:" + port + "/download/10MB")
                        .retrieve()
                        .body(byte[].class);
        assertThat(bytes.length, anyOf(is(1024 * 1024 * 10)));
    }
}
