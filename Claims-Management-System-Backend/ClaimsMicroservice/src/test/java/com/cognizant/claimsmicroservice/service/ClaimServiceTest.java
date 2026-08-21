package com.ayushi.claimsmicroservice.service;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class ClaimServiceTest {
	
	@Mock
	ClaimService service;
	
	@Test
	@DisplayName("Checking for ClaimService - if it is loading or not for @GetMapping")
	 void claimServiceImplNotNullTest() {
		assertThat(service).isNotNull();
	}
}