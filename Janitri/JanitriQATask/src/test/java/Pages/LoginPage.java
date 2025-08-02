package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    public WebDriver driver;
    public WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(id = "formEmail")
    private WebElement emailField;

    @FindBy(id = "formPassword")
    private WebElement passwordField;

    @FindBy(className = "passowrd-visible")
    private WebElement passwordMaskButton;

    @FindBy(className = "login-button")
    private WebElement loginButton;

    @FindBy(xpath = "//p[contains(@class, 'normal-text') and contains(text(), 'please allow Notifications')]")
    private WebElement notificationError;

    @FindBy(xpath = "//p[@class='normal-text' and contains(text(), 'Invalid Credentials')]")
    private WebElement invalidCredentialError;

    @FindBy(xpath = "//img[@alt='CDSCO']")
    private WebElement logoCDSCO;

    @FindBy(xpath = "//img[@alt='ISO ']")
    private WebElement logoISO;

    @FindBy(xpath = "//img[@alt='Janitri Logo']")
    private WebElement janitriLogo;

    @FindBy(xpath = "//p[@class='sub-title']")
    private WebElement subTitle;

    @FindBy(xpath = "//label[normalize-space()='User ID']")
    private WebElement userIDLabel;

    @FindBy(xpath = "//label[normalize-space()='Password']")
    private WebElement passwordLabel;

    @FindBy(xpath = "//div[@class='partner-and-supporter']")
    private WebElement partnersAndSupportersArea;

    public void setEmail(String email) {
        emailField.sendKeys(email);
    }

    public void setPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickPasswordMask() {
        passwordMaskButton.click();
    }

    public void clickLogin() {
        loginButton.click();
    }

    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }

    public boolean isNotificationErrorMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(notificationError));
            return notificationError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getNotificationErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(notificationError));
        return notificationError.getText();
    }

    public String getPasswordFieldType() {
        return passwordField.getAttribute("type");
    }

    public boolean isInvalidErrorMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(invalidCredentialError));
            return invalidCredentialError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getInvalidErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(invalidCredentialError));
        return invalidCredentialError.getText();
    }

    public boolean areAllLoginPageElementsDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(logoCDSCO));
            wait.until(ExpectedConditions.visibilityOf(logoISO));
            wait.until(ExpectedConditions.visibilityOf(janitriLogo));
            wait.until(ExpectedConditions.visibilityOf(subTitle));
            wait.until(ExpectedConditions.visibilityOf(userIDLabel));
            wait.until(ExpectedConditions.visibilityOf(passwordLabel));
            wait.until(ExpectedConditions.visibilityOf(passwordMaskButton));
            wait.until(ExpectedConditions.visibilityOf(loginButton));
            wait.until(ExpectedConditions.visibilityOf(partnersAndSupportersArea));

            return janitriLogo.isDisplayed() && subTitle.isDisplayed() && logoCDSCO.isDisplayed() &&
                    logoISO.isDisplayed() && userIDLabel.isDisplayed() && passwordLabel.isDisplayed() &&
                    passwordMaskButton.isDisplayed() && loginButton.isDisplayed() && partnersAndSupportersArea.isDisplayed();
        } catch (Exception e) {
            System.out.println("One or more login page elements not visible: " + e.getMessage());
            return false;
        }
    }

    public void clearEmail() {
        emailField.clear();
    }

    public void clearPassword() {
        passwordField.clear();
    }
}