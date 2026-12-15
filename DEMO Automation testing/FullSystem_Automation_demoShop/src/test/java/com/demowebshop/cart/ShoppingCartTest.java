package com.demowebshop.cart;

import com.demowebshop.common.BaseTest;

import org.testng.SkipException;
import org.testng.annotations.Test;

import java.util.List;

public class ShoppingCartTest extends BaseTest {

    // Placeholder constants — DemoWebShop has no public active coupon/gift card codes
    private static final String VALID_COUPON_CODE = "";
    private static final String VALID_GIFT_CARD_CODE = "";

    @Test(description = "SCRUM-88 | User opens shopping cart when cart is empty")
    public void SCRUM_88_openEmptyShoppingCart() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        soft.assertEquals(cart.getHeaderCartQty(), "(0)");
        cart.openShoppingCartFromHeader();
        soft.assertEquals(cart.getEmptyCartMessage(), "Your Shopping Cart is empty!");
        soft.assertAll();
    }

    @Test(description = "SCRUM-89 | User adds a product to cart from product list")
    public void SCRUM_89_addProductFromList() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");

        soft.assertEquals(cart.getNotificationMessage(), "The product has been added to your shopping cart");
        soft.assertEquals(cart.getHeaderCartQty(), "(1)");
        soft.assertAll();
    }

    @Test(description = "SCRUM-90 | User adds a product to cart from product details page with quantity greater than 1")
    public void SCRUM_90_addProductFromDetailsWithQty() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromDetails("Fiction", "2");

        soft.assertEquals(cart.getNotificationMessage(), "The product has been added to your shopping cart");
        soft.assertEquals(cart.getHeaderCartQty(), "(2)");

        cart.openShoppingCartFromHeader();
        soft.assertTrue(cart.isProductInCart("Fiction"));
        soft.assertEquals(cart.getProductQuantity("Fiction"), "2");
        soft.assertEquals(cart.getProductSubtotal("Fiction"), "48.00");
        soft.assertEquals(cart.getSubTotal(), "48.00");
        // Fiction requires shipping calculation at checkout, so Total shows "Calculated during checkout"
        soft.assertEquals(cart.getOrderTotal(), "Calculated during checkout");
        soft.assertAll();
    }

    @Test(description = "SCRUM-91 | User adds multiple products and checks cart persistence during session")
    public void SCRUM_91_addMultipleProductsAndCheckSessionPersistence() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.addProductFromList("Fiction");
        cart.openHomePage();
        cart.openShoppingCartFromHeader();

        soft.assertEquals(cart.getCartItemsCount(), 2);
        soft.assertTrue(cart.isProductInCart("Computing and Internet"));
        soft.assertTrue(cart.isProductInCart("Fiction"));
        soft.assertEquals(cart.getSubTotal(), "34.00");
        soft.assertEquals(cart.getTax(), "0.00");
        // Fiction is in the cart, so Shipping & Total show "Calculated during checkout" before checkout
        soft.assertEquals(cart.getShippingCost(), "Calculated during checkout");
        soft.assertEquals(cart.getOrderTotal(), "Calculated during checkout");
        soft.assertAll();
    }

    @Test(description = "SCRUM-92 | User updates item quantity to a valid positive number")
    public void SCRUM_92_updateQuantityToPositiveNumber() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.updateProductQuantity("Computing and Internet", "3");

        soft.assertEquals(cart.getProductQuantity("Computing and Internet"), "3");
        soft.assertEquals(cart.getProductSubtotal("Computing and Internet"), "30.00");
        soft.assertEquals(cart.getSubTotal(), "30.00");
        soft.assertEquals(cart.getOrderTotal(), "30.00");
        soft.assertEquals(cart.getHeaderCartQty(), "(3)");
        soft.assertAll();
    }

    @Test(description = "SCRUM-93 | User updates item quantity to minimum valid boundary (1)")
    public void SCRUM_93_updateQuantityToMinimumBoundaryOne() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromDetails("Computing and Internet", "2");
        cart.openShoppingCartFromHeader();

        cart.updateProductQuantity("Computing and Internet", "1");

        soft.assertEquals(cart.getProductQuantity("Computing and Internet"), "1");
        soft.assertEquals(cart.getProductSubtotal("Computing and Internet"), "10.00");
        soft.assertEquals(cart.getSubTotal(), "10.00");
        soft.assertEquals(cart.getOrderTotal(), "10.00");
        soft.assertEquals(cart.getHeaderCartQty(), "(1)");
        soft.assertAll();
    }

    @Test(description = "SCRUM-94 | User updates item quantity to 0 (boundary)")
    public void SCRUM_94_updateQuantityToZeroRemovesItem() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.addProductFromList("Fiction");
        cart.openShoppingCartFromHeader();

        cart.updateProductQuantity("Computing and Internet", "0");

        soft.assertFalse(cart.isProductInCart("Computing and Internet"));
        soft.assertTrue(cart.isProductInCart("Fiction"));
        soft.assertEquals(cart.getSubTotal(), "24.00");
        soft.assertEquals(cart.getOrderTotal(), "Calculated during checkout");
        soft.assertEquals(cart.getHeaderCartQty(), "(1)");
        soft.assertAll();
    }

    @Test(description = "SCRUM-95 | User enters invalid item quantity (negative number)")
    public void SCRUM_95_updateQuantityNegativeNumber() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.updateProductQuantity("Computing and Internet", "-1");

        // Expected per Jira SCRUM-95 (currently fails on DemoWebShop because -1 deletes the item with no error)
        soft.assertTrue(cart.isProductInCart("Computing and Internet"),
                "Item should stay in cart when negative quantity is entered");
        soft.assertTrue(cart.isCartValidationErrorDisplayed(),
                "Validation error should state quantity must be a positive number");
        soft.assertEquals(cart.getHeaderCartQty(), "(1)");
        soft.assertAll();
    }

    @Test(description = "SCRUM-96 | User enters invalid item quantity (alphabetic characters)")
    public void SCRUM_96_updateQuantityAlphabeticCharacters() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.updateProductQuantity("Computing and Internet", "abc");

        // Expected per Jira SCRUM-96 (currently fails on DemoWebShop because letters are accepted and the qty silently reverts to 1 with no error)
        soft.assertTrue(cart.isCartValidationErrorDisplayed(),
                "Validation error should state quantity must be a number");
        soft.assertEquals(cart.getProductQuantity("Computing and Internet"), "1");
        soft.assertEquals(cart.getSubTotal(), "10.00");
        soft.assertEquals(cart.getOrderTotal(), "10.00");
        soft.assertEquals(cart.getHeaderCartQty(), "(1)");
        soft.assertAll();
    }
    @Test(description = "SCRUM-97 | User removes one item using Remove checkbox while keeping another")
    public void SCRUM_97_removeOneItemKeepAnother() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.addProductFromList("Fiction");
        cart.openShoppingCartFromHeader();

        cart.removeProduct("Computing and Internet");

        soft.assertFalse(cart.isProductInCart("Computing and Internet"));
        soft.assertTrue(cart.isProductInCart("Fiction"));
        soft.assertEquals(cart.getSubTotal(), "24.00");
        soft.assertEquals(cart.getOrderTotal(), "Calculated during checkout");
        soft.assertEquals(cart.getHeaderCartQty(), "(1)");
        soft.assertAll();
    }

    @Test(description = "SCRUM-98 | User removes all items using Remove checkbox")
    public void SCRUM_98_removeAllItems() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.removeProduct("Computing and Internet");

        soft.assertEquals(cart.getEmptyCartMessage(), "Your Shopping Cart is empty!");
        soft.assertEquals(cart.getHeaderCartQty(), "(0)");
        soft.assertAll();
    }

    @Test(description = "SCRUM-99 | User changes quantity and checks Remove checkbox for the same item")
    public void SCRUM_99_changeQuantityAndRemoveSameItem() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.addProductFromList("Fiction");
        cart.openShoppingCartFromHeader();

        cart.setProductQuantity("Computing and Internet", "5");
        cart.checkRemoveCheckbox("Computing and Internet");
        cart.clickUpdateShoppingCart();

        soft.assertFalse(cart.isProductInCart("Computing and Internet"));
        soft.assertTrue(cart.isProductInCart("Fiction"));
        soft.assertEquals(cart.getSubTotal(), "24.00");
        soft.assertEquals(cart.getOrderTotal(), "Calculated during checkout");
        soft.assertEquals(cart.getHeaderCartQty(), "(1)");
        soft.assertAll();
    }

    @Test(description = "SCRUM-100 | User applies a valid discount coupon code")
    public void SCRUM_100_applyValidCoupon() {
        if (VALID_COUPON_CODE.isEmpty()) {
            throw new SkipException("No valid coupon code available on DemoWebShop");
        }
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        String totalBefore = cart.getOrderTotal();
        cart.applyCoupon(VALID_COUPON_CODE);

        soft.assertNotEquals(cart.getOrderTotal(), totalBefore);
        soft.assertAll();
    }

    @Test(description = "SCRUM-101 | User enters an invalid discount coupon code")
    public void SCRUM_101_applyInvalidCoupon() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.applyCoupon("INVALID123");

        soft.assertEquals(cart.getCouponMessage(), "The coupon code you entered couldn't be applied to your order");
        soft.assertEquals(cart.getSubTotal(), "10.00");
        soft.assertEquals(cart.getOrderTotal(), "10.00");
        soft.assertAll();
    }

    @Test(description = "SCRUM-102 | User submits empty discount coupon field")
    public void SCRUM_102_submitEmptyCoupon() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.submitEmptyCoupon();

        soft.assertEquals(cart.getCouponMessage(), "The coupon code you entered couldn't be applied to your order");
        soft.assertEquals(cart.getSubTotal(), "10.00");
        soft.assertEquals(cart.getOrderTotal(), "10.00");
        soft.assertAll();
    }

    @Test(description = "SCRUM-103 | User applies a valid gift card code")
    public void SCRUM_103_applyValidGiftCard() {
        if (VALID_GIFT_CARD_CODE.isEmpty()) {
            throw new SkipException("No valid gift card code available on DemoWebShop");
        }
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        String totalBefore = cart.getOrderTotal();
        cart.applyGiftCard(VALID_GIFT_CARD_CODE);

        soft.assertNotEquals(cart.getOrderTotal(), totalBefore);
        soft.assertAll();
    }

    @Test(description = "SCRUM-104 | User enters an invalid gift card code")
    public void SCRUM_104_applyInvalidGiftCard() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.applyGiftCard("BADGIFT999");

        soft.assertEquals(cart.getGiftCardMessage(), "The coupon code you entered couldn't be applied to your order");
        soft.assertEquals(cart.getOrderTotal(), "10.00");
        soft.assertAll();
    }

    @Test(description = "SCRUM-105 | User estimates shipping with valid Country, State, and ZIP code")
    public void SCRUM_105_estimateShippingValid() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.estimateShipping("United States", "California", "90210");

        List<String> options = cart.getShippingOptionNames();
        soft.assertEquals(cart.getShippingOptionsCount(), 4);
        soft.assertTrue(options.stream().anyMatch(o -> o.contains("Ground")));
        soft.assertTrue(options.stream().anyMatch(o -> o.contains("Next Day Air")));
        soft.assertTrue(options.stream().anyMatch(o -> o.contains("2nd Day Air")));
        soft.assertTrue(options.stream().anyMatch(o -> o.contains("In-Store Pickup")));
        soft.assertEquals(cart.getSubTotal(), "10.00");
        soft.assertEquals(cart.getOrderTotal(), "10.00");
        soft.assertAll();
    }

    @Test(description = "SCRUM-106 | User estimates shipping without selecting a Country")
    public void SCRUM_106_estimateShippingWithoutCountry() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.estimateShipping("Select country", "Other (Non US)", "90210");

        // Expected per Jira SCRUM-106 (currently fails on DemoWebShop because no validation error appears and 4 options are shown)
        soft.assertTrue(cart.isShippingValidationErrorDisplayed(),
                "Validation error should ask to select a country");
        soft.assertEquals(cart.getShippingOptionsCount(), 0);
        soft.assertAll();
    }
    @Test(description = "SCRUM-107 | User clicks Checkout without accepting Terms of service")
    public void SCRUM_107_checkoutWithoutAcceptingTerms() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.clickCheckout();

        soft.assertEquals(cart.getTermsDialogTitle(), "Terms of service");
        soft.assertEquals(cart.getTermsDialogText(), "Please accept the terms of service before the next step.");
        soft.assertTrue(driver.getCurrentUrl().contains("/cart"));
        soft.assertAll();
    }

    @Test(description = "SCRUM-108 | User clicks Checkout after accepting Terms of service as a logged-in user")
    public void SCRUM_108_checkoutAcceptedTermsLoggedIn() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.registerAndLogin("Toqa", "Gamal", "toqa" + System.currentTimeMillis() + "@test.com", "Test@12345");
        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.acceptTermsAndClickCheckout();

        soft.assertTrue(cart.isBillingStepActive());
        soft.assertAll();
    }

    @Test(description = "SCRUM-109 | User clicks Checkout after accepting Terms of service as a guest user")
    public void SCRUM_109_checkoutAcceptedTermsAsGuest() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.acceptTermsAndClickCheckout();

        soft.assertTrue(driver.getCurrentUrl().contains("/login/checkoutasguest"));
        soft.assertEquals(cart.getPageHeading(), "Welcome, Please Sign In!");
        soft.assertTrue(cart.isCheckoutAsGuestDisplayed());
        soft.assertTrue(cart.isGuestRegisterDisplayed());
        soft.assertTrue(cart.isGuestLoginDisplayed());
        soft.assertAll();
    }

    @Test(description = "SCRUM-110 | User adds the same product to cart again")
    public void SCRUM_110_addSameProductAgain() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.addProductFromList("Computing and Internet");

        soft.assertEquals(cart.getNotificationMessage(), "The product has been added to your shopping cart");
        soft.assertEquals(cart.getHeaderCartQty(), "(2)");

        cart.openShoppingCartFromHeader();
        soft.assertEquals(cart.getProductQuantity("Computing and Internet"), "2");
        soft.assertEquals(cart.getSubTotal(), "20.00");
        soft.assertAll();
    }

    @Test(description = "SCRUM-111 | User submits empty Gift Cards field")
    public void SCRUM_111_submitEmptyGiftCard() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.submitEmptyGiftCard();

        soft.assertEquals(cart.getGiftCardMessage(), "The coupon code you entered couldn't be applied to your order");
        soft.assertEquals(cart.getOrderTotal(), "10.00");
        soft.assertAll();
    }

    @Test(description = "SCRUM-112 | User estimates shipping with Country selected and empty ZIP code")
    public void SCRUM_112_estimateShippingEmptyZip() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.estimateShipping("United States", "California", "");

        // Expected per Jira SCRUM-112 (currently fails on DemoWebShop because no validation error appears and 4 options are shown)
        soft.assertTrue(cart.isShippingValidationErrorDisplayed(),
                "Validation error should ask to enter a ZIP / postal code");
        soft.assertEquals(cart.getShippingOptionsCount(), 0);
        soft.assertAll();
    }

    @Test(description = "SCRUM-113 | User checks Remove checkbox without clicking Update shopping cart")
    public void SCRUM_113_removeCheckboxWithoutUpdate() {
        ShoppingCartPage cart = new ShoppingCartPage(driver);

        cart.openBooksCategory();
        cart.addProductFromList("Computing and Internet");
        cart.openShoppingCartFromHeader();

        cart.checkRemoveCheckbox("Computing and Internet");
        cart.openBooksCategory();
        cart.openShoppingCartFromHeader();

        soft.assertTrue(cart.isProductInCart("Computing and Internet"));
        soft.assertEquals(cart.getHeaderCartQty(), "(1)");
        soft.assertAll();
    }
}