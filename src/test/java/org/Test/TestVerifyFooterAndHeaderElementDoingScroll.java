package org.Test;

import Base.TestBase;
import org.PO.HeaderBarNav;
import org.PO.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestVerifyFooterAndHeaderElementDoingScroll extends TestBase {

    HomePage hp;
    HeaderBarNav hbn;

    @Test
    public void verifyFooterAndHeaderTitleUsingScroll() throws InterruptedException, IOException {

        hp = new HomePage(driver);
        hp.scrollToFooter();
        Assert.assertTrue(hp.isFooterVisible());
        Thread.sleep(1000);
        hp.scrollToHeaderTitle();
        hbn = new HeaderBarNav(driver);
        Assert.assertTrue(hbn.isIconLambdaTestVisible());
        Thread.sleep(3000);

    }
}
