package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.ProductPage;
import utils.ScreenshotUtil;

public class EcommerceTest extends BaseTest {

    @Test
    public void completePurchaseFlow() throws Exception {

        test = extent.createTest("E-Commerce Complete Flow Test");

        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");
        test.pass("Login successful");

        ProductPage product = new ProductPage(driver);
        product.addProductToCart();
        test.pass("Product added to cart");

        product.openCart();
        test.pass("Cart opened");

        String screenshotPath = ScreenshotUtil.captureScreenshot(driver, "FinalTest");
        test.addScreenCaptureFromPath(screenshotPath);
    }
}