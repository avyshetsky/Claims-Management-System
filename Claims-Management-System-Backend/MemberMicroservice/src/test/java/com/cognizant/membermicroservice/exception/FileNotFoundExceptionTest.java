package com.ayushi.membermicroservice.exception;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;

/**
 * 
 * This class test the FileNotFoundException class
 * 
 *
 */

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class FileNotFoundExceptionTest {

	@Mock
	private FileNotFoundException fileNotFoundException;

	@Test
	public void testOneArgConstructor() {
		FileNotFoundException exception = new FileNotFoundException("File Not Found.");
		assertEquals("File Not Found.", exception.getMessage());
	}

	@Test
	public void testNoArgConstructor() {
		FileNotFoundException exception = new FileNotFoundException();
		assertEquals(null, exception.getMessage());
	}
}
