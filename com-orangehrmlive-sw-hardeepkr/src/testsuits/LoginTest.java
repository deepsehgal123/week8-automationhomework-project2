package testsuits;

import browserfactory.BaseTest;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;

public class LoginTest extends BaseTest {

    @Test
    public void userShouldLoginSuccessfullyWithValidCredentials() {
        // 1) Enter "Admin" username
        driver.findElement(By.name("username")).sendKeys("Admin");

        // 2) Enter "admin123" password
        driver.findElement(By.name("password")).sendKeys("admin123");

        // 3) Click on the 'Login' button
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // 4) Verify the 'Dashboard' text is displayed
        String expectedText = "Dashboard";
        String actualText = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();
        Assert.assertEquals(actualText, expectedText, "Dashboard is not displayed!");
    }
}