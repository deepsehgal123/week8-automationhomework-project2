package testsuits;


import browserfactory.BaseTest;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;

public class ForgotPasswordTest extends BaseTest {

    @Test
    public void userShouldNavigateToForgotPasswordPageSuccessfully() {
        // 1) Click on the 'Forgot your password?' link
        driver.findElement(By.cssSelector("p.orangehrm-login-forgot a")).click();

        // 2) Verify the text "Reset Password"
        String expectedResetText = "Reset Password";
        String actualResetText = driver.findElement(By.xpath("//h6")).getText();
        Assert.assertEquals(actualResetText, expectedResetText, "Reset Password page not displayed!");

        // 3) Click on the 'Cancel' button
        driver.findElement(By.xpath("//button[contains(normalize-space(.),'Cancel')]")).click();

        // 4) Verify the text "Login" on the login page
        String expectedLoginText = "Login";
        String actualLoginText = driver.findElement(By.xpath("//h5")).getText();
        Assert.assertEquals(actualLoginText, expectedLoginText, "Login page not displayed after cancel!");
    }
}