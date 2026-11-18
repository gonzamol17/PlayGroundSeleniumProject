package org.Test;

import Base.TestBase;
import org.PO.AddNewAddressPage;
import org.PO.AddressBookEntriesPage;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestDeleteSecondNewAddressBookCreated extends TestBase {

    MyAccountPage map;
    AddressBookEntriesPage abe;
    AddNewAddressPage nap;

    @Test
    public void deleteSecondNewAddressBookCreated() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        abe = map.selectModifyYourAddressBooksOption();
        nap = abe.selectNewAddressButton();
        nap.addNewAddress("Manso", "Tilo" , "Solomillo", "Duarte Qurirós", "Sol de Mayo", "Sweden", "4500", "Sweden","Kronoberg");
        nap.selectContinueBtn();
        Assert.assertTrue(abe.verifyTwoAddresses(),"El Address Book no contiene exactamente dos registros");
        abe.deleteSecondAddress();
        Assert.assertEquals(abe.getBannerTitle("Your address has been successfully deleted"),
                "Your address has been successfully deleted");
        Thread.sleep(1000);

    }
}
