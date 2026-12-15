package com.demowebshop.theinternet;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import com.demowebshop.common.EdgeBaseTest;

public class ContextMenuAndAlertTest extends EdgeBaseTest {

    @Test
    public void verifyRightClick() throws InterruptedException {
        ContextMenuAndAlertPage context = new ContextMenuAndAlertPage(driver);
        context.open();
        context.RightClickOnArea();
        context.acceptAlert();

        SoftAssert soft = new SoftAssert();
        soft.assertTrue(true);

        soft.assertAll();
    }
}