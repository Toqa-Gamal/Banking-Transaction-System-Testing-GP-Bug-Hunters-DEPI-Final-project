package com.demowebshop.checkout;

import com.demowebshop.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.demowebshop.checkout.CheckoutLocators.*;

/** Actions of the one-page checkout (cart -> billing -> ... -> confirm). Locators live in CheckoutLocators. */
public class CheckoutPage extends BasePage {

    private static final String BASE_URL = "https://demowebshop.tricentis.com/";
    private static final Duration STEP_TIMEOUT = Duration.ofSeconds(5);

    /** Billing data used by every test that does not care about the address itself. */
    public static final String[] DEFAULT_BILLING = {
            "Toqa", "Gamal", "toqa.test@example.com", "Egypt", "Cairo", "12 Test Street", "11511", "01012345678"
    };

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ==================== Product & Cart ====================

    public void addLaptopToCart() {
        driver.get(BASE_URL + "141-inch-laptop");
        myClick(ADD_TO_CART_BTN);
        isDisplayed(NOTIFICATION_BAR);
    }

    public void openCartPage() {
        driver.get(BASE_URL + "cart");
    }

    public void openCheckoutPageDirectly() {
        driver.get(BASE_URL + "onepagecheckout");
    }

    public String getEmptyCartMessage() {
        return getText(EMPTY_CART_MESSAGE);
    }

    public boolean isCheckoutButtonDisplayed() {
        return !driver.findElements(CHECKOUT_BTN).isEmpty();
    }

    public void startCheckoutAsGuest() {
        selectCheckBox(TERMS_CHECKBOX);
        myClick(CHECKOUT_BTN);
        myClick(CHECKOUT_AS_GUEST_BTN);
    }

    public void startCheckoutAsRegistered() {
        selectCheckBox(TERMS_CHECKBOX);
        myClick(CHECKOUT_BTN);
    }

    /** Laptop in cart -> guest checkout -> Billing step is open. */
    public void startGuestCheckoutAndReachBilling() {
        addLaptopToCart();
        openCartPage();
        startCheckoutAsGuest();
        isDisplayed(BILLING_FIRST_NAME);
    }

    // ==================== Step 1: Billing ====================

    public void fillBillingAddress(String fName, String lName, String mail, String countryName,
                                   String cityName, String address, String zipCode, String phoneNo) {
        type(BILLING_FIRST_NAME, fName);
        type(BILLING_LAST_NAME, lName);
        type(BILLING_EMAIL, mail);
        selectByText(BILLING_COUNTRY, countryName);
        type(BILLING_CITY, cityName);
        type(BILLING_ADDRESS1, address);
        type(BILLING_ZIP, zipCode);
        type(BILLING_PHONE, phoneNo);
    }

    public void fillDefaultBillingAddress() {
        String[] b = DEFAULT_BILLING;
        fillBillingAddress(b[0], b[1], b[2], b[3], b[4], b[5], b[6], b[7]);
    }

    public String[] getBillingValues() {
        return new String[]{
                getValue(BILLING_FIRST_NAME),
                getValue(BILLING_LAST_NAME),
                getValue(BILLING_EMAIL),
                getSelectedText(BILLING_COUNTRY),
                getValue(BILLING_CITY),
                getValue(BILLING_ADDRESS1),
                getValue(BILLING_ZIP),
                getValue(BILLING_PHONE)
        };
    }

    public int getValidationErrorsCount() {
        try {
            wait.until(d -> d.findElements(BILLING_VALIDATION_ERRORS).size() >= 8);
        } catch (TimeoutException ignored) {
            // fall through: return whatever number of errors is displayed
        }
        return driver.findElements(BILLING_VALIDATION_ERRORS).size();
    }

    public String getFirstNameError() {
        return getText(BILLING_FIRST_NAME_ERROR);
    }

    public String getEmailError() {
        return getText(BILLING_EMAIL_ERROR);
    }

    // ==================== Step 2: Shipping address ====================

    public void chooseNewShippingAddress() {
        selectByText(SHIPPING_ADDRESS_SELECT, "New Address");
    }

    public void fillShippingAddress(String fName, String lName, String mail, String countryName,
                                    String cityName, String address, String zipCode, String phoneNo) {
        type(SHIPPING_FIRST_NAME, fName);
        type(SHIPPING_LAST_NAME, lName);
        type(SHIPPING_EMAIL, mail);
        selectByText(SHIPPING_COUNTRY, countryName);
        type(SHIPPING_CITY, cityName);
        type(SHIPPING_ADDRESS1, address);
        type(SHIPPING_ZIP, zipCode);
        type(SHIPPING_PHONE, phoneNo);
    }

    public void selectInStorePickup() {
        selectCheckBox(PICKUP_IN_STORE_CHECKBOX);
    }

