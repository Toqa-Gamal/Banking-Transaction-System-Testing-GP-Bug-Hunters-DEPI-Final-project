package com.demowebshop.checkout;

import com.demowebshop.common.BaseTest;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;

/** Confirm order step, order completed page and order details page (TC-10-xx). */
public class ConfirmCheckoutTest extends BaseTest {

    private CheckoutPage checkout;
    private ConfirmCheckoutPage confirm;

    @BeforeMethod
    public void initPages() {
        checkout = new CheckoutPage(driver);
        confirm = new ConfirmCheckoutPage(driver);
    }

    // ==================== Helpers ====================

    private void reachConfirmStep() {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.goToConfirmStep();
        Assert.assertTrue(checkout.isConfirmStepOpened(), "Confirm step did not open");
    }

    private void placeOrder() {
        reachConfirmStep();
        checkout.confirmOrder();
        Assert.assertEquals(confirm.getSuccessMessage(),
                "Your order has been successfully processed!");
    }

    // ==================== TC-10-01 ... 02 : order completed page ====================

    @Test(description = "TC-10-01 | verify that the success message is displayed after confirming the order")
    public void TC_10_01_successMessage() {
        placeOrder();

        Assert.assertTrue(confirm.isSuccessMessageDisplayed(), "Success message is not displayed");
    }

    @Test(description = "TC-10-02 | verify that the order number is displayed and the \"Click here for order details\" link is displayed and works")
    public void TC_10_02_orderNumberAndOrderDetailsLink() {
        placeOrder();

        String line = confirm.getOrderNumberLine();
        Assert.assertTrue(line.matches("(?i)order number: \\d+"), "Unexpected order number text: " + line);
        String orderNo = confirm.getOrderNumberValue();

        Assert.assertTrue(confirm.isOrderDetailsLinkDisplayed(), "Order details link is not displayed");
        Assert.assertEquals(confirm.getOrderDetailsLinkText(), "Click here for order details.",
                "Order details link text is wrong");

        confirm.openDetails();

        Assert.assertTrue(driver.getCurrentUrl().contains("/orderdetails/" + orderNo),
                "Order details page did not open for order " + orderNo);
        Assert.assertEquals(confirm.getDetailsOrderNumber().replaceAll("\\D", ""), orderNo,
                "Order details shows a different order number");
    }

    // ==================== TC-10-03 ... 04 : totals ====================

    @Test(description = "TC-10-03 | verify confirmation total equals cart total")
    public void TC_10_03_totalMatchesCart() {
        // Note the cart sub-total before checkout
        checkout.addLaptopToCart();
        checkout.openCartPage();
        double cartSubTotal = confirm.getAmount("Sub-Total");

        checkout.startCheckoutAsGuest();
        checkout.goToConfirmStep();
        Assert.assertTrue(checkout.isConfirmStepOpened(), "Confirm step did not open");

        double expected = cartSubTotal + confirm.getAmount("Shipping")
                + confirm.getAmount("Payment method additional fee") + confirm.getAmount("Tax");
        double confirmTotal = confirm.getTotal();
        Assert.assertEquals(confirmTotal, expected, 0.01, "Wrong total in Confirm Order");

        checkout.confirmOrder();
        confirm.openDetails();
        Assert.assertEquals(confirm.getDetailsTotal(), confirmTotal, 0.01, "Wrong total in order details");
    }

    @Test(description = "TC-10-04 | verify total includes shipping and payment fee")
    public void TC_10_04_totalIncludesFees() {
        reachConfirmStep();

        double fee = confirm.getAmount("Payment method additional fee");
        Assert.assertEquals(fee, 7.00, 0.01, "COD fee is wrong");
        double expected = confirm.getAmount("Sub-Total") + confirm.getAmount("Shipping")
                + confirm.getAmount("Tax") + fee;
        Assert.assertEquals(confirm.getTotal(), expected, 0.01, "Total is wrong");
    }

    // ==================== TC-10-05 ... 08 : after the order ====================

    @Test(description = "TC-10-05 | verify the cart is emptied after a successful order")
    public void TC_10_05_cartIsEmptied() {
        placeOrder();

        checkout.openCartPage();
        Assert.assertTrue(checkout.getEmptyCartMessage().contains("Your Shopping Cart is empty!"),
                "Cart is not empty");
        Assert.assertEquals(confirm.getCartCounter(), "(0)");
    }

    @Test(description = "TC-10-06 | verify PDF Invoice button is active")
    public void TC_10_06_pdfInvoice() {
        placeOrder();
        confirm.openDetails();

        File downloads = new File(System.getProperty("user.home"), "Downloads");
        long start = System.currentTimeMillis() - 1000;
        confirm.clickPdfInvoice();

        new WebDriverWait(driver, Duration.ofSeconds(20))
                .withMessage("No new PDF was downloaded")
                .until(d -> {
                    File[] files = downloads.listFiles(
                            f -> f.getName().endsWith(".pdf") && f.lastModified() >= start);
                    return files != null && files.length > 0;
                });
    }

    @Test(description = "TC-10-07 | verify Print button is active")
    public void TC_10_07_print() {
        placeOrder();
        confirm.openDetails();
        confirm.clickPrint();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .withMessage("Print did not open a new tab")
                .until(d -> d.getWindowHandles().size() == 2);
        driver.switchTo().window(new ArrayList<>(driver.getWindowHandles()).get(1));
        Assert.assertTrue(driver.getCurrentUrl().contains("print"), "Print page did not open");
    }

    @Test(description = "TC-10-08 | verify Re-Order button is active")
    public void TC_10_08_reOrder() {
        placeOrder();
        confirm.openDetails();
        confirm.clickReOrder();

        Assert.assertTrue(driver.getCurrentUrl().contains("/cart"), "Did not return to the cart");
        Assert.assertNotEquals(confirm.getCartCounter(), "(0)", "Cart is empty after Re-order");
    }
}
