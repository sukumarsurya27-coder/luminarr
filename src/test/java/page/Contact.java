package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contact {
    WebDriver driver;

    public Contact(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "name")
    WebElement nameField;

    @FindBy(name = "email")
    WebElement emailField;

    @FindBy(name = "message")
    WebElement messageField;

    @FindBy(xpath = "//button[contains(text(),'Send')]")
    WebElement sendButton;

    public void fillContactForm(String name, String email, String message) {
        nameField.sendKeys(name);
        emailField.sendKeys(email);
        messageField.sendKeys(message);
    }

    public void submitContactForm() {
        sendButton.click();
    }
}
