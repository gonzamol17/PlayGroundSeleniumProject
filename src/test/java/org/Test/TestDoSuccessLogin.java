package org.Test;

import Base.TestBase;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestDoSuccessLogin extends TestBase {

    MyAccountPage map;

    @Test
    public void doSuccessLogin() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        Assert.assertEquals(OR.getProperty("TITLE_MY_ACCOUNT"), map.getMyAccountTitle());
        Thread.sleep(1000);

    }
}
