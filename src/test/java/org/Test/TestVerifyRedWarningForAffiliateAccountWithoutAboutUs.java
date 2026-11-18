package org.Test;

import Base.TestBase;
import org.PO.AffiliateAccountPage;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestVerifyRedWarningForAffiliateAccountWithoutAboutUs extends TestBase {

    MyAccountPage map;
    AffiliateAccountPage afap;


    @Test
    public void verifyRedWarningFroAffiliateAccountWithoutAboutUs() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        afap = map.selectAffiliateAccountLink();
        afap.selectContinueBtn();
        Assert.assertEquals(afap.getRedWarningWithoutAboutUs(), "Warning: You must agree to the About Us!");
        Thread.sleep(1000);

    }
}
