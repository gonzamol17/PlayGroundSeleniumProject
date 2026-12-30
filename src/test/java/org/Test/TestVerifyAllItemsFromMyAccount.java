package org.Test;

import Base.TestBase;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TestVerifyAllItemsFromMyAccount extends TestBase {

    MyAccountPage map;

    @Test
    public void checkIfAllItemsFromMyAccountIsPresent() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        List<String> expectedItemsFromMyAccount = Arrays.asList(
                "Edit your account information",
                "Change your password",
                "Modify your address book entries",
                "Modify your wish list",
                "Subscribe / unsubscribe to newsletter",
                "Stored payment methods",
                "View your order history",
                "Your Transactions"

        );
        Assert.assertEquals(map.getAllItemsFromMyAccount(),  expectedItemsFromMyAccount);
        Assert.assertEqualsNoOrder(map.getAllItemsFromMyAccount(),  expectedItemsFromMyAccount);
        Thread.sleep(1000);

    }
}
