package org.Test;

import Base.TestBase;
import org.PO.HeaderBarNav;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TestVerifyAllItemsFromCategories extends TestBase {

    MyAccountPage map;
    HeaderBarNav hbn;

    @Test
    public void verifyAllItemsFromByCategories() throws InterruptedException, IOException {

        hbn = new HeaderBarNav(driver);
        hbn.selectAllCategoriesDropdown();
        List<String> expectedHeadersTitles = Arrays.asList(
                "Desktops",
                "Laptops & Notebooks",
                "Components",
                "Tablets",
                "Software",
                "Phones & PDAs",
                "Cameras",
                "MP3 Players"
        );
        hbn.selectShopByCategoryOption();
        Assert.assertEquals(expectedHeadersTitles, hbn.getAllItemsFromShopByCategoriesDropdown());
        Thread.sleep(1000);

    }


}
