package com.demowebshop.account;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.demowebshop.common.BasePage;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private final By computersMenuLocator = By.xpath("//ul[@class='top-menu']//a[normalize-space()='Computers']");
    private final By notebooksOptionLocator = By.xpath("//ul[@class='sublist firstLevel active']//a[normalize-space()='Notebooks']");


    // Methods

    public void openComputersMenu(){
        hover(computersMenuLocator);
    }

    public void selectNotebooksOption(){
        myClick(notebooksOptionLocator);
    }


}
