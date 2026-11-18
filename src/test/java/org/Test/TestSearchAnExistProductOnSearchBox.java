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
        String product = "iPod Nano";
        hbn.searchAParticularProduct(product);
        Assert.assertEquals(hbn.getAllItemsListedFromSearchBox(),4);
        hbn.selectTheSearchBtn();
        Assert.assertTrue(hbn.allResultsContainSearchWord(product));
        Thread.sleep(2000);

    }
}
