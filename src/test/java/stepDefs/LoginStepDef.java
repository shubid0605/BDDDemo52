package stepDefs;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDef {
  
	WebDriver driver;
  
	  
	  @Given("User is on login page")
	  public void user_is_on_login_page() {
	      // Write code here that turns the phrase above into concrete actions
		  driver = new ChromeDriver();
		  driver.get("https://www.saucedemo.com");
	      //throw new io.cucumber.java.PendingException();
	  }
	  
	  
	  
//	  @And("User enters {string} and {string} credentials")
//	  public void user_enters_and_credentials(String strUser, String strPwd) {
//		  WebElement uname = driver.findElement(By.id("user-name"));
//		  uname.sendKeys(strUser);
//		  WebElement pwd = driver.findElement(By.id("password"));
//		  pwd.sendKeys(strPwd);
//		  WebElement btnLogin = driver.findElement(By.id("login-button"));
//		  btnLogin.click();;
//	  }
	  
//	  @And("User enters credentials")
//	  public void user_enters_credentials() {
//	      // Write code here that turns the phrase above into concrete actions
//		  WebElement uname = driver.findElement(By.id("user-name"));
//		  uname.sendKeys("standard_user");
//		  WebElement pwd = driver.findElement(By.id("password"));
//		  pwd.sendKeys("secret_sauce");
//		  WebElement btnLogin = driver.findElement(By.id("login-button"));
//		  btnLogin.click();
//	      //throw new io.cucumber.java.PendingException();
//	  }
	  
	  @And("User enters credentials")
	  public void user_enters_credentials(DataTable dataTable) {
		  List<List<String>> users = dataTable.asLists();
		  String strUser = users.get(0).get(0);
		  String strPwd = users.get(0).get(1);
		  
	  WebElement uName = driver.findElement(By.id("user-name"));
	  uName.sendKeys(strUser);
		  WebElement pwd = driver.findElement(By.id("password"));
		  pwd.sendKeys(strPwd);
		  
	  WebElement btnLogin = driver.findElement(By.id("login-button"));
		  btnLogin.click();
	  }
	  
	  
	  @When("User add item")
	  public void user_add_item(DataTable dataTable) {
		  List<List<String>> items = dataTable.asLists();
		  String itemName = items.get(0).get(0);
		  String itemXpath = "//div[contains(text(),'" + itemName + "')]";
		  WebElement itemElem = driver.findElement(By.xpath(itemXpath));
				  itemElem.click();
				  System.out.println("abc");
		  driver.findElement(By.id("add-to-cart")).click();
	      }
	  
	  
	  
	  @Then("Should display list page")
	  public void should_display_list_page() {
	      // Write code here that turns the phrase above into concrete actions
		  WebElement header = driver.findElement(By.className("title"));
		  Assert.assertTrue(header.isDisplayed());
	     // throw new io.cucumber.java.PendingException();
	  }
	  
	  @When("User enters wrong credentials")
	  public void user_enters_wrong_credentials() {
	      // Write code here that turns the phrase above into concrete actions
		  WebElement uname = driver.findElement(By.id("user-name"));
		  uname.sendKeys("standard_user");
		  WebElement pwd = driver.findElement(By.id("password"));
		  pwd.sendKeys("secret_sauce1");
		  WebElement btnLogin = driver.findElement(By.id("login-button"));
		  btnLogin.click();
	     // throw new io.cucumber.java.PendingException();
	  }
	  @Then("Should display error message")
	  public void should_display_error_message() {
	      // Write code here that turns the phrase above into concrete actions
		  WebElement errMsg = driver.findElement(By.cssSelector("div.error-message-container.error"));
		  Assert.assertTrue(errMsg.isDisplayed());
	     // throw new io.cucumber.java.PendingException();
	  }
	  
	  

/*@When("User add item")
public void user_add_item() {
    // Write code here that turns the phrase above into concrete actions
   // throw new io.cucumber.java.PendingException();
	//List<List<String>> items = dataTable.asL
	WebElement items = driver.findElement(By.cssSelector("div.cart_item_label"));
	WebElement items = driver.findElement(By.cssSelector("div.cart_item_label"));
} */
	  
	  
	  
@Then("item should be added to cart")
public void tem_should_be_added_to_cart() {
   driver.findElement(By.cssSelector("a.shopping_cart_link")).click();
   WebElement items = driver.findElement(By.cssSelector("div.cart_item_label"));
   Assert.assertTrue(items.isDisplayed());
}
	  
	  @After
	  
	  public void attachScreen(Scenario scenario) {
		  if(scenario.isFailed()) {
			  TakesScreenshot screen = (TakesScreenshot) driver;
			  byte[] img = screen.getScreenshotAs(OutputType.BYTES);
			  scenario.attach(img, "image/png", "FailedScenarioImage");
			  
		  }
		  
	  }
	  
	  
	  
	  
	  
	  
	  
  }