package org.Test;

import Base.TestBase;
import org.PO.HeaderBarNav;
import org.PO.MyAccountPage;
import org.PO.ResultSearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestSearchAnExistProductOnSearchBox extends TestBase {

    MyAccountPage map;
    HeaderBarNav hbn;


    @Test
    public void searchANonExistProductOnSearchBox() throws InterruptedException, IOException {

        hbn = new HeaderBarNav(driver);
        map = loginAsDefaultUser();
        String product = "iPod Nano";
        hbn.searchAParticularProduct(product);
        hbn.selectTheSearchBtn();
        Assert.assertEquals(hbn.getAllItemsListedFromSearchBox(),4);
        Assert.assertTrue(hbn.allResultsContainSearchWord(product));
        Thread.sleep(2000);

    }
}
