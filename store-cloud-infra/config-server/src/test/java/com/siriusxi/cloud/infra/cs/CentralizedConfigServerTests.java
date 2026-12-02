package com.siriusxi.cloud.infra.cs;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@SpringBootTest(
    webEnvironment = RANDOM_PORT,
    properties = {"spring.profiles.active=native", "spring.security.user.name=test-user",
        "spring.security.user.password=test-password", "encrypt.key=test-key"})
class CentralizedConfigServerTests {
  @Autowired TestRestTemplate client;

  @Test
  void encryptionRequiresAuthenticationAndAcceptsBasicAuthWithoutCsrfToken() {
    assertThat(client.postForEntity("/encrypt", "test-value", String.class).getStatusCode())
        .isEqualTo(UNAUTHORIZED);

    assertThat(client.withBasicAuth("test-user", "test-password")
        .postForEntity("/encrypt", "test-value", String.class).getStatusCode())
        .isEqualTo(OK);
  }
}
