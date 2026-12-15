package com.demowebshop.checkout;

import com.demowebshop.common.BasePage;
import org.openqa.selenium.WebDriver;

import static com.demowebshop.checkout.CheckoutLocators.*;

/** "Order completed" page, "Order details" page and the totals table. Locators live in CheckoutLocators. */
public class ConfirmCheckoutPage extends BasePage {

    public ConfirmCheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ==================== Order completed page ====================

    public String getSuccessMessage() { return getText(ORDER_SUCCESS_MESSAGE); }
    public boolean isSuccessMessageDisplayed() { return isDisplayed(ORDER_SUCCESS_MESSAGE); }

    /** Full line, e.g. "Order number: 123456". */
    public String getOrderNumberLine() { return getText(ORDER_NUMBER_LINE); }

    /** Digits only, e.g. "123456". */
    public String getOrderNumberValue() { return getOrderNumberLine().replaceAll("\\D", ""); }

    public boolean isOrderDetailsLinkDisplayed() { return isDisplayed(ORDER_DETAILS_LINK); }
    public String getOrderDetailsLinkText() { return getText(ORDER_DETAILS_LINK); }
    public void openDetails() { myClick(ORDER_DETAILS_LINK); }
    public void clickContinue() { myClick(ORDER_COMPLETED_CONTINUE); }

    // ==================== Order details page ====================

    public String getDetailsOrderNumber() { return getText(DETAILS_ORDER_NUMBER); }

    /** Order Total shown on the order details page (different markup from the confirm step). */
    public double getDetailsTotal() { return toNumber(getText(DETAILS_ORDER_TOTAL)); }

    public boolean isPdfInvoiceDisplayed() { return isDisplayed(PDF_INVOICE_BTN); }
    public boolean isPrintDisplayed() { return isDisplayed(PRINT_BTN); }
    public boolean isReOrderDisplayed() { return isDisplayed(RE_ORDER_BTN); }

    public void clickPdfInvoice() { myClick(PDF_INVOICE_BTN); }
    public void clickPrint() { myClick(PRINT_BTN); }
    public void clickReOrder() { myClick(RE_ORDER_BTN); }

    // ==================== Totals table ====================

    public String getCartCounter() { return getText(CART_COUNTER); }

    /** Order Total on the cart / Confirm order step. */
    public double getTotal() { return toNumber(getText(ORDER_TOTAL)); }

    /** label: "Sub-Total", "Shipping", "Payment method additional fee", "Tax". */
    public double getAmount(String label) { return toNumber(getText(totalsRowValue(label))); }

    private double toNumber(String text) {
        return Double.parseDouble(text.replaceAll("[^0-9.]", ""));
    }
}
