package org.Test;

import Base.TestBase;
import org.PO.AffiliateAccountPage;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestVerifyGreenWarningOnceYouUpdateAffiliateAccount extends TestBase {

    MyAccountPage map;
    AffiliateAccountPage afap;

    @Test
    public void verifyGreenWarningOnceYouUpdateAffiliateAccount() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        map.selectEditAffiliateAccountLink();
        afap = new AffiliateAccountPage(driver);
        afap.typeChequeNumber("2232");
        afap.selectContinueBtn();
        Assert.assertEquals(afap.getGreenWarningUpdateSuccess(), "Success: Your account has been successfully updated.");
        Thread.sleep(1000);

    }
}
