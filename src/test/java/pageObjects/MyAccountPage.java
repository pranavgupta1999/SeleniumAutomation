package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    // WebElements
    @FindBy(xpath = "//h2[text()='My Account']") 
    private WebElement msgHeading;  // MyAccount Page heading

    @FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']") 
    private WebElement lnkLogout;   // Logout link

    // Action methods
    public boolean isMyAccountPageExists() {
        try {
            return msgHeading.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLogout() {
        // Sol 1
        lnkLogout.click();

        // Sol 2
        // lnkLogout.submit();

        // Sol 3
        // Actions act = new Actions(driver);
        // act.moveToElement(lnkLogout).click().perform();

        // Sol 4
        // JavascriptExecutor js = (JavascriptExecutor) driver;
        // js.executeScript("arguments[0].click();", lnkLogout);

        // Sol 5
        // lnkLogout.sendKeys(Keys.RETURN);

        // Sol 6
        // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // wait.until(ExpectedConditions.elementToBeClickable(lnkLogout)).click();
    }
}
