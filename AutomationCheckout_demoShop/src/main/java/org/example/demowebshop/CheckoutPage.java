package org.example.demowebshop;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    private final String baseUrl = "https://demowebshop.tricentis.com/";

    // Locators
    private final By addToCartBtn = By.id("add-to-cart-button-31");
    private final By notificationBar = By.cssSelector("#bar-notification .content");
    private final By termsCheckbox = By.id("termsofservice");
    private final By checkoutBtn = By.id("checkout");
    private final By checkoutAsGuestBtn = By.cssSelector("input.checkout-as-guest-button");

    private final By firstName = By.id("BillingNewAddress_FirstName");
    private final By lastName = By.id("BillingNewAddress_LastName");
    private final By email = By.id("BillingNewAddress_Email");
    private final By country = By.id("BillingNewAddress_CountryId");
    private final By city = By.id("BillingNewAddress_City");
    private final By address1 = By.id("BillingNewAddress_Address1");
    private final By zip = By.id("BillingNewAddress_ZipPostalCode");
    private final By phone = By.id("BillingNewAddress_PhoneNumber");

    private final By billingContinue = By.cssSelector("#billing-buttons-container .new-address-next-step-button");
    private final By shippingContinue = By.cssSelector("#shipping-buttons-container .new-address-next-step-button");
    private final By shippingMethodContinue = By.cssSelector("#shipping-method-buttons-container .shipping-method-next-step-button");
    private final By paymentMethodContinue = By.cssSelector("#payment-method-buttons-container .payment-method-next-step-button");
    private final By paymentInfoContinue = By.cssSelector("#payment-info-buttons-container .payment-info-next-step-button");
    private final By confirmBtn = By.cssSelector("#confirm-order-buttons-container .confirm-order-next-step-button");

    private final By successMessage = By.cssSelector("div.order-completed div.title strong");



    // Methods
    public void addLaptopToCart() {
        driver.get(baseUrl + "141-inch-laptop");
        myClick(addToCartBtn);
        isDisplayed(notificationBar);
    }

    public void openCartPage() {
        driver.get(baseUrl + "cart");
    }

    public void startCheckoutAsGuest() {
        selectCheckBox(termsCheckbox);
        myClick(checkoutBtn);
        myClick(checkoutAsGuestBtn);
    }

    public void fillBillingAddress(String fName, String lName, String mail, String countryName,
                                   String cityName, String address, String zipCode, String phoneNo) {
        type(firstName, fName);
        type(lastName, lName);
        type(email, mail);
        selectByText(country, countryName);
        type(city, cityName);
        type(address1, address);
        type(zip, zipCode);
        type(phone, phoneNo);
    }

    public void continueBilling() { myClick(billingContinue); }
    public void continueShipping() { myClick(shippingContinue); }
    public void continueShippingMethod() { myClick(shippingMethodContinue); }
    public void continuePaymentMethod() { myClick(paymentMethodContinue); }
    public void continuePaymentInfo() { myClick(paymentInfoContinue); }
    public void confirmOrder() { myClick(confirmBtn); }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}