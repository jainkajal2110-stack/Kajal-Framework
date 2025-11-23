package HelperAttribute;
import org.testng.annotations.Test;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class dependsOn {
	@Test (enabled = true)
	public void Createacc(){
		Reporter.log("Createacc",true);
		
		
	}
	@Test (dependsOnMethods = "Createacc")
	public void edit(){
		Reporter.log("edit",true);
	}
		
		@Test(dependsOnMethods = "Createacc")
		public void delet(){
			Reporter.log("deletacc",true);
			
			
		}
}
