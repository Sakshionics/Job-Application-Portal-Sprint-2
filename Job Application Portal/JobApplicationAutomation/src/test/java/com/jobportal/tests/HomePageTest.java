package com.jobportal.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
public class HomePageTest extends BaseTest {
    @Test
    public void verifyPageTitle() {
        Assert.assertEquals(
            driver.getTitle(),
            "Cognizant Job Application Portal"
        );
    }
    @Test
    public void verifyHeading() {
        String heading = driver.findElement(
            By.tagName("h2")
        ).getText();
        Assert.assertEquals(
            heading,
            "Job Application Form"
        );
    }
}