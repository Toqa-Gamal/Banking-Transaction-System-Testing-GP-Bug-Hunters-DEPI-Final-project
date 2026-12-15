package com.demowebshop.search;

import com.demowebshop.common.BaseTest;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.List;

public class SearchTest extends BaseTest {

    private SearchPage searchPage;

    @BeforeMethod
    public void initializePage() {
        searchPage = new SearchPage(driver);
    }

    // =========================================
    // A. BASIC SEARCH
    // =========================================

    @Test(priority = 1, description = "TC-FUN-05-01")
    public void TC_FUN_05_01_ValidProductName() {

        searchPage.searchFromHeader("Health Book");

        Assert.assertTrue(
                searchPage.containsProduct("Health Book"),
                "Expected product was not found");
    }

    @Test(priority = 2, description = "TC-FUN-05-02")
    public void TC_FUN_05_02_PartialProductName() {

        searchPage.searchFromHeader("book");

        Assert.assertTrue(
                searchPage.getProductCount() > 0,
                "No matching products found");

        Assert.assertTrue(
                searchPage.allProductsMatchKeyword("book"),
                "Unrelated products are displayed");
    }

    @Test(priority = 3, description = "TC-FUN-05-03")
    public void TC_FUN_05_03_NonexistentProduct() {

        searchPage.searchFromHeader("xyznonexistent123");

        Assert.assertEquals(
                searchPage.getProductCount(), 0);

        Assert.assertTrue(
                searchPage.isNoProductsMessageDisplayed(),
                "Expected no-products message is missing");
    }

    @Test(priority = 4, description = "TC-FUN-05-04")
    public void TC_FUN_05_04_EmptySearch() {

        searchPage.enterHeaderKeyword("");

        searchPage.clickHeaderSearch();

        String alertMessage =
                searchPage.getAlertMessageAndAccept();

        Assert.assertTrue(
                alertMessage.toLowerCase()
                        .contains("please enter some search keyword"),
                "Expected empty-search validation is missing");
    }

    // =========================================
    // B. MINIMUM SEARCH LENGTH
    // =========================================

    @Test(priority = 5, description = "TC-FUN-05-05")
    public void TC_FUN_05_05_OneCharacter() {

        verifyInvalidSearchLength("b");
    }

    @Test(priority = 6, description = "TC-FUN-05-06")
    public void TC_FUN_05_06_TwoCharacters() {

        verifyInvalidSearchLength("bo");
    }

    @Test(priority = 7, description = "TC-FUN-05-07")
    public void TC_FUN_05_07_ThreeCharacters() {

        verifyValidSearchLength("boo");
    }

    @Test(priority = 8, description = "TC-FUN-05-08")
    public void TC_FUN_05_08_FourCharacters() {

        verifyValidSearchLength("book");
    }

    // =========================================
    // C. CASE INSENSITIVITY
    // =========================================

    @Test(priority = 9, description = "TC-FUN-05-09")
    public void TC_FUN_05_09_CaseInsensitiveSearch() {

        searchPage.searchFromHeader("book");

        List<String> lowercaseResults =
                searchPage.getProductNames();

        Assert.assertFalse(
                lowercaseResults.isEmpty(),
                "Reference search returned no products");

        searchPage.searchFromHeader("BOOK");

        List<String> uppercaseResults =
                searchPage.getProductNames();

        searchPage.searchFromHeader("BoOk");

        List<String> mixedCaseResults =
                searchPage.getProductNames();

        Assert.assertEquals(
                new HashSet<>(uppercaseResults),
                new HashSet<>(lowercaseResults),
                "Uppercase search returned different results");

        Assert.assertEquals(
                new HashSet<>(mixedCaseResults),
                new HashSet<>(lowercaseResults),
                "Mixed-case search returned different results");
    }

    // =========================================
    // D. ADVANCED SEARCH
    // =========================================

    @Test(priority = 10, description = "TC-FUN-05-010")
    public void TC_FUN_05_010_AdvancedSearchOptions() {

        openAdvancedSearch();

        Assert.assertTrue(
                searchPage.isAdvancedSearchEnabled(),
                "Advanced Search is not enabled");

        Assert.assertTrue(
                searchPage.areAdvancedOptionsDisplayed(),
                "Required Advanced Search options are missing");

        searchPage.selectCategory("Books");

        searchPage.setSearchSubcategories(true);

        Assert.assertTrue(
                searchPage.isSearchSubcategoriesEnabled(),
                "Subcategory search option is unavailable");
    }

