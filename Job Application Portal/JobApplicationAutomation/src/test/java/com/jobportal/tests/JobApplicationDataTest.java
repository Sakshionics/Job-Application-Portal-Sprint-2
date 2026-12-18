package com.jobportal.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class JobApplicationDataTest extends BaseTest {

    @DataProvider(name = "names")
    public Object[][] getNames() {

        return new Object[][] {
            {"Kerri Gonsalves"},
            {"John Battel"},
            {"Smith Joh"}
        };
    }

    @Test(dataProvider = "names")
    public void checkApplicantName(String name) {

        driver.findElement(By.id("fullName"))
              .clear();

        driver.findElement(By.id("fullName"))
              .sendKeys(name);

        String actual = driver.findElement(
            By.id("fullName")
        ).getAttribute("value");

        Assert.assertEquals(actual, name);

        System.out.println("Applicant Name: " + actual);
    }
}