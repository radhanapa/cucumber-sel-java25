package stepdefinitions;

import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSteps {
    WebDriver driver;

    @Given("user on login page")
    public void user_on_login_page() {
      System.out.println("Given block");
      driver=new ChromeDriver();
      driver.get("https://practicetestautomation.com/practice-test-login/");
    }
    @When("user enters {string} and {string} as credentials")
    public void user_enters_and_as_credentials(String string, String string2) {
        System.out.println("When block");
        driver.findElement(By.id("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
    }
    @When("user click on submit")
    public void user_click_on_submit() {
        System.out.println("And block");
        driver.findElement(By.id("submit")).click();
    }

    @Then("user logins successfully")
    public void user_logins_successfully() {
        System.out.println("Then block");
        String actualText = driver.findElement(By.tagName("h1")).getText();
        Assertions.assertTrue(actualText.equalsIgnoreCase("Logged In Successfully"));
    }

}