    @Test(priority = 11, description = "TC-FUN-05-011")
    public void TC_FUN_05_011_AdvancedKeyword() {

        openAdvancedSearch();

        searchPage.enterKeyword("book");

        searchPage.clickSearch();

        Assert.assertTrue(
                searchPage.getProductCount() > 0,
                "No matching products found");

        Assert.assertTrue(
                searchPage.allProductsMatchKeyword("book"),
                "Unrelated products are displayed");
    }

    @Test(priority = 12, description = "TC-FUN-05-012")
    public void TC_FUN_05_012_SearchByCategory() {

        List<String> books =
                getCategoryProducts("books");

        openAdvancedSearch();

        searchPage.enterKeyword("Health Book");

        searchPage.selectCategory("Books");

        searchPage.clickSearch();

        Assert.assertTrue(
                searchPage.containsProduct("Health Book"),
                "Expected product was not found");

        Assert.assertTrue(
                books.containsAll(
                        searchPage.getProductNames()),
                "Products outside Books are displayed");
    }

    @Test(priority = 13, description = "TC-FUN-05-013")
    public void TC_FUN_05_013_UnrelatedCategory() {

        openAdvancedSearch();

        searchPage.enterKeyword("Health Book");

        searchPage.selectCategory("Electronics");

        searchPage.clickSearch();

        Assert.assertEquals(
                searchPage.getProductCount(), 0,
                "Products from an unrelated category are displayed");

        Assert.assertTrue(
                searchPage.isNoProductsMessageDisplayed());
    }

    @Test(priority = 14, description = "TC-FUN-05-014")
    public void TC_FUN_05_014_SubcategoriesEnabled() {

        openAdvancedSearch();

        searchPage.enterKeyword("Laptop");

        searchPage.selectCategory("Computers");

        searchPage.setSearchSubcategories(true);

        searchPage.clickSearch();

        Assert.assertTrue(
                searchPage.containsProduct("14.1-inch Laptop"),
                "Expected subcategory product was not found");
    }

    @Test(priority = 15, description = "TC-FUN-05-015")
    public void TC_FUN_05_015_SubcategoriesDisabled() {

        openAdvancedSearch();

        searchPage.enterKeyword("Laptop");

        searchPage.selectCategory("Computers");

        searchPage.setSearchSubcategories(false);

        searchPage.clickSearch();

        Assert.assertFalse(
                searchPage.containsProduct("14.1-inch Laptop"),
                "A subcategory product is incorrectly displayed");
    }

    @Test(priority = 16, description = "TC-FUN-05-016")
    public void TC_FUN_05_016_SearchByManufacturer() {

        driver.get(BASE_URL + "tricentis");

        List<String> manufacturerProducts =
                searchPage.getProductNames();

        openAdvancedSearch();

        Assert.assertTrue(
                searchPage.getManufacturers()
                        .contains("Tricentis"),
                "Manufacturer option is missing");

        if (manufacturerProducts.isEmpty()) {

            searchPage.enterKeyword("camera");

            searchPage.selectManufacturer("Tricentis");

            searchPage.clickSearch();

            Assert.assertFalse(
                    searchPage.hasApplicationError(),
                    "Manufacturer search caused an application error");

            throw new SkipException(
                    "No confirmed product-to-manufacturer "
                            + "test data is available");
        }

        String productName =
                manufacturerProducts.get(0);

        searchPage.enterKeyword(productName);

        searchPage.selectManufacturer("Tricentis");

        searchPage.clickSearch();

        Assert.assertTrue(
                searchPage.containsProduct(productName),
                "Expected manufacturer product is missing");

        Assert.assertTrue(
                manufacturerProducts.containsAll(
                        searchPage.getProductNames()),
                "Products from another manufacturer are displayed");
    }

    // =========================================
    // E. PRICE RANGE
    // =========================================

    @Test(priority = 17, description = "TC-FUN-05-017")
    public void TC_FUN_05_017_ValidPriceRange() {

        openAdvancedSearch();

        searchPage.enterKeyword("Health Book");

        searchPage.setPriceRange("10", "100");

        searchPage.clickSearch();

        Assert.assertTrue(
                searchPage.containsProduct("Health Book"),
                "Expected product is missing");

        Assert.assertTrue(
                searchPage.arePricesWithinRange(10, 100),
                "Products outside the price range are displayed");
    }

    @Test(priority = 18, description = "TC-FUN-05-018")
    public void TC_FUN_05_018_InvalidPriceRange() {

        openAdvancedSearch();

        searchPage.enterKeyword("Health Book");

        searchPage.setPriceRange("100", "10");

        searchPage.clickSearch();

        Assert.assertFalse(
                searchPage.hasApplicationError(),
                "Invalid price range caused an application error");

        Assert.assertTrue(
                searchPage.getProductCount() == 0
                        || hasPriceValidation(),
                "Invalid price range was not handled correctly");
    }

