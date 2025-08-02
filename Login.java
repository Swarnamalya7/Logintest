package Stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class Login {
    WebDriver driver;

    @Given("User launches edge browser")
    public void user_launches_chrome_browser() {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\deepi\\Selenium\\edgedriver_win64 (1)\\ms:edgeOptions");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @When("User opens Gmail login page")
    public void user_opens_gmail_login_page() {
        driver.get("https://accounts.google.com/");
    }

    @When("User enters valid email and password")
    public void user_enters_valid_email_and_password() throws InterruptedException {
        driver.findElement(By.id("identifierId")).sendKeys("swarnamalyadr@gmail.com");
        driver.findElement(By.xpath("//*[@id=\"identifierNext\"]/div/button/span")).click();
        driver.findElement(By.name("Passwd")).sendKeys("Dee7502!!@");
        driver.findElement(By.xpath("//*[@id=\"passwordNext\"]/div/button/span")).click();
        Thread.sleep(5000);
    }

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        System.out.println("Login successful");
        driver.quit();
    }
}
