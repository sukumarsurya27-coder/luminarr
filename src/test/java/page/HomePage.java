package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Shop")
    WebElement shopMenu;

    @FindBy(linkText = "Dance Costume")
    WebElement danceCostumeMenu;

    @FindBy(linkText = "Custom Wear")
    WebElement customWearMenu;

    @FindBy(linkText = "About Us")
    WebElement aboutUsMenu;

    @FindBy(linkText = "Contact Us")
    WebElement contactUsMenu;

    // Actions
    public void goToShop() {
        shopMenu.click();
    }

    public void goToDanceCostume() {
        danceCostumeMenu.click();
    }

    public void goToCustomWear() {
        customWearMenu.click();
    }

    public void goToAboutUs() {
        aboutUsMenu.click();
    }

    public void goToContactUs() {
        contactUsMenu.click();
    }
}
 