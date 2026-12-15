package com.demowebshop.checkout;

import org.openqa.selenium.By;

/**
 * Every locator used by the checkout module, in one place and in the order of the checkout flow.
 * If the site changes, this is the only file to touch.
 * Used with: import static com.demowebshop.checkout.CheckoutLocators.*;
 */
public final class CheckoutLocators {

    private CheckoutLocators() {
    }

    // ==================== Product & Cart ====================
    public static final By ADD_TO_CART_BTN = By.id("add-to-cart-button-31");
    public static final By NOTIFICATION_BAR = By.cssSelector("#bar-notification .content");
    public static final By CART_COUNTER = By.cssSelector("span.cart-qty");
    public static final By EMPTY_CART_MESSAGE = By.cssSelector("div.order-summary-content");
    public static final By TERMS_CHECKBOX = By.id("termsofservice");
    public static final By CHECKOUT_BTN = By.id("checkout");
    public static final By CHECKOUT_AS_GUEST_BTN = By.cssSelector("input.checkout-as-guest-button");

    // ==================== Step 1: Billing address ====================
    public static final By BILLING_FIRST_NAME = By.id("BillingNewAddress_FirstName");
    public static final By BILLING_LAST_NAME = By.id("BillingNewAddress_LastName");
    public static final By BILLING_EMAIL = By.id("BillingNewAddress_Email");
    public static final By BILLING_COUNTRY = By.id("BillingNewAddress_CountryId");
    public static final By BILLING_CITY = By.id("BillingNewAddress_City");
    public static final By BILLING_ADDRESS1 = By.id("BillingNewAddress_Address1");
    public static final By BILLING_ZIP = By.id("BillingNewAddress_ZipPostalCode");
    public static final By BILLING_PHONE = By.id("BillingNewAddress_PhoneNumber");

    public static final By BILLING_VALIDATION_ERRORS = By.cssSelector("span.field-validation-error");
    public static final By BILLING_FIRST_NAME_ERROR = By.cssSelector("span[data-valmsg-for='BillingNewAddress.FirstName']");
    public static final By BILLING_EMAIL_ERROR = By.cssSelector("span[data-valmsg-for='BillingNewAddress.Email']");

    // ==================== Step 2: Shipping address ====================
    public static final By SHIPPING_ADDRESS_SELECT = By.id("shipping-address-select");
    public static final By PICKUP_IN_STORE_CHECKBOX = By.id("PickUpInStore");

    public static final By SHIPPING_FIRST_NAME = By.id("ShippingNewAddress_FirstName");
    public static final By SHIPPING_LAST_NAME = By.id("ShippingNewAddress_LastName");
    public static final By SHIPPING_EMAIL = By.id("ShippingNewAddress_Email");
    public static final By SHIPPING_COUNTRY = By.id("ShippingNewAddress_CountryId");
    public static final By SHIPPING_CITY = By.id("ShippingNewAddress_City");
    public static final By SHIPPING_ADDRESS1 = By.id("ShippingNewAddress_Address1");
    public static final By SHIPPING_ZIP = By.id("ShippingNewAddress_ZipPostalCode");
    public static final By SHIPPING_PHONE = By.id("ShippingNewAddress_PhoneNumber");

    // ==================== Step 3: Shipping method ====================
    public static final By SHIPPING_GROUND = By.id("shippingoption_0");
    public static final By SHIPPING_NEXT_DAY_AIR = By.id("shippingoption_1");
    public static final By SHIPPING_SECOND_DAY_AIR = By.id("shippingoption_2");

    // ==================== Step 4: Payment method ====================
    public static final By PAYMENT_CASH_ON_DELIVERY = By.id("paymentmethod_0");
    public static final By PAYMENT_CHECK_MONEY_ORDER = By.id("paymentmethod_1");
    public static final By PAYMENT_CREDIT_CARD = By.id("paymentmethod_2");
    public static final By PAYMENT_PURCHASE_ORDER = By.id("paymentmethod_3");

