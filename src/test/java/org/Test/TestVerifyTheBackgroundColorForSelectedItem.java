package org.Test;

import Base.TestBase;
import org.PO.MyAccountPage;
import org.PO.RightSideBarNav;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestVerifyTheBackgroundColorForSelectedItem extends TestBase {

    MyAccountPage map;
    RightSideBarNav rsn;


    @Test
    public void verifyTheBackgroundColorForSelectedItem() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        rsn = new RightSideBarNav(driver);
        String item = "Password";
        String expectedBgColor = "rgba(255, 255, 255, 1)";
        rsn.selectAndGetItemMarked(item);
        String actualBgColor = rsn.getBackgroundColorOfItem(item);
        Assert.assertEquals(actualBgColor, expectedBgColor);
        Thread.sleep(1000);

    }
}
