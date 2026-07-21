package com.example.inventory;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.TestExecutionListeners;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestExecutionListeners(listeners = {
        org.springframework.test.context.support.DependencyInjectionTestExecutionListener.class,
        org.springframework.test.context.support.DirtiesContextTestExecutionListener.class,
        org.springframework.test.context.transaction.TransactionalTestExecutionListener.class
})
class SmokeTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void dashboardLoadsAndShowsSeededItems() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Wireless Keyboard");
        assertThat(response.getBody()).contains("Inventory Dashboard");
        assertThat(response.getBody()).contains("Add Item");
    }

    @Test
    void addItemPageLoads() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/add", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Add New Item");
        assertThat(response.getBody()).contains("<form");
    }

    @Test
    void editItemPageLoadsForExistingItem() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/edit/1", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Edit Item #");
        assertThat(response.getBody()).contains("<form");
    }

    @Test
    void unknownRouteReturns404() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/no-such-route", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
