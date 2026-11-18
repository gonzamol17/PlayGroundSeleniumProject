package org.Test;

import Base.TestBase;
import org.PO.HeaderBarNav;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TestVerifyIfOneElementIsPresentInShopByCategory extends TestBase {

    MyAccountPage map;
    HeaderBarNav hbn;

    @Test
    public void verifyIfOneElementIsPresentInShopByCategory() throws InterruptedException, IOException {

        hbn = new HeaderBarNav(driver);
        hbn.selectShopByCategoryOption();
        List<String> actualItemsFromShopByCategory = hbn.getAllItemsFromShopByCategory();
        actualItemsFromShopByCategory.forEach(item ->System.out.println("Item: " + item));
        String firstItem = "Components";
        String secondItem = "Software";
        Assert.assertTrue(hbn.checkAndReturnTwoProductosFromShopByCategory(firstItem, secondItem));
        Thread.sleep(1000);

    }
}
