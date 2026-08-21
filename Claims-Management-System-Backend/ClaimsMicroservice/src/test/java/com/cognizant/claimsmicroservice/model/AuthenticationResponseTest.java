package com.ayushi.claimsmicroservice.model;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

/**
 * 
 * This class contains test cases for the AuthenticationResponse model class
 * which are written using junit
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class AuthenticationResponseTest {

	@Mock
	public AuthenticationResponse response;
	
	
	@BeforeEach
	void setUp() {
		response = new AuthenticationResponse();
		response.setJwtToken("dummy-token");
		response.setValid(true);
	}
	
	/**
	 * 
	 * Testing the allargsConstructor
	 */
	@Test
	public void AllArgConstTest() {
		AuthenticationResponse auth=new AuthenticationResponse("dummy-token",true);
		assertEquals(response.getValid(), auth.getValid());
		assertEquals(response.getJwtToken(), auth.getJwtToken());
		
		}
	
	
	/**
	 * 
	 * Testing the noargsConstructor
	 */
	@Test
	public void testNoArgsConstructor() {
		
		AuthenticationResponse response = new AuthenticationResponse();
		assertEquals(response, response);
	}
	
	@Test
	public void testEqualsMethod() {
		boolean equals = response.equals(response);
		assertTrue(equals);
	}
	
	@Test
	public void testHashCodeMethod() {
		int hashCode = response.hashCode();
		assertEquals(hashCode, response.hashCode());
	}
	
}
