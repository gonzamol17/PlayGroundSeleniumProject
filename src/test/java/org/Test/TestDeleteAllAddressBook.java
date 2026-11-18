package org.Test;

import Base.TestBase;
import org.PO.AddressBookEntriesPage;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestDeleteAllAddressBook extends TestBase {

    MyAccountPage map;
    AddressBookEntriesPage abe;


    @Test
    public void deleteAllAddressBook() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        abe = map.selectModifyYourAddressBooksOption();
        abe.deleteAllAddresses();
        Assert.assertEquals(abe.getAddressCount(),1,"El Address Book no debería estar vacío");
        Thread.sleep(1000);
    }




}
