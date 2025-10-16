package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
//import io.github.bonigarcia.wdm.WebDriverManager;
import page.*;

public class SanskrithiiiTest {
    WebDriver driver;
    HomePage homePage;
    ShopPage shopPage;
    DanceCostumePage danceCostumePage;
    WearPage Page;
    UsPage UsPage;
    Contact contact;

    @BeforeClass
    public void setup() {
        //WebDriver.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.sanskritiboutique.com");

        homePage = new HomePage(driver);
        shopPage = new ShopPage(driver);
        danceCostumePage = new DanceCostumePage(driver);
        WearPage WearPage = new WearPage(driver);
       UsPage = new UsPage(driver);
        contact = new Contact(driver);
    }

    @Test
    public void testWorkflow() throws InterruptedException {
        // Shop Page
        homePage.goToShop();
        shopPage.selectFirstProduct();
        shopPage.addToCart();

        // Dance Costume Page
        homePage.goToDanceCostume();
        danceCostumePage.selectCostume();
        danceCostumePage.addToCart();

        WearPage customWearPage = null;
		// Custom Wear Page
        customWearPage.fillCustomForm("Surya", "surya@example.com", "Custom kurti design");
        customWearPage.submitForm();

        // About Us
        homePage.goToAboutUs();

        // Contact Us
        homePage.goToContactUs();
        contact.fillContactForm("Surya", "surya@example.com", "Hello, I want to know about your dresses");
        contact.submitContactForm();

        Thread.sleep(2000);
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}
