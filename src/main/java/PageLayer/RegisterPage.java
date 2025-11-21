package PageLayer;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import BaseLayer.BaseClass;
import UtilityLayer.DropDownHandle;
import UtilityLayer.WebelementUtils;

public class RegisterPage extends BaseClass{

	@FindBy(name="firstname")
	WebElement fname;
	
	@FindBy(name="lastname")
	WebElement sname;
	
	
	@FindBy(id="day")
	WebElement date;
	
	
	@FindBy(id="month")
	WebElement month;
	
	
	@FindBy(id="year")
	WebElement year;
	
	@FindBys(@FindBy(xpath="//span[@class='_5k_2 _5dba']"))
	List<WebElement> genderList;
	
	
	@FindBy(name="reg_email__")
	WebElement email;
	
	
	@FindBy(name="reg_passwd__")
	WebElement newPassw;
	
	
	@FindBy(name="websubmit")
	WebElement signUp;
	
	
	public RegisterPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	public void registrationFunctionality(String Fname,String Lname,String Date,String Month,String Year,String Gender,String Email,String password)
	{
		WebelementUtils.sendkeys(fname, Fname);
		WebelementUtils.sendkeys(sname, Lname);
		DropDownHandle.dropdownHandle(date, Date);
		DropDownHandle.dropdownHandle(month, Month);
		DropDownHandle.dropdownHandle(year,Year);
		WebelementUtils.radioButton(genderList, Gender);
		WebelementUtils.sendkeys(email, Email);
		WebelementUtils.sendkeys(newPassw, password);	
	}
	
	public void signUpFunctionality()
	{
		WebelementUtils.click(signUp);
	}
}
