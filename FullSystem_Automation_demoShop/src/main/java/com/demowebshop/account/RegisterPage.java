package com.demowebshop.account;

import com.demowebshop.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Registration page - used by both the account and checkout modules. */
public class RegisterPage extends BasePage {

    private static final String REGISTER_URL = "https://demowebshop.tricentis.com/register";

    // Locators
    private final By genderMale = By.id("gender-male");
    private final By genderFemale = By.id("gender-female");
    private final By firstNameInput = By.id("FirstName");
    private final By lastNameInput = By.id("LastName");
    private final By emailInput = By.id("Email");
    private final By passwordInput = By.id("Password");
    private final By confirmPasswordInput = By.id("ConfirmPassword");
    private final By registerButton = By.id("register-button");
    private final By resultMessage = By.cssSelector("div.result");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(REGISTER_URL);
    }

    /** gender: "M" or "F" (anything else leaves the gender unselected). */
    public void register(String gender, String firstName, String lastName,
                         String email, String password, String confirmPassword) {
        if ("M".equalsIgnoreCase(gender)) {
            myClick(genderMale);
        } else if ("F".equalsIgnoreCase(gender)) {
            myClick(genderFemale);
        }
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(emailInput, email);
        type(passwordInput, password);
        type(confirmPasswordInput, confirmPassword);
        myClick(registerButton);
    }

    /** Shortcut: female user, password typed in both fields. */
    public void register(String firstName, String lastName, String email, String password) {
        register("F", firstName, lastName, email, password, password);
    }

    public String getResultMessage() {
        return getText(resultMessage);
    }
}
