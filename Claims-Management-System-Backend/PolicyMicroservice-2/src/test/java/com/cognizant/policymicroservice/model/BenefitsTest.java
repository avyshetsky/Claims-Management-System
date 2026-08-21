package com.ayushi.policymicroservice.model;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

/*
 * Test Cases for Benefits class
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class BenefitsTest {

	@Mock
	public Benefits benefits;
	
	/*
	 * test the benefits class is loading or not
	 */
	@Test
	@DisplayName("Checking if benefits is loading or not.")
	 void benefitsIsLoaded() {
		assertThat(benefits).isNotNull();
	}
	
	/*
	 * test if benefits class is working or not
	 */
	@Test
	@DisplayName("Checking if Benefits class is working properly")
	void testBenefits() {
		benefits = new Benefits(201, "Free Monthly Health Checkup");
		assertEquals(201, benefits.getBenefitId());
		assertEquals("Free Monthly Health Checkup", benefits.getBenefitName());
	}
}
