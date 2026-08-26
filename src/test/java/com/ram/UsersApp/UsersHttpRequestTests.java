package com.ram.UsersApp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UsersHttpRequestTests {

	@Autowired
	private WebTestClient webTestClient;

	@Test
	public void usersEndPointShouldReturnCollectionWithTwoUsers() throws Exception {
		webTestClient.get().uri("/users")
				.exchange()
				.expectStatus().isOk()
				.expectBodyList(User.class).value(users -> {
					assertThat(users).hasSizeGreaterThanOrEqualTo(2);
				});
	}

	@Test
	public void userEndPointPostNewUserShouldReturnUser() throws Exception {
		User newUser = new User(
				null,
				"dummy@email.com",
				"Dummy",
				null,
				"aw2s0me",
				Arrays.asList(UserRole.USER),
				true
		);

		webTestClient.post().uri("/users")
				.bodyValue(newUser)
				.exchange()
				.expectStatus().isOk()
				.expectBody(User.class).value(user -> {
					assertThat(user).isNotNull();
					assertThat(user.email()).isEqualTo("dummy@email.com");
				});
	}

	@Test
	public void userEndPointDeleteUserShouldReturnVoid() throws Exception {
		webTestClient.delete().uri("/users/norma@email.com")
				.exchange()
				.expectStatus().isNoContent();
	}

	@Test
	public void userEndPointFindUserShouldReturnUser() throws Exception {
		webTestClient.get().uri("/users/ximena@email.com")
				.exchange()
				.expectStatus().isOk()
				.expectBody(User.class).value(user -> {
					assertThat(user).isNotNull();
					assertThat(user.email()).isEqualTo("ximena@email.com");
				});
	}
}