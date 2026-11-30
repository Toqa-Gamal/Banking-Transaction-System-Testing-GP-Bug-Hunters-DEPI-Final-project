package org.example.demowebshop;

import org.testng.annotations.Test;

public class CheckoutTEST extends BaseTEST {

    @Test(description = "TC-09-01 | verify that you can complete checkout as Guest")
    public void TC_09_01_checkoutAsGuest() {
        CheckoutPage checkout = new CheckoutPage(driver);

        checkout.addLaptopToCart();
        checkout.openCartPage();
        checkout.startCheckoutAsGuest();

        checkout.fillBillingAddress("Toqa", "Gamal", "tq11@gmail.com",
                "Egypt", "Cairo", "New Cairo", "4723476", "01096735511");
        checkout.continueBilling();
        checkout.continueShipping();
        checkout.continueShippingMethod();
        checkout.continuePaymentMethod();
        checkout.continuePaymentInfo();
        checkout.confirmOrder();

        soft.assertEquals(checkout.getSuccessMessage(),
                "Your order has been successfully processed!");
    }


}
