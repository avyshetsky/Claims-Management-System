package com.ayushi.membermicroservice.dto;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

/**
 * 
 * This class contains junit test cases for the ClaimStatusDTO class 
 * 
 */

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class ClaimStatusDTOTest {

	@Mock
	private ClaimStatusDTO csd;

	/**
	 *To Test ClaimStatusDTO is not null
	 */

	@Test
	@DisplayName("Checking whether ClaimStatusDTO class is loading or not.")
	void claimStatusDTOIsLoadedOrNot() {
		assertThat(csd).isNotNull();
	}

	/**
	 * To Test ClaimStatusDTO constructor
	 */

	@DisplayName("Checking  whether class is responding correctly or not.")
	@Test
	void testingMember() {

		csd = new ClaimStatusDTO("Not Claimed", "Medibuddy Claim");
		csd.setClaimStatus("Claimed");
		csd.setDescription("LIC Claim");

		assertEquals("Claimed", csd.getClaimStatus());
		assertEquals("LIC Claim", csd.getDescription());

	}
}
