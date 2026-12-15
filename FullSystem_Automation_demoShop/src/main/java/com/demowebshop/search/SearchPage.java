package com.demowebshop.search;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // =========================================
    // LOCATORS
    // =========================================

    private final By headerSearchBox =
            By.id("small-searchterms");

    private final By headerSearchButton =
            By.cssSelector(".search-box-button");

    private final By searchKeyword =
            By.id("Q");

    private final By searchButton =
            By.cssSelector(".search-input .search-button");

    private final By advancedSearch =
            By.id("As");

    private final By categoryDropdown =
            By.id("Cid");

    private final By searchSubcategories =
            By.id("Isc");

    private final By manufacturerDropdown =
            By.id("Mid");

    private final By priceFrom =
            By.id("Pf");

    private final By priceTo =
            By.id("Pt");

    private final By searchDescriptions =
            By.id("Sid");

    private final By productItems =
            By.cssSelector(".product-item");

    private final By productNames =
            By.cssSelector(".product-item .product-title a");

    private final By productPrices =
            By.cssSelector(".product-item .actual-price");

    // =========================================
    // CONSTRUCTOR
    // =========================================

    public SearchPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        this.wait.ignoring(
                StaleElementReferenceException.class);
    }

    // =========================================
    // BASIC SEARCH
    // =========================================

    public void enterHeaderKeyword(String keyword) {

        enterText(headerSearchBox, keyword);
    }

    public void clickHeaderSearch() {

        clickAndWaitForResponse(headerSearchButton);
    }

    public void searchFromHeader(String keyword) {

        enterHeaderKeyword(keyword);

        clickHeaderSearch();
    }

    public void openSearchPage() {

        driver.get(
                "https://demowebshop.tricentis.com/search");

        waitForPageReady();

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(searchKeyword));
    }

    public void enterKeyword(String keyword) {

        enterText(searchKeyword, keyword);
    }

    public void clickSearch() {

        clickAndWaitForResponse(searchButton);
    }

    public void search(String keyword) {

        enterKeyword(keyword);

        clickSearch();
    }

    // =========================================
    // ADVANCED SEARCH
    // =========================================

    public void enableAdvancedSearch() {

        setCheckbox(advancedSearch, true);

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(categoryDropdown));
    }

    public void disableAdvancedSearch() {

        setCheckbox(advancedSearch, false);
    }

    public boolean isAdvancedSearchEnabled() {

        return wait.until(d ->
                d.findElement(advancedSearch)
                        .isSelected() ? Boolean.TRUE : Boolean.FALSE);
    }

    public boolean areAdvancedOptionsDisplayed() {

        return isVisible(categoryDropdown)
                && isVisible(manufacturerDropdown)
                && isVisible(priceFrom)
                && isVisible(priceTo)
                && isVisible(searchDescriptions);
    }

    // =========================================
    // CATEGORY SEARCH
    // =========================================

    public void selectCategory(String category) {

        selectOption(categoryDropdown, category);
    }

    public String getSelectedCategory() {

        return wait.until(d ->
                new Select(d.findElement(categoryDropdown))
                        .getFirstSelectedOption()
                        .getText().trim());
    }

    public void setSearchSubcategories(boolean enabled) {

        setCheckbox(searchSubcategories, enabled);
    }

    public boolean isSearchSubcategoriesEnabled() {

        return driver.findElement(searchSubcategories)
                .isSelected();
    }

    // =========================================
    // MANUFACTURER SEARCH
    // =========================================

    public void selectManufacturer(String manufacturer) {

        selectOption(manufacturerDropdown, manufacturer);
    }

    public List<String> getManufacturers() {

        return wait.until(d -> {

            List<String> manufacturers =
                    new ArrayList<>();

            Select select = new Select(
                    d.findElement(manufacturerDropdown));

            for (WebElement option : select.getOptions()) {

                manufacturers.add(
                        option.getText().trim());
            }

            return manufacturers;
        });
    }

    public String getSelectedManufacturer() {

        return wait.until(d ->
                new Select(d.findElement(manufacturerDropdown))
                        .getFirstSelectedOption()
                        .getText().trim());
    }

    // =========================================
    // PRICE RANGE
    // =========================================

    public void setPriceRange(String from, String to) {

        enterText(priceFrom, from);

        enterText(priceTo, to);
    }

    public String getPriceFromValue() {

        return wait.until(d ->
                d.findElement(priceFrom)
                        .getDomProperty("value"));
    }

    public String getPriceToValue() {

        return wait.until(d ->
                d.findElement(priceTo)
                        .getDomProperty("value"));
    }

    // =========================================
    // PRODUCT DESCRIPTION SEARCH
    // =========================================

    public void setSearchDescriptions(boolean enabled) {

        setCheckbox(searchDescriptions, enabled);
    }

    public boolean isSearchDescriptionsEnabled() {

        return driver.findElement(searchDescriptions)
                .isSelected();
    }

    // =========================================
    // SEARCH RESULTS
    // =========================================

    public int getProductCount() {

        waitForPageReady();

        return wait.until(d ->
                d.findElements(productItems).size());
    }

    public List<String> getProductNames() {

        waitForPageReady();

        return wait.until(d -> {

            List<String> names = new ArrayList<>();

            List<WebElement> products =
                    d.findElements(productNames);

            for (WebElement product : products) {

                names.add(product.getText().trim());
            }

            return names;
        });
    }

    public List<BigDecimal> getProductPrices() {

        waitForPageReady();

        return wait.until(d -> {

            List<BigDecimal> prices =
                    new ArrayList<>();

            List<WebElement> elements =
                    d.findElements(productPrices);

            for (WebElement element : elements) {

                String price = element.getText()
                        .replaceAll("[^0-9.]", "");

                prices.add(new BigDecimal(price));
            }

            return prices;
        });
    }

    public boolean containsProduct(String productName) {

        for (String name : getProductNames()) {

            if (name.equalsIgnoreCase(productName)) {

                return true;
            }
        }

        return false;
    }

    public boolean allProductsMatchKeyword(String keyword) {

        List<String> names = getProductNames();

        if (names.isEmpty()) {

            return false;
        }

        for (String name : names) {

            if (!name.toLowerCase(Locale.ROOT)
                    .contains(keyword.toLowerCase(Locale.ROOT))) {

                return false;
            }
        }

        return true;
    }

    public boolean arePricesWithinRange(
            double min, double max) {

        List<BigDecimal> prices = getProductPrices();

        if (prices.isEmpty()) {

            return false;
        }

        for (BigDecimal price : prices) {

            if (price.compareTo(
                    BigDecimal.valueOf(min)) < 0

                    || price.compareTo(
                    BigDecimal.valueOf(max)) > 0) {

                return false;
            }
        }

        return true;
    }

    // =========================================
    // VALIDATION MESSAGES
    // =========================================

    public String getPageText() {

        waitForPageReady();

        return wait.until(d ->
                d.findElement(By.tagName("body"))
                        .getText());
    }

    public boolean isNoProductsMessageDisplayed() {

        return getPageText().contains(
                "No products were found that matched your criteria.");
    }

    public boolean isMinimumLengthMessageDisplayed() {

        return getPageText().contains(
                "Search term minimum length is 3 characters");
    }

    public boolean hasApplicationError() {

        String text = getPageText()
                .toLowerCase(Locale.ROOT);

        return text.contains("server error")
                || text.contains("runtime error")
                || text.contains("unhandled exception")
                || text.contains("internal server error");
    }

    // =========================================
    // EMPTY SEARCH ALERT
    // =========================================

    public String getAlertMessageAndAccept() {

        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent());

        String message = alert.getText();

        alert.accept();

        return message;
    }

    // =========================================
    // PAGE SYNCHRONIZATION
    // =========================================

    private void waitForPageReady() {

        wait.until(d ->

                "complete".equals(

                        ((JavascriptExecutor) d)
                                .executeScript(
                                        "return document.readyState")
                )
        );
    }

    private void clickAndWaitForResponse(By locator) {

        waitForPageReady();

        WebElement oldBody = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.tagName("body")));

        wait.until(ExpectedConditions
                        .elementToBeClickable(locator))
                .click();

        String response = wait.until(d -> {

            Alert alert =
                    ExpectedConditions.alertIsPresent()
                            .apply(d);

            if (alert != null) {

                return "ALERT";
            }

            Boolean pageChanged =
                    ExpectedConditions.stalenessOf(oldBody)
                            .apply(d);

            if (Boolean.TRUE.equals(pageChanged)) {

                return "PAGE";
            }

            return null;
        });

        if ("PAGE".equals(response)) {

            waitForPageReady();
        }
    }

    // =========================================
    // REUSABLE HELPER METHODS
    // =========================================

    private void enterText(By locator, String value) {

        WebElement element = wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(locator));

        element.clear();

        if (!value.isEmpty()) {

            element.sendKeys(value);
        }
    }

    private void selectOption(By locator, String option) {

        WebElement element = wait.until(
                ExpectedConditions
                        .elementToBeClickable(locator));

        Select select = new Select(element);

        select.selectByVisibleText(option);
    }

    private void setCheckbox(By locator, boolean enabled) {

        WebElement checkbox = wait.until(
                ExpectedConditions
                        .elementToBeClickable(locator));

        if (checkbox.isSelected() != enabled) {

            checkbox.click();
        }
    }

    private boolean isVisible(By locator) {

        return driver.findElements(locator)
                .stream()
                .anyMatch(WebElement::isDisplayed);
    }
}