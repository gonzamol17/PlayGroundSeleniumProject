package org.Test;

import Base.TestBase;
import org.PO.FooterPage;
import org.PO.HeaderBarNav;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestSubscribeWithCorrectValue extends TestBase {

    MyAccountPage map;
    FooterPage fp;
    HeaderBarNav hbn;

    @Test
    public void searchANonExistProductOnSearchBox() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        fp = new FooterPage(driver);
        hbn = new HeaderBarNav(driver);
        hbn.selectTheLambdaTestIcon();
        fp.scrollToSubscribe();
        fp.completeEmailToSubscript("test@test.com");
        fp.selectSubscribeBtn();
        Assert.assertEquals(fp.getNameFromTheButton(), "Subscribed!");
        Thread.sleep(2000);

    }
}
