package com.demowebshop.catalog;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;

import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

public class CatalogPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // =========================================
    // LOCATORS
    // =========================================

    private final By pageTitle =
            By.cssSelector(".page-title h1");

    private final By sortDropdown =
            By.id("products-orderby");

    private final By pageSizeDropdown =
            By.id("products-pagesize");

    private final By viewDropdown =
            By.id("products-viewmode");

    private final By productItems =
            By.cssSelector(".product-item");

    private final By productNames =
            By.cssSelector(".product-item .product-title a");

    private final By productPrices =
            By.cssSelector(".product-item .actual-price");

    private final By productImages =
            By.cssSelector(".product-item .picture img");

    private final By subcategories =
            By.cssSelector(".sub-category-item h2 a");

    private final By priceFilters =
            By.cssSelector(".price-range-filter a");

    private final By removePriceFilter =
            By.cssSelector(".remove-filter a");

    private final By nextPage =
            By.cssSelector(".pager .next-page a");

    private final By previousPage =
            By.cssSelector(".pager .previous-page a");

    private final By currentPage =
            By.cssSelector(".pager .current-page");

    // =========================================
    // CONSTRUCTOR
    // =========================================

    public CatalogPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        this.wait.ignoring(
                StaleElementReferenceException.class);
    }

    // =========================================
    // CATEGORY NAVIGATION
    // =========================================

    public void openCategory(String category) {

        By categoryLink = By.xpath(
                "//ul[contains(@class,'top-menu')]"
                        + "/li/a[normalize-space()='"
                        + category + "']");

        clickAndWait(categoryLink);
    }

    public void openSubcategory(String category) {

        By subcategoryLink = By.xpath(
                "//div[contains(@class,'sub-category-item')]"
                        + "//a[normalize-space()='"
                        + category + "']");

        clickAndWait(subcategoryLink);
    }

    public String getPageTitle() {

        waitForPageReady();

        return wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(pageTitle))
                .getText().trim();
    }

    public List<String> getSubcategories() {

        return getElementTexts(subcategories);
    }

    // =========================================
    // PRODUCT SORTING
    // =========================================

    public void sortBy(String option) {

        selectAndWait(sortDropdown, option);
    }

    public String getSelectedSortOption() {

        return getSelectedOption(sortDropdown);
    }

    public List<String> getProductNames() {

        return getElementTexts(productNames);
    }

    public List<BigDecimal> getProductPrices() {

        waitForPageReady();

        return wait.until(d -> {

            List<BigDecimal> prices =
                    new ArrayList<>();

            for (WebElement element :
                    d.findElements(productPrices)) {

                String price = element.getText()
                        .replaceAll("[^0-9.]", "");

                prices.add(new BigDecimal(price));
            }

            return prices;
        });
    }

    public boolean areNamesAscending() {

        List<String> names = getProductNames();

        if (names.size() < 2) {

            return false;
        }

        for (int i = 0; i < names.size() - 1; i++) {

            if (names.get(i).compareToIgnoreCase(
                    names.get(i + 1)) > 0) {

                return false;
            }
        }

        return true;
    }

    public boolean areNamesDescending() {

        List<String> names = getProductNames();

        if (names.size() < 2) {

            return false;
        }

        for (int i = 0; i < names.size() - 1; i++) {

            if (names.get(i).compareToIgnoreCase(
                    names.get(i + 1)) < 0) {

                return false;
            }
        }

        return true;
    }

    public boolean arePricesAscending() {

        List<BigDecimal> prices = getProductPrices();

        System.out.println(
                "Ascending actual prices: " + prices);

        if (prices.size() < 2) {

            return false;
        }

        for (int i = 0; i < prices.size() - 1; i++) {

            if (prices.get(i).compareTo(
                    prices.get(i + 1)) > 0) {

                return false;
            }
        }

        return true;
    }

    public boolean arePricesDescending() {

        List<BigDecimal> prices = getProductPrices();

        System.out.println(
                "Descending actual prices: " + prices);

        if (prices.size() < 2) {

            return false;
        }

        for (int i = 0; i < prices.size() - 1; i++) {

            if (prices.get(i).compareTo(
                    prices.get(i + 1)) < 0) {

                return false;
            }
        }

        return true;
    }

    // =========================================
    // DISPLAY PER PAGE
    // =========================================

    public void setPageSize(String size) {

        selectAndWait(pageSizeDropdown, size);
    }

    public String getSelectedPageSize() {

        return getSelectedOption(pageSizeDropdown);
    }

    public int getProductCount() {

        waitForPageReady();

        return wait.until(d ->
                d.findElements(productItems).size());
    }

    // =========================================
    // GRID AND LIST VIEW
    // =========================================

    public void setView(String view) {

        selectAndWait(viewDropdown, view);
    }

    public String getSelectedView() {

        return getSelectedOption(viewDropdown);
    }

    public boolean isGridViewDisplayed() {

        return isVisible(
                By.cssSelector(".product-grid"));
    }

    public boolean isListViewDisplayed() {

        return isVisible(
                By.cssSelector(".product-list"));
    }

    // =========================================
    // PRICE FILTERING
    // =========================================

    public List<String> getAvailablePriceFilters() {

        return getElementTexts(priceFilters);
    }

    public void applyPriceFilter(String filter) {

        By filterLink = By.xpath(
                "//div[contains(@class,'price-range-filter')]"
                        + "//a[normalize-space()='"
                        + filter + "']");

        clickAndWait(filterLink);
    }

    public boolean hasRemovePriceFilter() {

        waitForPageReady();

        return !driver.findElements(
                removePriceFilter).isEmpty();
    }

    public void removePriceFilter() {

        clickAndWait(removePriceFilter);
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
    // PAGINATION
    // =========================================

    public boolean hasNextPage() {

        waitForPageReady();

        return !driver.findElements(nextPage).isEmpty();
    }

    public boolean hasPreviousPage() {

        waitForPageReady();

        return !driver.findElements(previousPage).isEmpty();
    }

    public void goToNextPage() {

        clickAndWait(nextPage);
    }

    public void goToPreviousPage() {

        clickAndWait(previousPage);
    }

    public void goToPage(int number) {

        By page = By.xpath(
                "//div[contains(@class,'pager')]"
                        + "//a[normalize-space()='"
                        + number + "']");

        clickAndWait(page);
    }

    public String getCurrentPageNumber() {

        waitForPageReady();

        return wait.until(d -> {

            List<WebElement> pages =
                    d.findElements(currentPage);

            if (pages.isEmpty()) {

                return "1";
            }

            return pages.get(0).getText().trim();
        });
    }

    // =========================================
    // EMPTY CATEGORY VALIDATION
    // =========================================

    public boolean isNoProductsMessageDisplayed() {

        waitForPageReady();

        String text = wait.until(d ->
                d.findElement(By.tagName("body"))
                        .getText());

        return text.contains(
                "No products were found that matched your criteria.");
    }

    // =========================================
    // PRODUCT IMAGES
    // =========================================

    public boolean hasMissingProductImages() {

        waitForPageReady();

        return wait.until(d -> {

            for (WebElement image :
                    d.findElements(productImages)) {

                String src = image.getAttribute("src");

                String alt = image.getAttribute("alt");

                if (src == null || src.isBlank()) {

                    return Boolean.TRUE;
                }

                if (src.toLowerCase()
                        .contains("default-image")

                        || src.toLowerCase()
                        .contains("no-image")

                        || (alt != null
                        && alt.toLowerCase()
                        .contains("no image available"))) {

                    return Boolean.TRUE;
                }
            }

            return Boolean.FALSE;
        }) == Boolean.TRUE;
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

    private void clickAndWait(By locator) {

        waitForPageReady();

        WebElement oldBody = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.tagName("body")));

        wait.until(ExpectedConditions
                        .elementToBeClickable(locator))
                .click();

        wait.until(
                ExpectedConditions.stalenessOf(oldBody));

        waitForPageReady();
    }

    private void selectAndWait(By locator, String value) {

        waitForPageReady();

        WebElement dropdown = wait.until(
                ExpectedConditions
                        .elementToBeClickable(locator));

        Select select = new Select(dropdown);

        String selectedValue =
                select.getFirstSelectedOption()
                        .getText().trim();

        if (!selectedValue.equals(value)) {

            WebElement oldBody = driver.findElement(
                    By.tagName("body"));

            select.selectByVisibleText(value);

            wait.until(
                    ExpectedConditions.stalenessOf(oldBody));

            waitForPageReady();
        }

        wait.until(d ->

                new Select(d.findElement(locator))
                        .getFirstSelectedOption()
                        .getText().trim()
                        .equals(value)
        );
    }

    // =========================================
    // REUSABLE HELPER METHODS
    // =========================================

    private String getSelectedOption(By locator) {

        waitForPageReady();

        return wait.until(d ->

                new Select(d.findElement(locator))
                        .getFirstSelectedOption()
                        .getText().trim());
    }

    private List<String> getElementTexts(By locator) {

        waitForPageReady();

        return wait.until(d -> {

            List<String> values = new ArrayList<>();

            for (WebElement element :
                    d.findElements(locator)) {

                values.add(element.getText().trim());
            }

            return values;
        });
    }

    private boolean isVisible(By locator) {

        waitForPageReady();

        List<WebElement> elements =
                driver.findElements(locator);

        for (WebElement element : elements) {

            if (element.isDisplayed()) {

                return true;
            }
        }

        return false;
    }
}