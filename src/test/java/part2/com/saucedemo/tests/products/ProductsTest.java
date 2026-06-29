package part2.com.saucedemo.tests.products;

import com.saucedemo.pages.ProductsPage;
import static org.testng.Assert.*;
import org.testng.annotations.Test;
import part2.com.saucedemo.base.BaseTest;

public class ProductsTest extends BaseTest {


    @Test
    public void testProductsHeaderIsDisplayed(){
        ProductsPage productsPage = loginPage.
        logIntoApplication("visual_user", "secret_sauce");
         assertTrue(productsPage.isProductHeaderDisplayed(),
                 "\n Products Header Is Not Displayed \n");
    }
}
