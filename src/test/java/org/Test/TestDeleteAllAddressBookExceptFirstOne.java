package org.Test;

import Base.TestBase;
import org.PO.AddNewAddressPage;
import org.PO.AddressBookEntriesPage;
import org.PO.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestDeleteAllAddressBookExceptFirstOne extends TestBase {


    MyAccountPage map;
    AddressBookEntriesPage abe;


    @Test
    public void deleteAllAddressBookExceptFirstOne() throws InterruptedException, IOException {

        map = loginAsDefaultUser();
        abe = map.selectModifyYourAddressBooksOption();
        // Verificar que existe al menos una dirección
        Assert.assertTrue(abe.verifyAtLeastOneAddress(),"No existen direcciones en el Address Book");
        // Eliminar todas excepto la primera
        abe.deleteAllAddressesExceptFirst();
        // Verificar que solamente queda una dirección
        Assert.assertEquals(abe.getAddressCount(), 1,"El Address Book debería contener solamente una dirección");
        Thread.sleep(1000);

    }
}
