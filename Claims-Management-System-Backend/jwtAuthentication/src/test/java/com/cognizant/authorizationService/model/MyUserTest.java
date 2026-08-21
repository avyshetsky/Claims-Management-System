package com.ayushi.authorizationService.model;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import com.ayushi.authorizationService.model.MyUser;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class MyUserTest {

	@Mock
	MyUser user;

	@Test
	public void testAllArgumentConstructor() {
		MyUser user = new MyUser("1", "admin", "admin", " ");
		assertEquals("1", user.getMemberid());
		assertEquals("admin", user.getUsername());
		assertEquals("admin", user.getPassword());
		assertEquals(" ", user.getToken());
	}

	@Test
	public void testNoArgumentConstructor() {
		MyUser user = new MyUser();
		assertEquals(user, user);
	}

	@Test
	public void testSetter() {
		MyUser user = new MyUser();
		user.setUsername("abc");
		assertEquals("abc", user.getUsername());
	}

	@Test
	public void testEqualsMethod() {
		boolean equals = user.equals(user);
		assertTrue(equals);
	}

	@Test
	void testingMyUser() {
		user = new MyUser("1", "sowmya", "sowmya");
		user.setMemberid("1");
		user.setUsername("sowmya");
		user.setPassword("sowmya");

		assertEquals("1", user.getMemberid());
		assertEquals("sowmya", user.getUsername());
		assertEquals("sowmya", user.getPassword());

	}
}
