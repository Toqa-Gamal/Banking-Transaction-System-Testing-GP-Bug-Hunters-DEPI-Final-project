package com.demowebshop.cart;

import com.demowebshop.common.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCartPage extends BasePage {

    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }
    private final String baseUrl = "https://demowebshop.tricentis.com/";
    // ==================== Locators ====================

    // Header & Navigation
    private final By shoppingCartLink = By.cssSelector("#topcartlink a.ico-cart");
    private final By headerCartQty = By.cssSelector("#topcartlink span.cart-qty");
    private final By booksMenuLink = By.cssSelector("ul.top-menu li a[href='/books']");
    private final By notificationBarText = By.cssSelector("#bar-notification p.content");
    private final By notificationCloseBtn = By.cssSelector("#bar-notification span.close");
    private final By loggedInAccountLink = By.cssSelector(".header-links a.account");

    // Product Details
    private final By detailsQtyInput = By.cssSelector("div.add-to-cart input.qty-input");
    private final By detailsAddToCartBtn = By.cssSelector("div.add-to-cart input.add-to-cart-button");

    // Shopping Cart Table & Empty State
    private final By cartPageHeading = By.cssSelector(".shopping-cart-page .page-title h1");
    private final By emptyCartMessage = By.cssSelector(".shopping-cart-page div.order-summary-content");
    private final By cartRows = By.cssSelector("table.cart tbody tr.cart-item-row");
    private final By updateCartBtn = By.name("updatecart");
    private final By cartValidationErrors = By.cssSelector(
            ".shopping-cart-page .message-error, .shopping-cart-page .field-validation-error, .shopping-cart-page .validation-summary-errors");

    // Discount Coupon & Gift Cards
    private final By couponInput = By.cssSelector(".coupon-box input[name='discountcouponcode']");
    private final By applyCouponBtn = By.cssSelector(".coupon-box input[name='applydiscountcouponcode']");
    private final By couponMessage = By.cssSelector(".coupon-box div.message");

    private final By giftCardInput = By.cssSelector(".giftcard-box input[name='giftcardcouponcode']");
    private final By addGiftCardBtn = By.cssSelector(".giftcard-box input[name='applygiftcardcouponcode']");
    private final By giftCardMessage = By.cssSelector(".giftcard-box div.message");

    // Estimate Shipping
    private final By countryDropdown = By.id("CountryId");
    private final By stateDropdown = By.id("StateProvinceId");
    private final By zipCodeInput = By.id("ZipPostalCode");
    private final By estimateShippingBtn = By.name("estimateshipping");
    private final By shippingResultItems = By.cssSelector("ul.shipping-results li.shipping-option-item");
    private final By shippingOptionNames = By.cssSelector("ul.shipping-results li.shipping-option-item strong.option-name");
    private final By shippingValidationErrors = By.cssSelector(
            ".shipping .message-error, .shipping .field-validation-error, .shipping .validation-summary-errors, .shipping .message");

    // Totals Table
    private final By subTotalValue = By.xpath(
            "//table[@class='cart-total']//tr[td[@class='cart-total-left']/span[normalize-space()='Sub-Total:']]/td[@class='cart-total-right']//span");
    private final By shippingTotalValue = By.xpath(
            "//table[@class='cart-total']//tr[td[@class='cart-total-left']/span[normalize-space()='Shipping:']]/td[@class='cart-total-right']//span");
    private final By taxTotalValue = By.xpath(
            "//table[@class='cart-total']//tr[td[@class='cart-total-left']/span[normalize-space()='Tax:']]/td[@class='cart-total-right']//span");
    private final By orderTotalValue = By.xpath(
            "//table[@class='cart-total']//tr[td[@class='cart-total-left']/span[normalize-space()='Total:']]/td[@class='cart-total-right']//span");

    // Terms of Service & Checkout
    private final By termsCheckbox = By.id("termsofservice");
    private final By checkoutBtn = By.id("checkout");
    private final By termsDialogTitle = By.cssSelector(".ui-dialog span.ui-dialog-title");
    private final By termsDialogText = By.cssSelector("#terms-of-service-warning-box p");
    private final By termsDialogCloseBtn = By.cssSelector(".ui-dialog button.ui-dialog-titlebar-close");

    // Guest Sign-In & One-Page Checkout
    private final By pageHeading = By.cssSelector(".page-title h1");
    private final By checkoutAsGuestBtn = By.cssSelector("input.checkout-as-guest-button");
    private final By guestRegisterBtn = By.cssSelector(".checkout-as-guest-or-register-block input.register-button");
    private final By guestLoginBtn = By.cssSelector(".returning-wrapper input.login-button");
    private final By billingStepActive = By.cssSelector("li#opc-billing.active");

    // Register (for logged-in checkout test setup)
    private final By genderFemaleRadio = By.id("gender-female");
    private final By registerFirstName = By.id("FirstName");
    private final By registerLastName = By.id("LastName");
    private final By registerEmail = By.id("Email");
    private final By registerPassword = By.id("Password");
    private final By registerConfirmPassword = By.id("ConfirmPassword");
    private final By registerSubmitBtn = By.id("register-button");

    // Dynamic Product Locators
    private By productTitleLink(String productName) {
        return By.xpath("//h2[@class='product-title']/a[normalize-space()='" + productName + "']");
    }

    private By productCardAddToCartBtn(String productName) {
        return By.xpath("//div[contains(@class,'product-item')][.//h2[@class='product-title']/a[normalize-space()='"
                + productName + "']]//input[contains(@class,'product-box-add-to-cart-button')]");
    }

    private By cartProductNameLink(String productName) {
        return By.xpath("//table[@class='cart']//tr[contains(@class,'cart-item-row')]//a[@class='product-name' and normalize-space()='"
                + productName + "']");
    }

    private By cartItemRemoveCheckbox(String productName) {
        return By.xpath("//table[@class='cart']//tr[contains(@class,'cart-item-row')][.//a[@class='product-name' and normalize-space()='"
                + productName + "']]//input[@name='removefromcart']");
    }

    private By cartItemQtyInput(String productName) {
        return By.xpath("//table[@class='cart']//tr[contains(@class,'cart-item-row')][.//a[@class='product-name' and normalize-space()='"
                + productName + "']]//input[contains(@class,'qty-input')]");
    }

    private By cartItemSubtotal(String productName) {
        return By.xpath("//table[@class='cart']//tr[contains(@class,'cart-item-row')][.//a[@class='product-name' and normalize-space()='"
                + productName + "']]//span[@class='product-subtotal']");
    }

    // ==================== Actions ====================

    public void openHomePage() {
        driver.get(baseUrl);
    }

    public void openBooksCategory() {
        closeNotificationIfVisible();
        myClick(booksMenuLink);
    }

    public void openShoppingCartFromHeader() {
        closeNotificationIfVisible();
        myClick(shoppingCartLink);
        isDisplayed(cartPageHeading);
    }

    public void openCartPage() {
        driver.get(baseUrl + "cart");
        isDisplayed(cartPageHeading);
    }

    public void closeNotificationIfVisible() {
        List<WebElement> closeBtns = driver.findElements(notificationCloseBtn);
        if (!closeBtns.isEmpty() && closeBtns.get(0).isDisplayed()) {
            closeBtns.get(0).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(notificationBarText));
        }
    }

    public String getHeaderCartQty() {
        return getText(headerCartQty).trim();
    }

    public String getNotificationMessage() {
        return getText(notificationBarText).trim();
    }

    public void addProductFromList(String productName) {
        String previousQty = getText(headerCartQty);
        myClick(productCardAddToCartBtn(productName));
        isDisplayed(notificationBarText);
        wait.until(d -> !d.findElement(headerCartQty).getText().equals(previousQty));
    }

    public void addProductFromDetails(String productName, String quantity) {
        String previousQty = getText(headerCartQty);
        myClick(productTitleLink(productName));
        type(detailsQtyInput, quantity);
        myClick(detailsAddToCartBtn);
        isDisplayed(notificationBarText);
        wait.until(d -> !d.findElement(headerCartQty).getText().equals(previousQty));
    }

    public String getEmptyCartMessage() {
        return getText(emptyCartMessage).trim();
    }

    public int getCartItemsCount() {
        return getElementsCount(cartRows);
    }

    public boolean isProductInCart(String productName) {
        return getElementsCount(cartProductNameLink(productName)) > 0;
    }

    public String getProductQuantity(String productName) {
        return getAttribute(cartItemQtyInput(productName), "value").trim();
    }

    public String getProductSubtotal(String productName) {
        return getText(cartItemSubtotal(productName)).trim();
    }

    public void setProductQuantity(String productName, String quantity) {
        type(cartItemQtyInput(productName), quantity);
    }

    public void checkRemoveCheckbox(String productName) {
        selectCheckBox(cartItemRemoveCheckbox(productName));
    }

    public boolean isRemoveCheckboxSelected(String productName) {
        return isSelected(cartItemRemoveCheckbox(productName));
    }

    public void clickUpdateShoppingCart() {
        myClick(updateCartBtn);
        isDisplayed(cartPageHeading);
    }

    public void updateProductQuantity(String productName, String quantity) {
        setProductQuantity(productName, quantity);
        clickUpdateShoppingCart();
    }

    public void removeProduct(String productName) {
        checkRemoveCheckbox(productName);
        clickUpdateShoppingCart();
    }

    public boolean isCartValidationErrorDisplayed() {
        return getElementsCount(cartValidationErrors) > 0;
    }

    // Coupon & Gift Card
    public void applyCoupon(String code) {
        type(couponInput, code);
        myClick(applyCouponBtn);
        isDisplayed(cartPageHeading);
    }

    public void submitEmptyCoupon() {
        type(couponInput, "");
        myClick(applyCouponBtn);
        isDisplayed(cartPageHeading);
    }

    public String getCouponMessage() {
        return getText(couponMessage).trim();
    }

    public void applyGiftCard(String code) {
        type(giftCardInput, code);
        myClick(addGiftCardBtn);
        isDisplayed(cartPageHeading);
    }

    public void submitEmptyGiftCard() {
        type(giftCardInput, "");
        myClick(addGiftCardBtn);
        isDisplayed(cartPageHeading);
    }

    public String getGiftCardMessage() {
        return getText(giftCardMessage).trim();
    }

    // Estimate Shipping
    public void selectEstimateCountry(String countryName) {
        selectByText(countryDropdown, countryName);
    }

    public void selectEstimateState(String stateName) {
        waitUntilPresent(By.xpath("//select[@id='StateProvinceId']/option[normalize-space()='" + stateName + "']"));
        selectByText(stateDropdown, stateName);
    }

    public void enterEstimateZip(String zipCode) {
        type(zipCodeInput, zipCode);
    }

    public void clickEstimateShipping() {
        myClick(estimateShippingBtn);
        isDisplayed(cartPageHeading);
    }

    public void estimateShipping(String countryName, String stateName, String zipCode) {
        selectEstimateCountry(countryName);
        selectEstimateState(stateName);
        enterEstimateZip(zipCode);
        clickEstimateShipping();
    }

    public int getShippingOptionsCount() {
        return getElementsCount(shippingResultItems);
    }

    public List<String> getShippingOptionNames() {
        List<WebElement> elements = driver.findElements(shippingOptionNames);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText().trim());
        }
        return names;
    }

    public boolean isShippingValidationErrorDisplayed() {
        return getElementsCount(shippingValidationErrors) > 0;
    }

    // Totals
    public String getSubTotal() {
        return getText(subTotalValue).trim();
    }

    public String getShippingCost() {
        return getText(shippingTotalValue).trim();
    }

    public String getTax() {
        return getText(taxTotalValue).trim();
    }

    public String getOrderTotal() {
        return getText(orderTotalValue).trim();
    }

    // Terms of Service & Checkout
    public void checkTermsOfService() {
        selectCheckBox(termsCheckbox);
    }

    public void clickCheckout() {
        myClick(checkoutBtn);
    }

    public void acceptTermsAndClickCheckout() {
        checkTermsOfService();
        clickCheckout();
    }

    public String getTermsDialogTitle() {
        return getText(termsDialogTitle).trim();
    }

    public String getTermsDialogText() {
        return getText(termsDialogText).trim();
    }

    public void closeTermsDialog() {
        myClick(termsDialogCloseBtn);
    }

    public String getPageHeading() {
        return getText(pageHeading).trim();
    }

    public boolean isCheckoutAsGuestDisplayed() {
        return isDisplayed(checkoutAsGuestBtn);
    }

    public boolean isGuestRegisterDisplayed() {
        return isDisplayed(guestRegisterBtn);
    }

    public boolean isGuestLoginDisplayed() {
        return isDisplayed(guestLoginBtn);
    }

    public boolean isBillingStepActive() {
        return isDisplayed(billingStepActive);
    }

    // Registration helper for logged-in cart tests
    public void registerAndLogin(String firstName, String lastName, String email, String password) {
        driver.get(baseUrl + "register");
        myClick(genderFemaleRadio);
        type(registerFirstName, firstName);
        type(registerLastName, lastName);
        type(registerEmail, email);
        type(registerPassword, password);
        type(registerConfirmPassword, password);
        myClick(registerSubmitBtn);
        isDisplayed(loggedInAccountLink);
    }
}
