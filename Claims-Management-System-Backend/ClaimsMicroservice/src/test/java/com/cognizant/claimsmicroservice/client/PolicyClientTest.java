package com.ayushi.claimsmicroservice.client;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import com.ayushi.claimsmicroservice.model.ProviderPolicy;
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class PolicyClientTest {

	@Mock
	PolicyClient policyClient;
	
	List<ProviderPolicy> providers;
	@BeforeEach
	void setUp() throws Exception {
		providers = new ArrayList<>();
		ProviderPolicy p1 = new ProviderPolicy();
		ProviderPolicy p2 = new ProviderPolicy();
		ProviderPolicy p3 = new ProviderPolicy();
		
		p1.setPolicyId(1);
		p1.setLocation("Jaipur");
		p1.setProviderAddress("market");
		p1.setProviderId(1);
		p1.setProviderName("ABC hospital");
		
		p2.setPolicyId(1);
		p2.setLocation("Nagpur");
		p2.setProviderAddress("awa");
		p2.setProviderId(2);
		p2.setProviderName("XYZ hospital");
		
		p3.setPolicyId(1);
		p3.setLocation("Jalandhar");
		p3.setProviderAddress("Model town");
		p3.setProviderId(3);
		p3.setProviderName("Piims hospital");
		
		providers.add(p1);
		providers.add(p2);
		providers.add(p3);
	}

	@Test
	void policyClientIsLoadedtest() {
		 assertThat(policyClient).isNotNull();   
	}
	
	@Test
	void getChainOfProviders() {
		when(policyClient.getChainOfProviders(1,"dummy-token")).thenReturn(providers);
	
		//Mockito.doReturn(providers).when(policyClient.getChainOfProviders(1,"dummy-token"));
		assertEquals(providers, policyClient.getChainOfProviders(1,"dummy-token")); 
		
		
	}

}
