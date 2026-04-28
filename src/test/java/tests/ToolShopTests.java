package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

import java.time.Duration;

public class ToolShopTests {
    WebDriver driver;
    HomePage homePage;
    ProductPage productPage;
    CartPage cartPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();

        homePage = new HomePage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
    }

    @Test
    public void testAddProduct() {
        // deschide aplicatia
        homePage.open();
        // selecteaza un produs
        homePage.clickOnProduct("Pliers");
        // Salvează numele produsului într-o variabilă
        String productName = productPage.getProductName();
        // Adaugă produsul în coș
        productPage.addToCart();
        // Accesează pagina de cart
        productPage.goToCart();
        // Verifică faptul că produsul apare în coș
        Assert.assertTrue(cartPage.isProductInCart(productName));

    }

    @Test
    public void checkProductDetails() {
        homePage.open();
        homePage.clickOnProduct("Hammer");
        String name = productPage.getProductName();
        String price = productPage.getProductPrice();

        Assert.assertFalse(name.isEmpty(), "Numele produsului lipsește din pagină");
        Assert.assertTrue(Double.parseDouble(price) > 0, "Prețul afișat este incorect (0 sau negativ)");
    }


}