    @Test(priority = 19, description = "TC-FUN-05-019")
    public void TC_FUN_05_019_EqualPriceRange() {

        searchPage.searchFromHeader("Health Book");

        Assert.assertTrue(
                searchPage.containsProduct("Health Book"),
                "Reference product is unavailable");

        List<java.math.BigDecimal> prices =
                searchPage.getProductPrices();

        if (prices.size() != 1) {

            throw new SkipException(
                    "A single reference product price is required");
        }

        String price =
                prices.get(0).toPlainString();

        openAdvancedSearch();

        searchPage.enterKeyword("Health Book");

        searchPage.setPriceRange(price, price);

        searchPage.clickSearch();

        Assert.assertTrue(
                searchPage.containsProduct("Health Book"),
                "Product with the exact specified price is missing");

        double expectedPrice =
                Double.parseDouble(price);

        Assert.assertTrue(
                searchPage.arePricesWithinRange(
                        expectedPrice, expectedPrice),
                "Products with different prices are displayed");
    }

    @Test(priority = 20, description = "TC-FUN-05-020")
    public void TC_FUN_05_020_NonnumericPriceValues() {

        openAdvancedSearch();

        searchPage.enterKeyword("Health Book");

        searchPage.setPriceRange("abc", "xyz");

        String fromValue =
                searchPage.getPriceFromValue();

        String toValue =
                searchPage.getPriceToValue();

        boolean invalidInputPrevented =
                !fromValue.matches(".*[a-zA-Z].*")
                        && !toValue.matches(".*[a-zA-Z].*");

        if (invalidInputPrevented) {

            Assert.assertTrue(true,
                    "Nonnumeric input was prevented");

            return;
        }

        searchPage.clickSearch();

        Assert.assertFalse(
                searchPage.hasApplicationError(),
                "Invalid input caused an application error");

        Assert.assertTrue(
                hasPriceValidation(),
                "Nonnumeric price values were accepted "
                        + "without validation");
    }

    @Test(priority = 21, description = "TC-FUN-05-021")
    public void TC_FUN_05_021_NegativePriceValues() {

        openAdvancedSearch();

        searchPage.enterKeyword("Health Book");

        searchPage.setPriceRange("-100", "-10");

        boolean negativeInputPrevented =
                !searchPage.getPriceFromValue().contains("-")
                        && !searchPage.getPriceToValue().contains("-");

        if (negativeInputPrevented) {

            return;
        }

        searchPage.clickSearch();

        Assert.assertFalse(
                searchPage.hasApplicationError(),
                "Negative prices caused an application error");

        Assert.assertTrue(
                searchPage.getProductCount() == 0
                        || hasPriceValidation(),
                "Negative price range was not handled correctly");
    }

    // =========================================
    // F. PRODUCT DESCRIPTION SEARCH
    // =========================================

    @Test(priority = 22, description = "TC-FUN-05-022")
    public void TC_FUN_05_022_DescriptionSearchEnabled() {

        openAdvancedSearch();

        searchPage.enterKeyword("insights");

        searchPage.setSearchDescriptions(true);

        searchPage.clickSearch();

        Assert.assertTrue(
                searchPage.containsProduct("Health Book"),
                "Product containing the description keyword "
                        + "was not found");
    }

    @Test(priority = 23, description = "TC-FUN-05-023")
    public void TC_FUN_05_023_DescriptionSearchDisabled() {

        openAdvancedSearch();

        searchPage.enterKeyword("insights");

        searchPage.setSearchDescriptions(false);

        searchPage.clickSearch();

        Assert.assertFalse(
                searchPage.containsProduct("Health Book"),
                "Product was found using a description-only "
                        + "keyword while description search was disabled");
    }

    // =========================================
    // G. COMBINED FILTERS AND ERROR GUESSING
    // =========================================

    @Test(priority = 24, description = "TC-FUN-05-024")
    public void TC_FUN_05_024_MultipleSearchCriteria() {

        List<String> books =
                getCategoryProducts("books");

        openAdvancedSearch();

        searchPage.enterKeyword("Health Book");

        searchPage.selectCategory("Books");

        searchPage.setPriceRange("5", "25");

        searchPage.clickSearch();

        Assert.assertTrue(
                searchPage.containsProduct("Health Book"),
                "Expected product was not found");

        Assert.assertTrue(
                searchPage.allProductsMatchKeyword("Health Book"),
                "Unrelated products are displayed");

        Assert.assertTrue(
                books.containsAll(
                        searchPage.getProductNames()),
                "Products outside Books are displayed");

        Assert.assertTrue(
                searchPage.arePricesWithinRange(5, 25),
                "Products outside the price range are displayed");
    }

