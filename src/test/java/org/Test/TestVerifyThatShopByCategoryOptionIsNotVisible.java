package org.Test;

import Base.TestBase;
import org.PO.HeaderBarNav;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class TestVerifyThatShopByCategoryOptionIsNotVisible extends TestBase {

    MyAccountPage map;
    HeaderBarNav hbn;

    @Test
    public void verifyThatShopByCategoryOptionIsNotVisible() throws InterruptedException, IOException {

        hbn = new HeaderBarNav(driver);
        hbn.selectShopByCategoryOption();
        //Assert.assertTrue(hbn.isShopByCategoryBlocked(),"El menú debería estar bloqueando el icono");
        Thread.sleep(1000);

    }
}
