package stepDefs;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class CRMStepDef {
	
	
	@Before(value = "@SmokeTest" , order = 1)
	public void reamSmokeTestFile() {
		System.out.println("Reading smoke test property file...");
	}
	
	@Before(value = "@SmokeTest" , order = 2)
	public void initBrowChrome() {
		System.out.println("Initialize chrome...");
	}
	
	@Before(value = "@SmokeTest" , order = 3)
	public void nitSmokeDB() {
		System.out.println("Init DB...");
	}
	
	@Before(value = "@RegressionTest" , order = 1)
	public void readRegTestFile() {
		System.out.println(" Read Regression Test File...");
	}
	
	@Before(value = "@RegressionTest" , order = 2)
	public void initBrowEdge() {
		System.out.println("Initialize edge...");
	}
	

	@Given("User is logged in")
	public void user_is_logged_in() {
		System.out.println("User is logged in");
	}
	
	@When("User create a new Tasks")
	public void user_create_a_new_tasks() {
		System.out.println("User create a new Tasks");
	}


	
	
	@When("User create a new contact")
	public void user_create_a_new_contact() {
	    System.out.println("User create a new contact");
	}

		
	
	
	@When("User delete a contact")
	public void user_delete_a_contact() {
		System.out.println("User delete a contact");
	}

		
	
	
	@When("User view Tasks details")
	public void user_view_tasks_details() {
		System.out.println("User view Tasks details");
	}

		

	
	@When("User delete a Tasks")
	public void user_delete_a_tasks() {
		System.out.println("User delete a Tasks");
	}

		

	
	
	@When("User view contact details")
	public void user_view_contact_details() {
		System.out.println("User view contact details");
	}



}