    @Test(priority = 25, description = "TC-FUN-05-025")
    public void TC_FUN_05_025_WhitespaceSearch() {

        searchPage.enterHeaderKeyword("   ");

        searchPage.clickHeaderSearch();

        if (acceptAlertIfPresent()) {

            return;
        }

        Assert.assertFalse(
                searchPage.hasApplicationError());

        Assert.assertTrue(
                searchPage.isMinimumLengthMessageDisplayed()
                        || searchPage.isNoProductsMessageDisplayed(),
                "Whitespace-only search was not handled correctly");
    }

    @Test(priority = 26, description = "TC-FUN-05-026")
    public void TC_FUN_05_026_SpecialCharacters() {

        searchPage.searchFromHeader("@#$%");

        if (acceptAlertIfPresent()) {

            return;
        }

        Assert.assertFalse(
                searchPage.hasApplicationError(),
                "Special characters caused an application error");

        Assert.assertTrue(
                searchPage.isNoProductsMessageDisplayed()
                        || searchPage.isMinimumLengthMessageDisplayed()
                        || searchPage.allProductsMatchKeyword("@#$%"),
                "Unexpected search response");
    }

    @Test(priority = 27, description = "TC-FUN-05-027")
    public void TC_FUN_05_027_NumericSearch() {

        searchPage.searchFromHeader("12345");

        Assert.assertFalse(
                searchPage.hasApplicationError(),
                "Numeric search caused an application error");

        Assert.assertTrue(
                searchPage.isNoProductsMessageDisplayed()
                        || searchPage.allProductsMatchKeyword("12345"),
                "Numeric search returned an unexpected response");
    }

    @Test(priority = 28, description = "TC-FUN-05-028")
    public void TC_FUN_05_028_ConsecutiveSearches() {

        searchPage.searchFromHeader("Health Book");

        Assert.assertTrue(
                searchPage.containsProduct("Health Book"),
                "First search did not return the expected product");

        searchPage.searchFromHeader("Laptop");

        Assert.assertTrue(
                searchPage.containsProduct("14.1-inch Laptop"),
                "Second search did not return the expected product");

        Assert.assertFalse(
                searchPage.containsProduct("Health Book"),
                "Results from the previous search were retained");
    }

    // =========================================
    // REUSABLE HELPER METHODS
    // =========================================

    private void openAdvancedSearch() {

        searchPage.openSearchPage();

        searchPage.enableAdvancedSearch();
    }

    private void verifyInvalidSearchLength(String keyword) {

        searchPage.searchFromHeader(keyword);

        Assert.assertTrue(
                searchPage.isMinimumLengthMessageDisplayed(),
                "Minimum search length validation is missing");

        Assert.assertEquals(
                searchPage.getProductCount(), 0);
    }

    private void verifyValidSearchLength(String keyword) {

        searchPage.searchFromHeader(keyword);

        Assert.assertFalse(
                searchPage.isMinimumLengthMessageDisplayed(),
                "Valid search length was incorrectly rejected");

        Assert.assertFalse(
                searchPage.hasApplicationError());

        Assert.assertTrue(
                searchPage.getProductCount() > 0
                        || searchPage.isNoProductsMessageDisplayed(),
                "No valid search response was displayed");
    }

    private List<String> getCategoryProducts(String category) {

        driver.get(BASE_URL + category);

        List<String> products =
                searchPage.getProductNames();

        if (products.isEmpty()) {

            throw new SkipException(
                    "Reference category products are unavailable");
        }

        return products;
    }

    private boolean hasPriceValidation() {

        String text =
                searchPage.getPageText().toLowerCase();

        return text.contains("invalid price")
                || text.contains("invalid value")
                || text.contains("valid number")
                || text.contains("must be a number")
                || text.contains("numeric value")
                || text.contains("price range is invalid");
    }

    private boolean acceptAlertIfPresent() {

        try {

            org.openqa.selenium.Alert alert =
                    driver.switchTo().alert();

            String message = alert.getText();

            alert.accept();

            Assert.assertFalse(
                    message.isBlank(),
                    "Validation alert is empty");

            return true;

        } catch (org.openqa.selenium.NoAlertPresentException e) {

            return false;
        }
    }
}