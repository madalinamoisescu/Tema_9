package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

// locator
By productItem = By.xpath("(//a[@class='card'])[1]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://practicesoftwaretesting.com/");
    }

    public void selectFirstProduct() {
        click(productItem);
    }

    public void clickOnProduct(String productName) {
        By productLocator = By.xpath("//h5[normalize-space()='" + productName + "']");
        click(productLocator);
    }
}
