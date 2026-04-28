package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    // locatori
    By productName = By.xpath("//h1[@data-test='product-name']");
    By productPrice = By.xpath("//span[@data-test='unit-price']");
    By addToCartButton = By.xpath("//button[@id='btn-add-to-cart']");
    By goToCart = By.xpath("//a[@data-test='nav-cart']");

    //constructor
    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        String priceText = getText(productPrice);
        return priceText;
    }

    public void addToCart() {
        click(addToCartButton);
    }

    public void goToCart() {
        click(goToCart);
    }


}



