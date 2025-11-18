package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import drivers.insdriver;

public class Loginsteps {

    WebDriver driver = insdriver.getDriver();

    @Given("user is on the login page")
    public void userIsOnTheLoginPage() throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);
    }

    @When("user enters username {string} and password {string}")
    public void userEntersUsernameAndPassword(String username, String password) {
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
    }

    @When("clicks on the login button")
    public void clicksOnTheLoginButton() {
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @Then("user should be redirected to the dashboard")
    public void userShouldBeRedirectedToTheDashboard() {
        boolean result = driver.getCurrentUrl().contains("dashboard");
        if (!result) {
            throw new AssertionError("User is NOT redirected to dashboard! (Fail expected for screenshot test)");
        }
        System.out.println("Dashboard result: " + result);
    }

    @But("user should not redirected to dashboard")
    public void userShouldNotRedirectedToDashboard() {
        boolean result = driver.getCurrentUrl().contains("dashboard");
        if (result) {
            throw new AssertionError("Should NOT be redirected to dashboard!");
        }
        System.out.println("Login Failed? " + !result);
    }
}
