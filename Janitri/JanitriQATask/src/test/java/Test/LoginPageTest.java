package Test;

import Base.BaseTest;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    // Written testLoginButtonDisabledWhenFieldsAreEmpty test case to check login button is disabled while the fields are empty.
    // The test case will fail because the login button is Enabled while the fields are empty.
    @Test(priority = 1)
    public void testLoginButtonDisabledWhenFieldsAreEmpty() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clearEmail();
        loginPage.clearPassword();
        boolean isEnabled = loginPage.isLoginButtonEnabled();
        Assert.assertFalse(isEnabled, "Login button should be disabled when email and password are empty");
    }

    // Test Case to check password mask button
    // The Test case will get success because the while clicking on eye button the password is displaying.
    @Test(priority = 2)
    public void testPasswordMaskedButton() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clearEmail();
        loginPage.clearPassword();
        loginPage.setEmail(properties.getProperty("user"));
        loginPage.setPassword(properties.getProperty("password"));

        String initialType = loginPage.getPasswordFieldType();
        loginPage.clickPasswordMask();
        String newType = loginPage.getPasswordFieldType();

        // Assuming toggle switches between "password" and "text"
        Assert.assertNotEquals(initialType, newType, "Password masking toggle not working");
        Assert.assertTrue(newType.equals("text") || newType.equals("password"), "Invalid password field type after toggle");
    }

    // Written Test case to check "Invalid Credentials" message is displayed or not.
    // The Test case got success and error message is printed to console
    @Test(priority = 3)
    public void testInvalidLoginShowErrorMsg() {
        LoginPage loginPage = new LoginPage(driver);

        // Initial login attempt
        loginPage.clearEmail();
        loginPage.clearPassword();
        loginPage.setEmail(properties.getProperty("user"));
        loginPage.setPassword(properties.getProperty("password"));
        loginPage.clickLogin();

        // Check for notification error (if applicable)
        if (loginPage.isNotificationErrorMessageDisplayed()) {
            driver.navigate().refresh();
        }

        // Retry login with invalid credentials
        loginPage.clearEmail();
        loginPage.clearPassword();
        loginPage.setEmail(properties.getProperty("user"));
        loginPage.setPassword(properties.getProperty("password"));
        loginPage.clickLogin();

        // Validate invalid credentials message
        Assert.assertTrue(loginPage.isInvalidErrorMessageDisplayed(), "Invalid credential error message is not displayed");
        String actualErrorMessage = loginPage.getInvalidErrorMessage();
        System.out.println(actualErrorMessage);
    }

    // Test case to check the visibility of the elements on login page.
    @Test(priority = 4)
    public void testAllLoginPageElementsAreVisible() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.areAllLoginPageElementsDisplayed(), "Not all login page elements are visible");
    }
}