    // ==================== Step 5: Payment information ====================
    public static final By PAYMENT_INFO_SECTION = By.id("checkout-payment-info-load");
    public static final By PAYMENT_INFO_ERRORS = By.cssSelector("#checkout-payment-info-load .validation-summary-errors li");
    public static final By CARD_TYPE = By.id("CreditCardType");
    public static final By CARDHOLDER_NAME = By.id("CardholderName");
    public static final By CARD_NUMBER = By.id("CardNumber");
    public static final By CARD_EXPIRE_MONTH = By.id("ExpireMonth");
    public static final By CARD_EXPIRE_YEAR = By.id("ExpireYear");
    public static final By CARD_CODE = By.id("CardCode");
    public static final By PO_NUMBER = By.id("PurchaseOrderNumber");

    // ==================== Step navigation (Continue / Back / titles / active step) ====================
    public static final By BILLING_CONTINUE = By.cssSelector("#billing-buttons-container .new-address-next-step-button");
    public static final By SHIPPING_CONTINUE = By.cssSelector("#shipping-buttons-container .new-address-next-step-button");
    public static final By SHIPPING_METHOD_CONTINUE = By.cssSelector("#shipping-method-buttons-container .shipping-method-next-step-button");
    public static final By PAYMENT_METHOD_CONTINUE = By.cssSelector("#payment-method-buttons-container .payment-method-next-step-button");
    public static final By PAYMENT_INFO_CONTINUE = By.cssSelector("#payment-info-buttons-container .payment-info-next-step-button");
    public static final By CONFIRM_ORDER_BTN = By.cssSelector("#confirm-order-buttons-container .confirm-order-next-step-button");

    public static final By SHIPPING_BACK = By.cssSelector("#shipping-buttons-container .back-link a");
    public static final By SHIPPING_METHOD_BACK = By.cssSelector("#shipping-method-buttons-container .back-link a");
    public static final By PAYMENT_METHOD_BACK = By.cssSelector("#payment-method-buttons-container .back-link a");
    public static final By PAYMENT_INFO_BACK = By.cssSelector("#payment-info-buttons-container .back-link a");
    public static final By CONFIRM_BACK = By.cssSelector("#confirm-order-buttons-container .back-link a");

    public static final By PAYMENT_METHOD_TITLE = By.cssSelector("#opc-payment_method .step-title");
    public static final By CONFIRM_ORDER_TITLE = By.cssSelector("#opc-confirm_order .step-title");

    public static final By BILLING_STEP_ACTIVE = By.cssSelector("#opc-billing.active");
    public static final By SHIPPING_STEP_ACTIVE = By.cssSelector("#opc-shipping.active");
    public static final By SHIPPING_METHOD_STEP_ACTIVE = By.cssSelector("#opc-shipping_method.active");
    public static final By PAYMENT_METHOD_STEP_ACTIVE = By.cssSelector("#opc-payment_method.active");
    public static final By PAYMENT_INFO_STEP_ACTIVE = By.cssSelector("#opc-payment_info.active");
    public static final By CONFIRM_STEP_ACTIVE = By.cssSelector("#opc-confirm_order.active");

    // ==================== Order completed page ====================
    public static final By ORDER_SUCCESS_MESSAGE = By.cssSelector("div.order-completed div.title strong");
    public static final By ORDER_NUMBER_LINE = By.cssSelector("div.order-completed ul.details li:first-child");
    public static final By ORDER_DETAILS_LINK = By.cssSelector("div.order-completed a[href*='orderdetails']");
    public static final By ORDER_COMPLETED_CONTINUE = By.cssSelector("input.order-completed-continue-button");

    // ==================== Order details page ====================
    public static final By DETAILS_ORDER_TOTAL = By.cssSelector("div.order-details-page td.cart-total-right strong");
    public static final By DETAILS_ORDER_NUMBER = By.cssSelector("div.order-overview div.order-number");
    public static final By PDF_INVOICE_BTN = By.cssSelector("a.pdf-invoice-button");
    public static final By PRINT_BTN = By.cssSelector("a.print-order-button");
    public static final By RE_ORDER_BTN = By.cssSelector("input.re-order-button");

    // ==================== Totals table (cart and confirm step) ====================
    public static final By ORDER_TOTAL = By.cssSelector("table.cart-total .order-total");

    /** Value cell of a totals row, e.g. "Sub-Total", "Shipping", "Payment method additional fee", "Tax". */
    public static By totalsRowValue(String label) {
        return By.xpath("//table[@class='cart-total']//tr[td[starts-with(normalize-space(.),'"
                + label + "')]]/td[2]");
    }
}
