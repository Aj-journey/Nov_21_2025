package StepDefinitions;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import BaseLayer.BaseClass;
import PageLayer.RegisterPage;
import UtilityLayer.ExcelReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FaceStepDefiniton extends BaseClass{
	static RegisterPage rp;

@Given("User should be on register page")
public void user_should_be_on_register_page() {
    
	try {
		BaseClass.initilization();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	//Assert.assertEquals(true, driver.getCurrentUrl().contains("facebook"));
	
}

@When("User should enter all test data from Excel sheet {string} and row {int}")
public void user_should_enter_all_test_data_from_excel_sheet_and_row(String Sheetname, Integer RowNumber) throws IOException {
	String path=System.getProperty("user.dir")+"/src/main/java/TestDataLayer/July_DATADriver.xlsx";
	
	ExcelReader excl= new ExcelReader(path, Sheetname);
	
	String fname=excl.getTestData().get(RowNumber).get("Firstname").toString();
	String lname=excl.getTestData().get(RowNumber).get("Lastname").toString();
	String date=excl.getTestData().get(RowNumber).get("Date").toString();
	String month=excl.getTestData().get(RowNumber).get("Month").toString();
	String year=excl.getTestData().get(RowNumber).get("Year").toString();
	String gender=excl.getTestData().get(RowNumber).get("Gender").toString();
	String email=excl.getTestData().get(RowNumber).get("Email").toString();
	String password=excl.getTestData().get(RowNumber).get("Password").toString();
	
	 rp= new RegisterPage();
	rp.registrationFunctionality(fname, lname, date, month, year, gender, email, password);
	
}

@Then("User click on signup button")
public void user_click_on_signup_button() {
	 
	rp.signUpFunctionality();
}

}
