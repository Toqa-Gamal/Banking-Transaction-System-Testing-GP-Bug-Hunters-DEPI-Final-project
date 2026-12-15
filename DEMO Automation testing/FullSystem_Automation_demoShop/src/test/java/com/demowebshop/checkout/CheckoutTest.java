package com.demowebshop.checkout;

import com.demowebshop.account.RegisterPage;
import com.demowebshop.common.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** Checkout flow tests (TC-09-01 ... TC-09-39). Billing field validation is in BillingTest. */
public class CheckoutTest extends BaseTest {

    private CheckoutPage checkout;
    private ConfirmCheckoutPage confirm;

    @BeforeMethod
    public void initPages() {
        checkout = new CheckoutPage(driver);
        confirm = new ConfirmCheckoutPage(driver);
    }

    // ==================== Helpers ====================

    private void openPaymentInfo(String method) {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.goToPaymentInfoStep(method);
        Assert.assertTrue(checkout.isPaymentInfoStepOpened(), "Payment info step did not open with " + method);
    }

    // ==================== TC-09-01 ... 03 : start checkout ====================

    @Test(description = "TC-09-01 | verify that you can complete checkout as Guest")
    public void TC_09_01_checkoutAsGuest() {
        checkout.addLaptopToCart();
        checkout.openCartPage();
        checkout.startCheckoutAsGuest();

        checkout.fillBillingAddress("Toqa", "Gamal", "tq11@gmail.com",
                "Egypt", "Cairo", "New Cairo", "4723476", "01096735511");
        checkout.continueToConfirmStep();
        checkout.confirmOrder();

        Assert.assertEquals(confirm.getSuccessMessage(),
                "Your order has been successfully processed!");
    }

    @Test(description = "TC-09-02 | verify that you can complete checkout as Registered user")
    public void TC_09_02_checkoutAsRegisteredUser() {
        RegisterPage register = new RegisterPage(driver);
        String uniqueEmail = "toqa" + System.currentTimeMillis() + "@example.com";

        register.open();
        register.register("Toqa", "Gamal", uniqueEmail, "#xSbyHvez7mFSL");
        Assert.assertEquals(register.getResultMessage(), "Your registration completed");

        checkout.addLaptopToCart();
        checkout.openCartPage();
        checkout.startCheckoutAsRegistered();

        checkout.fillBillingAddress("Toqa", "Gamal", uniqueEmail,
                "Egypt", "Cairo", "New Cairo", "4723476", "01096735511");
        checkout.continueToConfirmStep();
        checkout.confirmOrder();

        Assert.assertEquals(confirm.getSuccessMessage(),
                "Your order has been successfully processed!");
    }

    @Test(description = "TC-09-03 | verify that you can't continue Checkout with Empty cart")
    public void TC_09_03_cannotCheckoutWithEmptyCart() {
        checkout.openCartPage();

        Assert.assertTrue(checkout.getEmptyCartMessage().contains("Your Shopping Cart is empty!"),
                "Empty cart message is not displayed");
        Assert.assertFalse(checkout.isCheckoutButtonDisplayed(),
                "Checkout button should not be displayed with an empty cart");

        checkout.openCheckoutPageDirectly();

        Assert.assertFalse(driver.getCurrentUrl().contains("/onepagecheckout"),
                "User was able to open the checkout page with an empty cart");
    }

    // ==================== TC-09-17 : Back navigation ====================

