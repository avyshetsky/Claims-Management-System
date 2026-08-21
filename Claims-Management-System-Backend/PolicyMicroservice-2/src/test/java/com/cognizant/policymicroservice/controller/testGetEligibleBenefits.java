
package com.ayushi.policymicroservice.controller;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ayushi.policymicroservice.client.AuthClient;
import com.ayushi.policymicroservice.model.AuthenticationResponse;
import com.ayushi.policymicroservice.model.Benefits;
import com.ayushi.policymicroservice.model.MemberPolicy;
import com.ayushi.policymicroservice.repository.MemberPolicyRepo;
import com.ayushi.policymicroservice.service.GetEligibleBenefitsService;

/*
 * test case for getEligibleBenefits in policyMicroserviceController class
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class TestGetEligibleBenefits {
	@InjectMocks
	PolicyMicroserviceContoller controllerMock;

	@Mock
	MemberPolicy memberPolicy;

	@Mock
	AuthClient authClient;

	@Mock
	List<Benefits> benefitDetails;
	
	@Mock
	GetEligibleBenefitsService getEligibleBenefitsService;

	@Mock
	private MemberPolicyRepo memberRepoMock;
	@Mock
	private AuthClient authClientMock;

	/*
	 * test the getEligibleBenefits method
	 */
	@Test
	void GetEligibleBenefits_test() {
		AuthenticationResponse response = new AuthenticationResponse("token", true);
		ResponseEntity<MemberPolicy> benefits = new ResponseEntity<MemberPolicy>(memberPolicy, HttpStatus.OK);
		when(authClient.getValidity("token")).thenReturn(response);
		assertEquals(benefits.getStatusCode().value(),
				controllerMock.getEligibleBenefits(1, 1, "token").getStatusCode().value());
		        
	}
}
