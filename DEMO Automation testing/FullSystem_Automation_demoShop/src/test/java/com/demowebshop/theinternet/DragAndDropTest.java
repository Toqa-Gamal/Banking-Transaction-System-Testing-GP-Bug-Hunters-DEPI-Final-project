package com.demowebshop.theinternet;

import org.testng.annotations.Test;
import com.demowebshop.common.EdgeBaseTest;

public class DragAndDropTest extends EdgeBaseTest {

    @Test
    public void verifyDragAndDrop() throws InterruptedException {
        DragAndDropPage drag = new DragAndDropPage(driver);
        drag.open();
        drag.dragAndDrop();
    }
}
