package part3_4.com.demo.tests.part3.elements;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demo.base.BaseTest;

public class WebTableTest extends BaseTest {

    @Test
    public void testWebTable(){
        var webTablePage = homePage.goToElements().clickWebTables();
        webTablePage.clickEdit("alden@example.com");
        webTablePage.setAge("34");
        webTablePage.clickSubmitButton();
        String actualAge = webTablePage.getTableAge("cierra@example.com");
        String expectedAge = "39";
        Assert.assertEquals(actualAge, expectedAge, "\n Actual And Expected Ages Are Not Match \n");
    }

}
