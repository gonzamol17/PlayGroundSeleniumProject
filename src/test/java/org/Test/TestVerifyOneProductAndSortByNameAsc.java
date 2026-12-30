package org.Test;

import Base.TestBase;
import org.PO.HeaderBarNav;
import org.PO.HomePage;
import org.PO.MyAccountPage;
import org.PO.SoftwarePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestVerifyOneProductAndSortByNameAsc extends TestBase {

    HeaderBarNav hbn;
    MyAccountPage map;
    SoftwarePage sp;


    @Test
    public void verifyOneProductAndSortByNameAsc() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        hbn = new HeaderBarNav(driver);
        sp = new SoftwarePage(driver);
        hbn.selectTheLambdaTestIcon();
        hbn.selectShopByCategoryOption();
        String product = "Tablets";
        Assert.assertTrue(hbn.verifyIfOneCategoryIsPresentFromShopByCategory(product),"The category was not found: " + product);
        Assert.assertEquals(sp.getCategoryTitle(), product);
        sp.sortBy("Name (A - Z)");
        System.out.println(sp.getAllProductsName());
        List<String> actualProductsName = sp.getAllProductsName();
        List<String> expectedProductsName = new ArrayList<>(actualProductsName);
        Collections.sort(expectedProductsName, Collections.reverseOrder());
        Collections.sort(expectedProductsName);
        Assert.assertEquals(actualProductsName, expectedProductsName);
        //Thread.sleep(1000);

    }
}
