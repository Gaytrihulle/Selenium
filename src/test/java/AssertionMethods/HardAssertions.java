package AssertionMethods;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class HardAssertions {

	@Test
	public void main1()
	{
		/*
		String expected_url = "https://demowebshop.tricentis.com/";
		String actual_url = "https://demowebshop.tricentis.com/";

		assertEquals(actual_url, expected_url,"both url is not same");      //assertEquals()
		System.out.println("both url is same");
		
		
		//assertNotEquals(actual_url, expected_url,"both url is same");         //assertNotEquals()
		//System.out.println("both url is not same");
		
		int a = 10;
		int b = 1;
		assertTrue(a==b,"a and b value is not same....");                       //assertTrue()
		System.out.println("a and b value is same");
		
		assertFalse(a==b,"a and be value is same");                            //asserfalse()
		System.out.println("a nad b value is not same");
		
		assertTrue(a!=b,"a and b value is  same");
		System.out.println("a and b value is not same");
		*/
		
		String str = null;
		String str1 = "Data";
		
		//assertNull(str,"str contains data");       //pass
		assertNull(str1,"str contains data");            //fail
        System.out.println("str contains null");
        
        //assertNotNull(str1,"str contains null");       //pass
      //  assertNotNull(str,"str contains null");       //fail
       // System.out.println("str contains data");
        
        
	}
}
