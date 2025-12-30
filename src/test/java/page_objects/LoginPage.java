package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage  extends BasePage {
	
	public LoginPage (WebDriver driver) {
		
		super(driver);
		
	}
	//locators for login
	@FindBy (xpath="//a[normalize-space()='Signup / Login']")
	WebElement btnSignupLogin;
	
	@FindBy(xpath="//input[@data-qa='login-email']")
	WebElement loginEmailField;
	
	@FindBy(xpath="//input[@type='password']")
	WebElement passwordLoginField;
	
	@FindBy(xpath="//button[@data-qa='login-button']")
	WebElement loginBtn;
	
	@FindBy(xpath="//a[contains(text(),'Logged in as')]//b")
    WebElement usernameLabel;	
	
	@FindBy(xpath="//p[normalize-space()='Your email or password is incorrect!']")
	WebElement errorMsg;
	
	// locators for new user sign up
	@FindBy(xpath="//input[@placeholder='Name']")
	WebElement nameField;
	
	@FindBy(xpath="//input[@data-qa='signup-email']")
	WebElement newEmailFeld;
	
	@FindBy(xpath="//button[normalize-space()='Signup']")
	WebElement newSignUpBtn;
	
	@FindBy(xpath="//p[normalize-space()='Email Address already exist!']")
	WebElement emailAdressExist;
	
	
	
	
	
	//methods
	//login field
	public void clickSignupLoginBtn ()
	{
		waitForClickable(btnSignupLogin).click();
	}
	
	public void enterEmail(String email)
	{
		loginEmailField.sendKeys(email);
	}
	
	public void enterPassword(String password)
	{
		passwordLoginField.sendKeys(password);
	}
	
	public void clickLoginButton()
	{
		loginBtn.click();
	}
	
	public boolean isUserLoggedIn(String expectedName) {
	    return usernameLabel.getText().equals(expectedName);
	}
	
	public String getErrorMsg() {
	    return errorMsg.getText();
	}
	
	public boolean isSignUpBtnDisplay()
	{
		return btnSignupLogin.isDisplayed();
	}
	
	//new user signup
	public void enterNewName(String newName)
	{
		nameField.clear();
		nameField.sendKeys(newName);
	}
	
	public void enterNewEmail(String enterNewEmail)
	{
		newEmailFeld.clear();
		newEmailFeld.sendKeys(enterNewEmail);
	}
	
	public void clickSignup()
	{
		newSignUpBtn.click();
	}
	
	public String getExistErrorMsg()
	{
		return emailAdressExist.getText();
	}
	

	
	

	
	
	
	
	
	
	
	
	
	

}