    @Test(description = "TC-09-17 | verify that Back/Continue navigation keeps entered data.")
    public void TC_09_17_backNavigationKeepsDataInAllSteps() {
        // Step 1: Billing -> Shipping -> Back
        checkout.startGuestCheckoutAndReachBilling();
        checkout.goToShippingStep();
        Assert.assertTrue(checkout.isShippingStepOpened(), "Shipping step did not open");

        checkout.clickBackFromShipping();
        Assert.assertTrue(checkout.isBillingStepOpened(), "Back from Shipping did not return to Billing");
        Assert.assertEquals(checkout.getBillingValues(), CheckoutPage.DEFAULT_BILLING,
                "Billing data was not kept after Back");
        checkout.continueBilling();

        // Step 2: Shipping -> Shipping method -> Back
        Assert.assertTrue(checkout.isShippingStepOpened(), "Shipping step did not reopen");
        checkout.continueShipping();
        Assert.assertTrue(checkout.isShippingMethodStepOpened(), "Shipping method step did not open");

        checkout.clickBackFromShippingMethod();
        Assert.assertTrue(checkout.isShippingStepOpened(), "Back from Shipping method did not return to Shipping");
        checkout.continueShipping();

        // Step 3: choose Next Day Air -> Payment method -> Back
        Assert.assertTrue(checkout.isShippingMethodStepOpened(), "Shipping method step did not reopen");
        checkout.chooseNextDayAir();
        checkout.continueShippingMethod();
        Assert.assertTrue(checkout.isPaymentMethodStepOpened(), "Payment method step did not open");

        checkout.clickBackFromPaymentMethod();
        Assert.assertTrue(checkout.isShippingMethodStepOpened(), "Back from Payment method did not return to Shipping method");
        Assert.assertTrue(checkout.isNextDayAirSelected(), "Selected shipping method was not kept after Back");
        checkout.continueShippingMethod();

        // Step 4: choose Check / Money Order -> Payment info -> Back
        Assert.assertTrue(checkout.isPaymentMethodStepOpened(), "Payment method step did not reopen");
        checkout.chooseCheckMoneyOrder();
        checkout.continuePaymentMethod();
        Assert.assertTrue(checkout.isPaymentInfoStepOpened(), "Payment info step did not open");

        checkout.clickBackFromPaymentInfo();
        Assert.assertTrue(checkout.isPaymentMethodStepOpened(), "Back from Payment info did not return to Payment method");
        Assert.assertTrue(checkout.isCheckMoneyOrderSelected(), "Selected payment method was not kept after Back");
        checkout.continuePaymentMethod();

        // Step 5: Payment info -> Confirm -> Back
        Assert.assertTrue(checkout.isPaymentInfoStepOpened(), "Payment info step did not reopen");
        checkout.continuePaymentInfo();
        Assert.assertTrue(checkout.isConfirmStepOpened(), "Confirm step did not open");

        checkout.clickBackFromConfirm();
        Assert.assertTrue(checkout.isPaymentInfoStepOpened(), "Back from Confirm did not return to Payment info");
        checkout.continuePaymentInfo();
        Assert.assertTrue(checkout.isConfirmStepOpened(), "Could not continue to Confirm again after Back");
    }

    // ==================== In-Store Pickup / steps order ====================

    @Test(description = "In-Store Pickup | verify that when you click on (In-Store Pickup) option")
    public void inStorePickupOption() {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.goToShippingStep();
        Assert.assertTrue(checkout.isShippingStepOpened(), "Shipping step did not open");

        // The address selection field must disappear
        checkout.selectInStorePickup();
        Assert.assertTrue(checkout.isShippingAddressSelectHidden(),
                "Address selection field is still displayed after selecting In-Store Pickup");

        // The next step must be blocked based on this choice
        checkout.continueShipping();
        Assert.assertFalse(checkout.isShippingMethodStepOpened(),
                "Shipping method step opened although In-Store Pickup was selected");
    }

    @Test(description = "TC-09-30 | verify that you continue from one method to another without skip to any method")
    public void TC_09_30_stepsOpenInOrderWithoutSkipping() {
        checkout.startGuestCheckoutAndReachBilling();
        Assert.assertTrue(checkout.isBillingStepOpened(), "Billing step is not opened");

        // Try to skip ahead before completing billing, later steps must stay closed
        checkout.clickPaymentMethodTitle();
        Assert.assertFalse(checkout.isPaymentMethodStepOpened(),
                "Payment method step opened before completing the previous steps");
        checkout.clickConfirmOrderTitle();
        Assert.assertFalse(checkout.isConfirmStepOpened(),
                "Confirm order step opened before completing the previous steps");
        Assert.assertTrue(checkout.isBillingStepOpened(), "Billing step should still be the active step");

        // Continue step by step, each step must open in order
        checkout.fillDefaultBillingAddress();
        checkout.continueBilling();
        Assert.assertTrue(checkout.isShippingStepOpened(), "Shipping step did not open after Billing");

        checkout.continueShipping();
        Assert.assertTrue(checkout.isShippingMethodStepOpened(), "Shipping method step did not open after Shipping");

        checkout.continueShippingMethod();
        Assert.assertTrue(checkout.isPaymentMethodStepOpened(), "Payment method step did not open after Shipping method");

        checkout.continuePaymentMethod();
        Assert.assertTrue(checkout.isPaymentInfoStepOpened(), "Payment info step did not open after Payment method");

        checkout.continuePaymentInfo();
        Assert.assertTrue(checkout.isConfirmStepOpened(), "Confirm step did not open after Payment info");
    }

    // ==================== TC-09-31 : shipping method ====================

