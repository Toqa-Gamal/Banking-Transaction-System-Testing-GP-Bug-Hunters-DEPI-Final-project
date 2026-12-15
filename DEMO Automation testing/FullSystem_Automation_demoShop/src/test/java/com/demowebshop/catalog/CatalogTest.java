package com.demowebshop.catalog;

import com.demowebshop.common.BaseTest;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class CatalogTest extends BaseTest {

    private CatalogPage catalog;

    @BeforeMethod
    public void initializePage() {
        catalog = new CatalogPage(driver);
    }

    // =========================================
    // A. CATEGORY NAVIGATION
    // =========================================

    @Test(priority = 1, description = "TC-FUN-04-01")
    public void TC_FUN_04_01_Books() {
        verifyCategory("Books");
    }

    @Test(priority = 2, description = "TC-FUN-04-02")
    public void TC_FUN_04_02_Computers() {

        catalog.openCategory("Computers");

        Assert.assertEquals(
                catalog.getPageTitle(), "Computers");

        List<String> categories =
                catalog.getSubcategories();

        Assert.assertTrue(
                categories.containsAll(
                        List.of("Desktops",
                                "Notebooks",
                                "Accessories")),
                "Required subcategories are missing");
    }

    @Test(priority = 3, description = "TC-FUN-04-03")
    public void TC_FUN_04_03_Desktops() {
        verifySubcategory("Desktops");
    }

    @Test(priority = 4, description = "TC-FUN-04-04")
    public void TC_FUN_04_04_Notebooks() {
        verifySubcategory("Notebooks");
    }

    @Test(priority = 5, description = "TC-FUN-04-05")
    public void TC_FUN_04_05_Accessories() {
        verifySubcategory("Accessories");
    }

    @Test(priority = 6, description = "TC-FUN-04-06")
    public void TC_FUN_04_06_Electronics() {

        catalog.openCategory("Electronics");

        Assert.assertEquals(
                catalog.getPageTitle(), "Electronics");

        Assert.assertTrue(
                catalog.getProductCount() > 0
                        || !catalog.getSubcategories().isEmpty(),
                "No products or subcategories displayed");
    }

    @Test(priority = 7, description = "TC-FUN-04-07")
    public void TC_FUN_04_07_ApparelAndShoes() {
        verifyCategory("Apparel & Shoes");
    }

    @Test(priority = 8, description = "TC-FUN-04-08")
    public void TC_FUN_04_08_DigitalDownloads() {
        verifyCategory("Digital downloads");
    }

    @Test(priority = 9, description = "TC-FUN-04-09")
    public void TC_FUN_04_09_Jewelry() {
        verifyCategory("Jewelry");
    }

    @Test(priority = 10, description = "TC-FUN-04-010")
    public void TC_FUN_04_010_GiftCards() {
        verifyCategory("Gift Cards");
    }

    // =========================================
    // B. PRODUCT SORTING
    // =========================================

    @Test(priority = 11, description = "TC-FUN-04-011")
    public void TC_FUN_04_011_DefaultSorting() {

        catalog.openCategory("Books");

        Assert.assertEquals(
                catalog.getSelectedSortOption(),
                "Position",
                "Default sorting option is incorrect");
    }

    @Test(priority = 12, description = "TC-FUN-04-012")
    public void TC_FUN_04_012_NameAscending() {

        catalog.openCategory("Books");

        catalog.sortBy("Name: A to Z");

        Assert.assertTrue(
                catalog.areNamesAscending(),
                "Product names are not sorted A to Z");
    }

    @Test(priority = 13, description = "TC-FUN-04-013")
    public void TC_FUN_04_013_NameDescending() {

        catalog.openCategory("Books");

        catalog.sortBy("Name: Z to A");

        Assert.assertTrue(
                catalog.areNamesDescending(),
                "Product names are not sorted Z to A");
    }

    @Test(priority = 14, description = "TC-FUN-04-014")
    public void TC_FUN_04_014_PriceLowToHigh() {

        catalog.openCategory("Jewelry");

        catalog.setView("Grid");

        catalog.setPageSize("8");

        catalog.sortBy("Price: Low to High");

        Assert.assertTrue(
                catalog.arePricesAscending(),
                "Prices are not in ascending order: "
                        + catalog.getProductPrices());
    }

    @Test(priority = 15, description = "TC-FUN-04-015")
    public void TC_FUN_04_015_PriceHighToLow() {

        catalog.openCategory("Jewelry");

        catalog.setView("List");

        catalog.setPageSize("8");

        catalog.sortBy("Price: High to Low");

        Assert.assertTrue(
                catalog.arePricesDescending(),
                "Prices are not in descending order: "
                        + catalog.getProductPrices());
    }

    @Test(priority = 16, description = "TC-FUN-04-016")
    public void TC_FUN_04_016_CreatedOn() {

        catalog.openCategory("Books");

        catalog.sortBy("Created on");

        Assert.assertEquals(
                catalog.getSelectedSortOption(),
                "Created on");

        Assert.assertTrue(
                catalog.getProductCount() > 0,
                "Products are not displayed");

        throw new SkipException(
                "Product creation dates are unavailable. "
                        + "Actual chronological order cannot be verified.");
    }

    // =========================================
    // C. DISPLAY PER PAGE
    // =========================================

    @Test(priority = 17, description = "TC-FUN-04-017")
    public void TC_FUN_04_017_DisplayFourProducts() {
        verifyPageSize(4);
    }

    @Test(priority = 18, description = "TC-FUN-04-018")
    public void TC_FUN_04_018_DisplayEightProducts() {
        verifyPageSize(8);
    }

    @Test(priority = 19, description = "TC-FUN-04-019")
    public void TC_FUN_04_019_DisplayTwelveProducts() {
        verifyPageSize(12);
    }

    @Test(priority = 20, description = "TC-FUN-04-020")
    public void TC_FUN_04_020_FewerAvailableProducts() {

        catalog.openCategory("Books");

        catalog.setPageSize("4");

        List<String> expectedProducts =
                collectAllProductNames();

        if (expectedProducts.size() >= 12
                || expectedProducts.isEmpty()) {

            throw new SkipException(
                    "Category does not contain between "
                            + "1 and 11 products");
        }

        driver.get(BASE_URL);

        catalog.openCategory("Books");

        catalog.setPageSize("12");

        List<String> actualProducts =
                catalog.getProductNames();

        Assert.assertEquals(
                actualProducts.size(),
                expectedProducts.size(),
                "Incorrect number of products displayed");

        Assert.assertEquals(
                new HashSet<>(actualProducts),
                new HashSet<>(expectedProducts),
                "Available products are missing or incorrect");

        Assert.assertEquals(
                new HashSet<>(actualProducts).size(),
                actualProducts.size(),
                "Duplicate products are displayed");

        Assert.assertFalse(
                catalog.hasNextPage(),
                "Unnecessary pagination is displayed");
    }

    // =========================================
    // D. GRID AND LIST VIEW
    // =========================================

    @Test(priority = 21, description = "TC-FUN-04-021")
    public void TC_FUN_04_021_GridView() {

        catalog.openCategory("Books");

        catalog.setView("Grid");

        Assert.assertTrue(
                catalog.isGridViewDisplayed(),
                "Grid layout is not displayed");
    }

    @Test(priority = 22, description = "TC-FUN-04-022")
    public void TC_FUN_04_022_ListView() {

        catalog.openCategory("Books");

        catalog.setView("List");

        Assert.assertTrue(
                catalog.isListViewDisplayed(),
                "List layout is not displayed");
    }

    @Test(priority = 23, description = "TC-FUN-04-023")
    public void TC_FUN_04_023_ViewConsistency() {

        catalog.openCategory("Books");

        catalog.setView("Grid");

        List<String> gridNames =
                catalog.getProductNames();

        List<BigDecimal> gridPrices =
                catalog.getProductPrices();

        Assert.assertFalse(
                gridNames.isEmpty(),
                "No products available");

        catalog.setView("List");

        Assert.assertTrue(
                catalog.isListViewDisplayed());

        Assert.assertEquals(
                catalog.getProductNames(),
                gridNames,
                "Product names changed in List View");

        Assert.assertEquals(
                catalog.getProductPrices(),
                gridPrices,
                "Product prices changed in List View");

        catalog.setView("Grid");

        Assert.assertTrue(
                catalog.isGridViewDisplayed());

        Assert.assertEquals(
                catalog.getProductNames(),
                gridNames);

        Assert.assertEquals(
                catalog.getProductPrices(),
                gridPrices);
    }

    // =========================================
    // E. PRICE FILTERING
    // =========================================

    @Test(priority = 24, description = "TC-FUN-04-024")
    public void TC_FUN_04_024_PriceFilter() {

        catalog.openCategory("Jewelry");

        String filter = getFirstAvailableFilter();

        double[] range = getPriceRange(filter);

        catalog.applyPriceFilter(filter);

        Assert.assertTrue(
                catalog.arePricesWithinRange(
                        range[0], range[1]),
                "Products do not match the selected price range");
    }

    @Test(priority = 25, description = "TC-FUN-04-025")
    public void TC_FUN_04_025_RemovePriceFilter() {

        catalog.openCategory("Jewelry");

        catalog.setPageSize("12");

        List<String> originalProducts =
                catalog.getProductNames();

        Assert.assertFalse(originalProducts.isEmpty());

        String filter = getFirstAvailableFilter();

        catalog.applyPriceFilter(filter);

        Assert.assertTrue(
                catalog.hasRemovePriceFilter(),
                "Remove filter option is missing");

        catalog.removePriceFilter();

        Assert.assertFalse(
                catalog.hasRemovePriceFilter(),
                "Price filter is still applied");

        Assert.assertEquals(
                new HashSet<>(catalog.getProductNames()),
                new HashSet<>(originalProducts),
                "Original product list was not restored");
    }

    @Test(priority = 26, description = "TC-FUN-04-026")
    public void TC_FUN_04_026_SortingFilteredProducts() {

        catalog.openCategory("Jewelry");

        String selectedFilter = null;

        double[] range = null;

        List<String> filters =
                catalog.getAvailablePriceFilters();

        for (String filter : filters) {

            driver.get(BASE_URL);

            catalog.openCategory("Jewelry");

            double[] currentRange = getPriceRange(filter);

            catalog.applyPriceFilter(filter);

            if (catalog.getProductCount() >= 2) {

                selectedFilter = filter;

                range = currentRange;

                break;
            }
        }

        if (selectedFilter == null) {

            throw new SkipException(
                    "No price filter contains at least two products");
        }

        catalog.sortBy("Price: Low to High");

        Assert.assertTrue(
                catalog.arePricesWithinRange(
                        range[0], range[1]),
                "Price filter was not preserved");

        Assert.assertTrue(
                catalog.arePricesAscending(),
                "Filtered products are not sorted correctly");
    }

    // =========================================
    // F. PAGINATION AND EMPTY RESULTS
    // =========================================

    @Test(priority = 27, description = "TC-FUN-04-027")
    public void TC_FUN_04_027_NextPage() {

        openPaginatedCategory();

        List<String> firstPage =
                catalog.getProductNames();

        catalog.goToNextPage();

        Assert.assertEquals(
                catalog.getCurrentPageNumber(),
                "2",
                "Second page is not active");

        List<String> secondPage =
                catalog.getProductNames();

        Assert.assertFalse(
                secondPage.isEmpty(),
                "Second page contains no products");

        Assert.assertTrue(
                java.util.Collections.disjoint(
                        firstPage, secondPage),
                "Products are duplicated across pages");
    }

    @Test(priority = 28, description = "TC-FUN-04-028")
    public void TC_FUN_04_028_PreviousPage() {

        openPaginatedCategory();

        List<String> firstPage =
                catalog.getProductNames();

        catalog.goToNextPage();

        if (catalog.hasPreviousPage()) {

            catalog.goToPreviousPage();

        } else {

            catalog.goToPage(1);
        }

        Assert.assertEquals(
                catalog.getCurrentPageNumber(),
                "1",
                "First page is not active");

        Assert.assertEquals(
                catalog.getProductNames(),
                firstPage,
                "Original first-page products were not restored");
    }

    @Test(priority = 29, description = "TC-FUN-04-029")
    public void TC_FUN_04_029_SortingAcrossPages() {

        openPaginatedCategory();

        catalog.sortBy("Price: Low to High");

        List<BigDecimal> firstPagePrices =
                catalog.getProductPrices();

        Assert.assertTrue(
                catalog.arePricesAscending(),
                "First page is incorrectly sorted");

        Assert.assertTrue(
                catalog.hasNextPage(),
                "Next page is unavailable");

        catalog.goToNextPage();

        List<BigDecimal> secondPagePrices =
                catalog.getProductPrices();

        Assert.assertFalse(
                secondPagePrices.isEmpty(),
                "Second page contains no product prices");

        Assert.assertEquals(
                catalog.getSelectedSortOption(),
                "Price: Low to High",
                "Sorting option was not preserved");

        if (secondPagePrices.size() > 1) {

            Assert.assertTrue(
                    catalog.arePricesAscending(),
                    "Second page is incorrectly sorted");
        }

        BigDecimal lastPrice =
                firstPagePrices.get(
                        firstPagePrices.size() - 1);

        BigDecimal firstPrice =
                secondPagePrices.get(0);

        Assert.assertTrue(
                lastPrice.compareTo(firstPrice) <= 0,
                "Incorrect price order across pages");
    }

    @Test(priority = 30, description = "TC-FUN-04-030")
    public void TC_FUN_04_030_EmptyCategory() {

        catalog.openCategory("Computers");

        catalog.openSubcategory("Accessories");

        Assert.assertEquals(
                catalog.getPageTitle(),
                "Accessories",
                "Incorrect category page displayed");

        Assert.assertTrue(
                catalog.getProductCount() > 0,
                "Reference category contains no products");

        String filter = "Under 100.00";

        if (!catalog.getAvailablePriceFilters()
                .contains(filter)) {

            throw new SkipException(
                    "Required price filter is unavailable");
        }

        catalog.applyPriceFilter(filter);

        Assert.assertTrue(
                catalog.hasRemovePriceFilter(),
                "Price filter was not applied");

        if (catalog.getProductCount() != 0) {

            throw new SkipException(
                    "The selected filter no longer returns zero products");
        }

        Assert.assertTrue(
                catalog.isNoProductsMessageDisplayed(),
                "BUG-03: No products are displayed, "
                        + "but the expected no-products message is missing");
    }

    // =========================================
    // REUSABLE HELPER METHODS
    // =========================================

    private void verifyCategory(String category) {

        catalog.openCategory(category);

        Assert.assertTrue(
                catalog.getPageTitle()
                        .equalsIgnoreCase(category),
                "Incorrect category page displayed");

        Assert.assertTrue(
                catalog.getProductCount() > 0,
                "No products displayed in " + category);
    }

    private void verifySubcategory(String subcategory) {

        catalog.openCategory("Computers");

        catalog.openSubcategory(subcategory);

        Assert.assertTrue(
                catalog.getPageTitle()
                        .equalsIgnoreCase(subcategory),
                "Incorrect subcategory displayed");

        Assert.assertTrue(
                catalog.getProductCount() > 0,
                "No products displayed in " + subcategory);
    }

    private void verifyPageSize(int size) {

        catalog.openCategory("Apparel & Shoes");

        catalog.setPageSize("4");

        List<String> allProducts =
                collectAllProductNames();

        if (allProducts.size() < size) {

            throw new SkipException(
                    "Insufficient products to verify page size "
                            + size);
        }

        driver.get(BASE_URL);

        catalog.openCategory("Apparel & Shoes");

        catalog.setPageSize(String.valueOf(size));

        Assert.assertEquals(
                catalog.getSelectedPageSize(),
                String.valueOf(size),
                "Incorrect selected page size");

        Assert.assertEquals(
                catalog.getProductCount(),
                size,
                "Incorrect number of products displayed");
    }

    private void openPaginatedCategory() {

        catalog.openCategory("Apparel & Shoes");

        catalog.setPageSize("4");

        if (!catalog.hasNextPage()) {

            throw new SkipException(
                    "Category has insufficient products for pagination");
        }
    }

    private List<String> collectAllProductNames() {

        List<String> products =
                new ArrayList<>(catalog.getProductNames());

        int pageCount = 1;

        while (catalog.hasNextPage()) {

            if (pageCount >= 30) {

                throw new SkipException(
                        "Pagination exceeded the supported test limit");
            }

            catalog.goToNextPage();

            products.addAll(catalog.getProductNames());

            pageCount++;
        }

        return products;
    }

    private String getFirstAvailableFilter() {

        List<String> filters =
                catalog.getAvailablePriceFilters();

        for (String filter : filters) {

            if (filter.matches(".*\\d.*")) {

                return filter;
            }
        }

        throw new SkipException(
                "No price range filters available");
    }

    private double[] getPriceRange(String filter) {

        String normalized =
                filter.toLowerCase().replace(",", "");

        java.util.regex.Matcher matcher =
                java.util.regex.Pattern
                        .compile("\\d+(\\.\\d+)?")
                        .matcher(normalized);

        List<Double> values = new ArrayList<>();

        while (matcher.find()) {

            values.add(
                    Double.parseDouble(matcher.group()));
        }

        if (values.size() >= 2) {

            return new double[]{
                    values.get(0), values.get(1)};
        }

        if (values.size() == 1) {

            if (normalized.contains("under")) {

                return new double[]{
                        0, values.get(0)};
            }

            if (normalized.contains("over")) {

                return new double[]{
                        values.get(0), Double.MAX_VALUE};
            }
        }

        throw new SkipException(
                "Unsupported price range format: " + filter);
    }
}