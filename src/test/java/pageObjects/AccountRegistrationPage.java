package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}

	// WebElements
	@FindBy(xpath = "//input[@id='input-firstname']")
	private WebElement txtFirstname;

	@FindBy(xpath = "//input[@id='input-lastname']")
	private WebElement txtLastname;

	@FindBy(xpath = "//input[@id='input-email']")
	private WebElement txtEmail;

	@FindBy(xpath = "//input[@id='input-telephone']")
	private WebElement txtTelephone;

	@FindBy(xpath = "//input[@id='input-password']")
	private WebElement txtPassword;

	@FindBy(xpath = "//input[@id='input-confirm']")
	private WebElement txtConfirmPassword;

	@FindBy(xpath = "//input[@name='agree']")
	private WebElement chkPolicy;

	@FindBy(xpath = "//input[@value='Continue']")
	private WebElement btnContinue;

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	private WebElement msgConfirmation;

	// Action Methods
	public void setFirstName(String fname) {
		txtFirstname.sendKeys(fname);
	}

	public void setLastName(String lname) {
		txtLastname.sendKeys(lname);
	}

	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}

	public void setTelephone(String tel) {
		txtTelephone.sendKeys(tel);
	}

	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}

	public void setConfirmPassword(String pwd) {
		txtConfirmPassword.sendKeys(pwd);
	}

	public void acceptPrivacyPolicy() {
		chkPolicy.click();
	}

	public void clickContinue() {
		// Solution 1: Direct click
		btnContinue.click();

		// Solution 2: Using submit()
		// btnContinue.submit();

		// Solution 3: Using Actions class
		// Actions act = new Actions(driver);
		// act.moveToElement(btnContinue).click().perform();

		// Solution 4: Using JavaScriptExecutor
		// JavascriptExecutor js = (JavascriptExecutor) driver;
		// js.executeScript("arguments[0].click();", btnContinue);

		// Solution 5: Using Keyboard (Enter key)
		// btnContinue.sendKeys(Keys.RETURN);

		// Solution 6: Explicit wait until clickable
		// WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// mywait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
	}

	public String getConfirmationMsg() {
		try {
			return msgConfirmation.getText();
		} catch (Exception e) {
			return null; // safer than returning exception text
		}
	}
}
