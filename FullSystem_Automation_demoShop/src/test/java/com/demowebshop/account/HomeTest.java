package com.demowebshop.account;

import org.testng.annotations.Test;
import com.demowebshop.common.EdgeBaseTest;

public class HomeTest extends EdgeBaseTest {

    @Test
    public void VerifyOpenComputersMenu(){
        HomePage home = new HomePage(driver);

        home.openComputersMenu();
        home.selectNotebooksOption();
    }

}
