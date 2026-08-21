package com.ayushi.authorizationService.exception;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class Exception {

	@Mock
	private BadCredentialException fileNotFoundException;
	
	@Test
	public void testOneArgConstructor() {
		BadCredentialException exception = new BadCredentialException("File Not Found.");
		assertEquals("File Not Found.", exception.getMessage());
	}
	
	
}
