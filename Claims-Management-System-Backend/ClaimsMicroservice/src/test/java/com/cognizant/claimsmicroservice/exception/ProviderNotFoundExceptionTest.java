package com.ayushi.claimsmicroservice.exception;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class ProviderNotFoundExceptionTest {

	@Mock
	private ProviderNotFoundException providerNotFoundException;

	@Test
	public void testOneArgConstructor() {
		providerNotFoundException = new ProviderNotFoundException("provider Not Found.");
		assertEquals("provider Not Found.", providerNotFoundException.getMessage());
	}

	@Test
	public void testNoArgConstructor() {
		providerNotFoundException = new ProviderNotFoundException();
		assertEquals(null, providerNotFoundException.getMessage());
	}
}
