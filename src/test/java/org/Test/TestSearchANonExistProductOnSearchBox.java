package org.Test;

import Base.TestBase;
import org.PO.HeaderBarNav;
import org.PO.MyAccountPage;
import org.PO.ResultSearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TestSearchANonExistProductOnSearchBox extends TestBase {

    MyAccountPage map;
    HeaderBarNav hbn;
    ResultSearchPage rs;

    @Test
    public void searchANonExistProductOnSearchBox() throws InterruptedException, IOException {

        hbn = new HeaderBarNav(driver);
        hbn.searchANonExistProduct("Robertito");
        hbn.selectTheSearchBtn();
        rs = new ResultSearchPage(driver);
        Assert.assertEquals(OR.getProperty("SEARCH_NO_RESULTS_MESSAGE"), rs.getResultSearch());
        Thread.sleep(2000);

    }
}
