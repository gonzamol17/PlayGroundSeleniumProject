package org.Test;

import Base.TestBase;
import org.PO.AffiliateAccountPage;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestVerifyRedWarningForAffilitateAccountWithoutChequeData extends TestBase {

    MyAccountPage map;
    AffiliateAccountPage afap;


    @Test
    public void verifyRedWarningFroAffiliateAccountWithoutChequeData() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        afap = map.selectAffiliateAccountLink();
        afap.selectTheAboutUsCheckbox();
        afap.selectContinueBtn();
        Assert.assertEquals(afap.getRedWarningChequePayee(), "Cheque Payee Name required!");
        Assert.assertFalse(afap.isRedWarningWithoutAboutUsDisplayed(),"El warning no debería mostrarse");
        Thread.sleep(3000);

    }
}
