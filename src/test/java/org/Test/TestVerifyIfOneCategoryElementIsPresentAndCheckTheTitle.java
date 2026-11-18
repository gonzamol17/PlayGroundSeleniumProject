package org.Test;

import Base.TestBase;
import org.PO.AffiliateAccountPage;
import org.PO.HeaderBarNav;
import org.PO.MyAccountPage;
import org.PO.SoftwarePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestVerifyIfOneCategoryElementIsPresentAndCheckTheTitle extends TestBase {
    MyAccountPage map;
    SoftwarePage sp;
    HeaderBarNav hbn;

    @Test
    public void verifyIfOneCategoryElementIsPresentAndCheckTheTitle() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        hbn = new HeaderBarNav(driver);
        hbn.selectTheLambdaTestIcon();
        hbn.selectShopByCategoryOption();
        String product = "Laptops";
        hbn.verifyIfOneCategoryIsPresentFromShopByCategory(product);
        sp = new SoftwarePage(driver);
        Assert.assertEquals(sp.getCategoryTitle(), product);
        Thread.sleep(1000);

    }
}
