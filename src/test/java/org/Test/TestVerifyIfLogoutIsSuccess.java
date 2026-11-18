package org.Test;

import Base.TestBase;
import org.PO.LogOutPage;
import org.PO.MyAccountPage;
import org.PO.RightSideBarNav;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestVerifyIfLogoutIsSuccess extends TestBase {

    MyAccountPage map;
    RightSideBarNav rsn;
    LogOutPage lop;

    @Test
    public void verifyIfAfterLogoutYouSeeTheCorrectTitle() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        rsn = new RightSideBarNav(driver);
        lop = new LogOutPage(driver);
        rsn.doLogout();
        Assert.assertEquals(OR.getProperty("TITLE_MY_ACCOUNT_LOGOUT"), lop.getTitleLogOut());
        Thread.sleep(1000);

    }
}
