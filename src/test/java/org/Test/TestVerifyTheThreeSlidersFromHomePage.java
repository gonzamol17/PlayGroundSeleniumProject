package org.Test;

import Base.TestBase;
import org.PO.HomePage;
import org.PO.MyAccountPage;
import org.PO.RightSideBarNav;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestVerifyTheThreeSlidersFromHomePage extends TestBase {

    MyAccountPage map;
    RightSideBarNav rsn;
    HomePage hp;


    @Test
    public void verifyTheThreeSlidersFromHome() throws InterruptedException, IOException {

        hp = new HomePage(driver);
        int totalSliders = hp.getSliderCount();
        for (int i = 0; i < totalSliders; i++) {
           Assert.assertTrue(hp.isSliderActive(i), "Slider " + i + " no está activo");
           if (i < totalSliders - 1) {
                hp.moveToTheNextSlider();
                Thread.sleep(1000); // espera corta para que cambie el slider
            }
        }

        Thread.sleep(1000);

    }
}