    @Test(description = "TC-09-31 | verify that you can choose any one of the shipping method")
    public void TC_09_31_chooseAnyShippingMethod() {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.goToShippingMethodStep();
        Assert.assertTrue(checkout.isShippingMethodStepOpened(), "Shipping method step did not open");

        // Each option can be chosen without blocking the others
        checkout.chooseGround();
        Assert.assertTrue(checkout.isGroundSelected(), "Ground is not selected");
        checkout.chooseNextDayAir();
        Assert.assertTrue(checkout.isNextDayAirSelected(), "Next Day Air is not selected");
        checkout.choose2ndDayAir();
        Assert.assertTrue(checkout.is2ndDayAirSelected(), "2nd Day Air is not selected");

        checkout.continueShippingMethod();
        Assert.assertTrue(checkout.isPaymentMethodStepOpened(), "Could not continue to Payment method");
    }

    // ==================== TC-09-32 : payment method ====================

    @DataProvider(name = "paymentChoiceData")
    public Object[][] paymentChoiceData() {
        return new Object[][]{
                // payment method,     text expected in Payment info
                {"Cash On Delivery",    "COD"},
                {"Check / Money Order", "money order"},
                {"Credit Card",         "Cardholder name"},
                {"Purchase Order",      "PO Number"}
        };
    }

    @Test(dataProvider = "paymentChoiceData",
            description = "TC-09-32 | verify that you can choose any one of the payment method")
    public void TC_09_32_paymentInfoChangesWithChoice(String method, String expectedText) {
        openPaymentInfo(method);

        String info = checkout.getPaymentInfoText();
        Assert.assertTrue(info.toLowerCase().contains(expectedText.toLowerCase()),
                method + " | unexpected payment information: " + info);
    }

    // ==================== TC-09-33 ... 39 : payment information ====================

    @DataProvider(name = "invalidCardData")
    public Object[][] invalidCardData() {
        return new Object[][]{
                // TC id, card type, holder, number, month, year, code, expected errors
                {"TC-09-33", "Visa", "", "", "08", "2030", "",
                        new String[]{"Enter cardholder name", "Wrong card number", "Wrong card code"}},
                {"TC-09-34", "Master card", "Toqa Gamal", "4111111111111111", "08", "2026", "123",
                        new String[]{"Card is expired"}},
                {"TC-09-35", "Discover", "Toqa Gamal", "411eeeeeeeeeeee11", "12", "2030", "1wr",
                        new String[]{"Wrong card number", "Wrong card code"}},
                {"TC-09-36", "Amex", "Toqa Gamal", "4111111111111111", "12", "2030", "12",
                        new String[]{"Wrong card code"}},    // less than 3 digits
                {"TC-09-36", "Amex", "Toqa Gamal", "4111111111111111", "12", "2030", "1234",
                        new String[]{"Wrong card code"}}     // more than 3 digits
        };
    }

    @Test(dataProvider = "invalidCardData")
    public void TC_09_33_to_36_invalidCreditCard(String tcId, String type, String holder, String number,
                                                 String month, String year, String code,
                                                 String[] expectedErrors) {
        openPaymentInfo("Credit Card");

        checkout.chooseCardType(type);
        checkout.fillCreditCard(holder, number, month, year, code);
        checkout.continuePaymentInfo();

        String errors = checkout.getPaymentErrors();
        for (String expected : expectedErrors) {
            Assert.assertTrue(errors.contains(expected),
                    tcId + " | missing error: " + expected + " | actual: " + errors);
        }
        Assert.assertTrue(checkout.isPaymentInfoStepOpened(), tcId + " | user left Payment info");
    }

    @Test(description = "TC-09-37 | verify you can continue with a valid PO Number")
    public void TC_09_37_validPoNumber() {
        openPaymentInfo("Purchase Order");

        checkout.fillPurchaseOrder("PO12345");
        checkout.continuePaymentInfo();
        Assert.assertTrue(checkout.isConfirmStepOpened(), "Confirm step did not open with a valid PO");
    }

    @Test(description = "TC-09-38 | verify you cannot continue with an empty PO Number")
    public void TC_09_38_emptyPoNumber() {
        openPaymentInfo("Purchase Order");

        checkout.fillPurchaseOrder("");
        checkout.continuePaymentInfo();
        Assert.assertFalse(checkout.isConfirmStepOpened(), "Confirm step opened with an empty PO");
        Assert.assertFalse(checkout.getPaymentErrors().isEmpty(), "No error message for empty PO");
    }

    @Test(description = "TC-09-39 | verify that you can continue with all valid credit card fields")
    public void TC_09_39_validCreditCard() {
        openPaymentInfo("Credit Card");

        checkout.chooseCardType("Visa");
        checkout.fillCreditCard("Toqa Gamal", "4111111111111111", "12", "2030", "123");
        checkout.continuePaymentInfo();
        Assert.assertTrue(checkout.isConfirmStepOpened(), "Confirm step did not open with a valid card");
    }
}
