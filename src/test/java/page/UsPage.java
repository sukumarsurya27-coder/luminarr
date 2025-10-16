package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UsPage {
    WebDriver driver;

    public UsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[contains(text(),'About Us')]")
    WebElement aboutUsHeader;

    public String getHeader() {
        return aboutUsHeader.getText();
    }
}
