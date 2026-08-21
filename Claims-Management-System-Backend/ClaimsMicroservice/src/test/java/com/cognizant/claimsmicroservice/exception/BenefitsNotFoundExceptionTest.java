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
class BenefitsNotFoundExceptionTest {

	@Mock
	private BenefitsNotFoundException benefitsNotFoundException;

	@Test
	public void testOneArgConstructor() {
		benefitsNotFoundException = new BenefitsNotFoundException("File Not Found.");
		assertEquals("File Not Found.", benefitsNotFoundException.getMessage());
	}

	@Test
	public void testNoArgConstructor() {
		benefitsNotFoundException = new BenefitsNotFoundException();
		assertEquals(null, benefitsNotFoundException.getMessage());
	}
}
