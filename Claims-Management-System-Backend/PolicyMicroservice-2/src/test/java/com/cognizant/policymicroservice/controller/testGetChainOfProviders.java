package com.ayushi.policymicroservice.controller;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ayushi.policymicroservice.client.AuthClient;
import com.ayushi.policymicroservice.model.AuthenticationResponse;
import com.ayushi.policymicroservice.model.ProviderPolicy;
import com.ayushi.policymicroservice.repository.ProviderPolicyRepo;

/*
 * test case for getChainOfProviders in policyMicroserviceController class
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class TestGetChainOfProviders {

	@InjectMocks
	private PolicyMicroserviceContoller controllerMock;

	@Mock
	private ProviderPolicy providerPolicy;

	@Mock
	private ProviderPolicyRepo providerRepo;

	@Mock
	private AuthClient authClient;

	/*
	 * test getChainOfProviders is working or not
	 */
	@Test
	void getChainOfProvidersTest() {

		AuthenticationResponse response = new AuthenticationResponse("token", true);
		ResponseEntity<ProviderPolicy> providers = new ResponseEntity<ProviderPolicy>(providerPolicy, HttpStatus.OK);
		when(authClient.getValidity("token")).thenReturn(response);
		assertEquals(providers.getStatusCode().value(),
				controllerMock.getChainOfProviders(1, "token").getStatusCode().value());
	}
}