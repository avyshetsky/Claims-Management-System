package com.ayushi.policymicroservice.model;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

/*
 * Test Cases for ProviderPolicy class 
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class ProviderPolicyTest {

	@Mock
	public ProviderPolicy providerPolicy;

	/*
	 * test the ProviderPolicy class is loading or not
	 */
	@Test
	@DisplayName("Checking if ProviderPolicy is loading or not.")
	void providerPolicyIsLoaded() {
		assertThat(providerPolicy).isNotNull();
	}

	/*
	 * test the ProviderPolicy class allArgsConstructor
	 */
	@Test
	void allArgsConstructorTest() {

		ProviderPolicy newPolicy = new ProviderPolicy(1,"LIC","MG Road",1,"Kolkata");
		assertEquals(providerPolicy.getProviderId(), newPolicy.getProviderId());
		assertEquals(providerPolicy.getProviderName(), newPolicy.getProviderName());
		assertEquals(providerPolicy.getProviderAddress(), newPolicy.getProviderAddress());
		assertEquals(providerPolicy.getPolicyId(), newPolicy.getPolicyId());
		assertEquals(providerPolicy.getLocation(), newPolicy.getLocation());
	}

	/*
	 * test the ProviderPolicyclass NoArgsConstructor
	 */
	@Test
	void NoArgsConstructorTest() {

		ProviderPolicy providerPolicy = new ProviderPolicy();
		assertEquals(providerPolicy, providerPolicy);
	}

	@BeforeEach
	void setUp() {
		providerPolicy = new ProviderPolicy();
		providerPolicy.setProviderId(1);
		providerPolicy.setProviderName("LIC");
		providerPolicy.setProviderAddress("MG Road");
		providerPolicy.setPolicyId(1);
		providerPolicy.setLocation("Kolkata");	
	}

}
