package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // WebElements
    @FindBy(xpath = "//*[@id='top-links']/ul/li[2]/a/span[1]")
    private WebElement lnkMyAccount;

    @FindBy(xpath = "//*[@id='top-links']/ul/li[2]/ul/li[1]/a")
    private WebElement lnkRegister;

    @FindBy(linkText = "Login") 
    private WebElement lnkLogin;

    // Action methods
    public void clickMyAccount() {
        lnkMyAccount.click();
    }

    public void clickRegister() {
        lnkRegister.click();
    }

    public void clickLogin() {
        lnkLogin.click();
    }
}
