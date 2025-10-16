package page;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DanceCostumePage {
    WebDriver driver;

    public DanceCostumePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//a[contains(@class,'product')])[1]")
    WebElement firstCostume;

    @FindBy(xpath = "//button[contains(text(),'Add to Cart')]")
    WebElement addToCartButton;

    public void selectCostume() {
        firstCostume.click();
    }

    public void addToCart() {
        addToCartButton.click();
    }
}
