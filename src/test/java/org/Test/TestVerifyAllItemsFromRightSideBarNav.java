package org.Test;

import Base.TestBase;
import org.PO.MyAccountPage;
import org.PO.RightSideBarNav;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestVerifyAllItemsFromRightSideBarNav extends TestBase {

    MyAccountPage map;
    RightSideBarNav rsn;


    @Test
    public void verifyAfterLoginToCheckAllItemsFromRightSideBarNav() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        rsn = new RightSideBarNav(driver);
        List<String> expectedItemsFromRightSideBar = new ArrayList<>(Arrays.asList(
                "My Account",
                "Edit Account",
                "Password",
                "Address Book",
                "Wish List",
                "Notification",
                "Order History",
                "Downloads",
                "Recurring payments",
                "Reward Points",
                "Returns",
                "Transactions",
                "Newsletter",
                "Logout"
        ));
        List<String> actualItemsFromRightSideBar  = rsn.getAllItemsFromRightSideBar();
        actualItemsFromRightSideBar.forEach(item ->System.out.println("Right Sidebar Item: " + item));
        Assert.assertEquals(actualItemsFromRightSideBar, expectedItemsFromRightSideBar);
        Thread.sleep(1000);

    }

}
