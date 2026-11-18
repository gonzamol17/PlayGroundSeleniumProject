package org.Test;

import Base.TestBase;
import org.PO.AddressBookEntriesPage;
import org.PO.EditAddressPage;
import org.PO.HeaderBarNav;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestModifyAddressBookSuccess extends TestBase {

    MyAccountPage map;
    AddressBookEntriesPage abp;
    EditAddressPage eap;

    @Test
    public void ModifyAddressBookSuccess() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        abp = map.selectModifyYourAddressBooksOption();
        eap = abp.selectEditButton();
        eap.modifyTheAddress("Manchester", "Mcdowells" );
        Assert.assertEquals(eap.getGreenUpdateSuccessMsg(), "Your address has been successfully updated");
        Thread.sleep(1000);
    }

}

