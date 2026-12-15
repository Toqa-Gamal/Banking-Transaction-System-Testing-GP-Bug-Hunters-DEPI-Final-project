package com.demowebshop.checkout;

import com.demowebshop.common.BaseTest;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class BillingTest extends BaseTest {

    private CheckoutPage checkout;

    @BeforeMethod
    public void initPages() {
        checkout = new CheckoutPage(driver);
    }

    @Test(description = "TC-09-04 | verify that you can't complete checkout with empty billing address fields")
    public void TC_09_04_cannotContinueWithEmptyBillingFields() {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.continueBilling();

        Assert.assertEquals(checkout.getValidationErrorsCount(), 8,
                "Expected a validation error for each of the 8 required billing fields");
        Assert.assertEquals(checkout.getFirstNameError(), "First name is required.",
                "First name error message is wrong");
    }
    @DataProvider(name = "firstNameData")
    public Object[][] firstNameData() {
        return new Object[][]{
                // TC id,   first name,     should billing be accepted?
                {"TC-09-05", "34",                                false},
                {"TC-09-06", "TQ",                                 true},
                {"TC-09-07", "uRAoeNwbghqY- aiHimyeTZ'IaLVyx",       true},   // 30 chars
                {"TC-09-08", "T",                                    false},
                {"TC-09-09", "dw*(&%#@%!}",                          false},
                {"TC-09-10", "mRMCpuXwjRjHQsUFEkxyHMegqnrxnMz",     false},
        };
    }

    @Test(dataProvider = "firstNameData")
    public void TC_09_05_to_10_firstNameValidation(String tcId, String firstName, boolean shouldBeAccepted) {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.fillBillingAddress(firstName, "Gamal", "y7@gmail.com",
                "Egypt", "Cairo", "New Cairo", "4723476", "01095435612");
        checkout.continueBilling();

        Assert.assertEquals(checkout.isShippingStepOpened() , shouldBeAccepted,
                tcId + " | first name [" + firstName + "] accepted=" + shouldBeAccepted);
    }

    @DataProvider(name = "lastNameData")
    public Object[][] lastNameData() {
        return new Object[][]{
                // TC id,       last name,                         should billing be accepted?
                {"TC-09-11", "45",                                false},
                {"TC-09-12", "Mo",                                 true},
                {"TC-09-13", "uRAoeNwbghqY- aiHimyeTZ'IaLVyx",     true},   // 30 chars
                {"TC-09-14", "W",                                  false},
                {"TC-09-15", "dw*(&%#@%!}",                        false},
                {"TC-09-16", "mRMCpuXwjRjHQsUFEkxyHMegqnrxnMz",   false}
        };
    }

    @Test(dataProvider = "lastNameData")
    public void TC_09_11_to_16_lastNameValidation(String tcId, String lastName, boolean shouldBeAccepted) {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.fillBillingAddress("Sawsan", lastName, "y7@gmail.com",
                "Egypt", "Cairo", "New Cairo", "4723476", "01095435612");
        checkout.continueBilling();

        Assert.assertEquals(checkout.isShippingStepOpened(), shouldBeAccepted,
                tcId + " | last name [" + lastName + "] accepted=" + shouldBeAccepted);
    }

    @DataProvider(name = "shippingAddressData")
    public Object[][] shippingAddressData() {
        return new Object[][]{
                // TC id,      is shipping address different from billing?
                {"TC-09-18 (same as billing)", false},
                {"TC-09-18 (different from billing)", true}
        };
    }

    @Test(dataProvider = "shippingAddressData")
    public void TC_09_18_continueWithSameOrDifferentShippingAddress(String scenario, boolean different) {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.goToShippingStep();
        Assert.assertTrue(checkout.isShippingStepOpened(), "Shipping step did not open");

        if (different) {
            checkout.chooseNewShippingAddress();
            checkout.fillShippingAddress("Mona", "Ali", "mona.test@example.com",
                    "Egypt", "Giza", "45 Another Street", "12511", "01198765432");
        }
        checkout.continueShipping();

        Assert.assertTrue(checkout.isShippingMethodStepOpened(),
                scenario + " | could not continue to Shipping method");
    }

    @DataProvider(name = "invalidEmailData")
    public Object[][] invalidEmailData() {
        return new Object[][]{
                // TC id,      invalid email
                {"TC-09-19", "toqa.test"},        //
                {"TC-09-20", "toqa@2@ dd.com"}    //
        };
    }

    @Test(dataProvider = "invalidEmailData")
    public void TC_09_19_to_20_invalidEmailValidation(String tcId, String invalidEmail) {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.fillBillingAddress("Toqa", "Gamal", invalidEmail,
                "Egypt", "Cairo", "12 Test Street", "11511", "01012345678");
        checkout.continueBilling();

        Assert.assertFalse(checkout.isShippingStepOpened(),
                tcId + " | billing accepted invalid email [" + invalidEmail + "]");
        Assert.assertEquals(checkout.getEmailError(), "Wrong email",
                tcId + " | email error message is wrong");
    }

    @Test(description = "TC-09-21 | verify that you can't continue with city and address1 related to country you choose")
    public void TC_09_21_cityAndAddressMustMatchCountry() {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.fillBillingAddress("Toqa", "Gamal", "toqa.test@example.com",
                "Egypt", "Paris", "12 Champs Elysees Avenue", "11511", "01012345678");
        checkout.continueBilling();

        Assert.assertFalse(checkout.isShippingStepOpened(),
                "Billing accepted a city and address that don't belong to the selected country (Egypt)");
    }

    @DataProvider(name = "zipAndPhoneData")
    public Object[][] zipAndPhoneData() {
        return new Object[][]{
                // TC id,    zip,        phone
                {"TC-09-22", "ABCDE",    "01012345678"},   // zip contains letters
                {"TC-09-23", "11511",    "0101ABCD678"},   // phone contains letters
                {"TC-09-24", "115 11",   "01012345678"},   // zip contains a space
                {"TC-09-25", "11511",    "0101 234 5678"}  // phone contains spaces
        };
    }

    @Test(dataProvider = "zipAndPhoneData")
    public void TC_09_22_to_25_zipAndPhoneValidation(String tcId, String zip, String phone) {
        // Reach the billing step as a guest
        checkout.startGuestCheckoutAndReachBilling();

        // Fill valid data except for the invalid zip or phone
        checkout.fillBillingAddress("Toqa", "Gamal", "toqa.test@example.com",
                "Egypt", "Cairo", "12 Test Street", zip, phone);
        checkout.continueBilling();

        // Billing must be rejected, so the Shipping step must not open
        Assert.assertFalse(checkout.isShippingStepOpened(),
                tcId + " | billing accepted invalid zip [" + zip + "] or phone [" + phone + "]");
    }
    @DataProvider(name = "phoneLengthData")
    public Object[][] phoneLengthData() {
        return new Object[][]{
                // TC id,    phone,              should billing be accepted?
                {"TC-09-26", "1012345678",       true},    // 10 digits (lower bound)
                {"TC-09-27", "101234567890123",  true},    // 15 digits (upper bound)
                {"TC-09-28", "101234567",        false},   // 9 digits (out of range)
                {"TC-09-29", "1012345678901230", false}    // 16 digits (out of range)
        };
    }

    @Test(dataProvider = "phoneLengthData")
    public void TC_09_26_to_29_phoneLengthValidation(String tcId, String phone, boolean shouldBeAccepted) {
        checkout.startGuestCheckoutAndReachBilling();
        checkout.fillBillingAddress("Toqa", "Gamal", "toqa.test@example.com",
                "Egypt", "Cairo", "12 Test Street", "11511", phone);
        checkout.continueBilling();

        Assert.assertEquals(checkout.isShippingStepOpened(), shouldBeAccepted,
                tcId + " | phone [" + phone + "] (" + phone.length() + " digits) accepted=" + shouldBeAccepted);
    }
}

