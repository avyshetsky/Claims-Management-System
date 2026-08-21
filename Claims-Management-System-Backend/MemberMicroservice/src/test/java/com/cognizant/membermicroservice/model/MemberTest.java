package com.ayushi.membermicroservice.model;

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
 * This class contains junit test cases for the Member model class 
 *
 */

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class MemberTest {

	@Mock
	private Member mem;

	/**
	 * 
	 * To Test Member is not null
	 */

	@Test
	@DisplayName("Checking whether Member class is loading or not.")
	void memberIsLoadedOrNot() {
		assertThat(mem).isNotNull();
	}

	/**
	 * 
	 * To Test Member constructor
	 */

	@DisplayName("Checking whether Member class is responding correctly or not.")
	@Test
	void testingMember() {

		mem = new Member(1, "Shivranjan", "912312312", 10000, "Male");
		mem.setMemberId(3);
		mem.setMemberName("Riteesh");
		mem.setPhoneNumber("8232323562");
		mem.setSalary(25000);
		mem.setGender("Male");

		assertEquals(3, mem.getMemberId());
		assertEquals("Riteesh", mem.getMemberName());
		assertEquals("8232323562", mem.getPhoneNumber());
		assertEquals(25000, mem.getSalary());
		assertEquals("Male", mem.getGender());

	}
}
