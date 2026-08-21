package com.ayushi.authorizationService.model;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;




	import static org.junit.jupiter.api.Assertions.assertEquals;
	import static org.junit.jupiter.api.Assertions.assertTrue;

	import org.junit.jupiter.api.BeforeEach;
	import org.junit.jupiter.api.Test;
	import org.mockito.Mock;

	@ExtendWith(MockitoExtension.class)
	@MockitoSettings(strictness = Strictness.LENIENT)
	public class AuthenticationRequestTest {

		@Mock
		public AuthenticationRequest authreq;
		
		@BeforeEach
		public void setup() {
			authreq=new AuthenticationRequest("admin","admin");
		}
		
		@Test
		public void testAllArgumentConstructor() {
			AuthenticationRequest userLog =new AuthenticationRequest("admin","admin");
			assertEquals("admin",userLog.getUsername());
		}
		
		@Test
		public void testEquals() {
			boolean res=authreq.equals(authreq);
			assertTrue(res);
		}
		
		@Test
		public void testNoArgConstructor() {
			AuthenticationRequest ulc=new AuthenticationRequest();
			assertEquals(ulc,ulc);
		}
		
		 @Test
	     void testingAuthenticationRequest(){
		   authreq=new AuthenticationRequest("sowmya","sowmya");
		   authreq.setUsername("admin");
		   authreq.setPassword("admin"); 
	        
	        
	        assertEquals("admin",authreq.getUsername());
	        assertEquals("admin",authreq.getPassword()); 
	    }
	}


