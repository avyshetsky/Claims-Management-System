package com.ayushi.membermicroservice;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;

/**
 * 
 * Test class for MemberMicroserviceApplication
 *
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class MemberMicroserviceApplicationTests {
	@Mock
	MemberMicroserviceApplication memberMicroserviceApplication;

	@Test
	void contextLoads() {

		assertNotNull(memberMicroserviceApplication);
	}
}
