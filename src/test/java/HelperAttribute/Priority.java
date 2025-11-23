package HelperAttribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {

	
	@Test (priority = 1)
	public void Myntra(){
		Reporter.log("Myntra executed",true);
		
		
	}
	@Test (priority = 34)
	public void Amazon(){
		Reporter.log("Amazon executed",true);
	}
		
		@Test(priority = -2)
		public void Meesho(){
			Reporter.log("Meesho executed",true);
			
			
		}
		
		
		@Test(priority = -4)
		public void flipkart(){
			Reporter.log("flipkart executed",true);
			
			
		}
		
		
		@Test(priority = 2)
		public void snapdeal(){
			Reporter.log("snapdeal executed",true);
			
			
		}
		
		@Test(priority = 7)
		public void Nykaa(){
			Reporter.log("Nykaa executed",true);
			
			
		}
		
	}