    public boolean isShippingAddressSelectHidden() {
        try {
            new WebDriverWait(driver, STEP_TIMEOUT).until(d -> {
                var elements = d.findElements(SHIPPING_ADDRESS_SELECT);
                return elements.isEmpty() || !elements.get(0).isDisplayed();
            });
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ==================== Step 3: Shipping method ====================

    public void chooseGround() { myClick(SHIPPING_GROUND); }
    public void chooseNextDayAir() { myClick(SHIPPING_NEXT_DAY_AIR); }
    public void choose2ndDayAir() { myClick(SHIPPING_SECOND_DAY_AIR); }

    public boolean isGroundSelected() { return isSelected(SHIPPING_GROUND); }
    public boolean isNextDayAirSelected() { return isSelected(SHIPPING_NEXT_DAY_AIR); }
    public boolean is2ndDayAirSelected() { return isSelected(SHIPPING_SECOND_DAY_AIR); }

    // ==================== Step 4: Payment method ====================

    public void choosePaymentMethod(String method) {
        By option = switch (method) {
            case "Cash On Delivery" -> PAYMENT_CASH_ON_DELIVERY;
            case "Check / Money Order" -> PAYMENT_CHECK_MONEY_ORDER;
            case "Credit Card" -> PAYMENT_CREDIT_CARD;
            case "Purchase Order" -> PAYMENT_PURCHASE_ORDER;
            default -> throw new IllegalArgumentException("Unknown payment method: " + method);
        };
        myClick(option);
    }

    public void chooseCheckMoneyOrder() { myClick(PAYMENT_CHECK_MONEY_ORDER); }
    public boolean isCheckMoneyOrderSelected() { return isSelected(PAYMENT_CHECK_MONEY_ORDER); }

    // ==================== Step 5: Payment information ====================

    public void chooseCardType(String type) {
        selectByText(CARD_TYPE, type);
    }

    public void fillCreditCard(String name, String number, String month, String year, String code) {
        type(CARDHOLDER_NAME, name);
        type(CARD_NUMBER, number);
        selectByText(CARD_EXPIRE_MONTH, month);
        selectByText(CARD_EXPIRE_YEAR, year);
        type(CARD_CODE, code);
    }

    public void fillPurchaseOrder(String value) {
        type(PO_NUMBER, value);
    }

    public String getPaymentInfoText() {
        return getText(PAYMENT_INFO_SECTION);
    }

    /** Text of the payment section once validation errors show up, or "" if none appear. */
    public String getPaymentErrors() {
        try {
            new WebDriverWait(driver, STEP_TIMEOUT)
                    .until(d -> !d.findElements(PAYMENT_INFO_ERRORS).isEmpty());
        } catch (TimeoutException ignored) {
            return "";
        }
        return getText(PAYMENT_INFO_SECTION);
    }

    // ==================== Step navigation ====================

    public void continueBilling() { myClick(BILLING_CONTINUE); }
    public void continueShipping() { myClick(SHIPPING_CONTINUE); }
    public void continueShippingMethod() { myClick(SHIPPING_METHOD_CONTINUE); }
    public void continuePaymentMethod() { myClick(PAYMENT_METHOD_CONTINUE); }
    public void continuePaymentInfo() { myClick(PAYMENT_INFO_CONTINUE); }
    public void confirmOrder() { myClick(CONFIRM_ORDER_BTN); }

    public void clickBackFromShipping() { myClick(SHIPPING_BACK); }
    public void clickBackFromShippingMethod() { myClick(SHIPPING_METHOD_BACK); }
    public void clickBackFromPaymentMethod() { myClick(PAYMENT_METHOD_BACK); }
    public void clickBackFromPaymentInfo() { myClick(PAYMENT_INFO_BACK); }
    public void clickBackFromConfirm() { myClick(CONFIRM_BACK); }

    public void clickPaymentMethodTitle() { myClick(PAYMENT_METHOD_TITLE); }
    public void clickConfirmOrderTitle() { myClick(CONFIRM_ORDER_TITLE); }

    public boolean isBillingStepOpened() { return isOpened(BILLING_STEP_ACTIVE); }
    public boolean isShippingStepOpened() { return isOpened(SHIPPING_STEP_ACTIVE); }
    public boolean isShippingMethodStepOpened() { return isOpened(SHIPPING_METHOD_STEP_ACTIVE); }
    public boolean isPaymentMethodStepOpened() { return isOpened(PAYMENT_METHOD_STEP_ACTIVE); }
    public boolean isPaymentInfoStepOpened() { return isOpened(PAYMENT_INFO_STEP_ACTIVE); }
    public boolean isConfirmStepOpened() { return isOpened(CONFIRM_STEP_ACTIVE); }

    // ==================== Flows (start from an open Billing step) ====================

    /** Billing (default address) -> Shipping step is open. */
    public void goToShippingStep() {
        fillDefaultBillingAddress();
        continueBilling();
    }

    public void goToShippingMethodStep() {
        goToShippingStep();
        continueShipping();
    }

    public void goToPaymentMethodStep() {
        goToShippingMethodStep();
        continueShippingMethod();
    }

    public void goToPaymentInfoStep(String paymentMethod) {
        goToPaymentMethodStep();
        choosePaymentMethod(paymentMethod);
        continuePaymentMethod();
    }

    /** Default address, Cash On Delivery -> Confirm step is open. */
    public void goToConfirmStep() {
        goToPaymentInfoStep("Cash On Delivery");
        continuePaymentInfo();
    }

    /** Billing already filled by the caller -> keep pressing Continue until the Confirm step. */
    public void continueToConfirmStep() {
        continueBilling();
        continueShipping();
        continueShippingMethod();
        continuePaymentMethod();
        continuePaymentInfo();
    }

    /** Whole guest purchase with default data, ending on the "order completed" page. */
    public void placeGuestOrder() {
        startGuestCheckoutAndReachBilling();
        goToConfirmStep();
        confirmOrder();
    }

    // ==================== Helpers ====================

    private boolean isOpened(By stepLocator) {
        try {
            new WebDriverWait(driver, STEP_TIMEOUT).until(d -> !d.findElements(stepLocator).isEmpty());
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    private String getValue(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getDomProperty("value");
    }

    private String getSelectedText(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return new Select(element).getFirstSelectedOption().getText();
    }
}
