package com.jobportal.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
public class ValidationTest extends BaseTest {
    @Test
    public void checkNameRequired() {
        driver.findElement(By.id("submitBtn")).click();
        String message = driver.findElement(
            By.id("fullName")
        ).getAttribute("validationMessage");
        Assert.assertTrue(
            message != null && !message.isEmpty()
        );
    }
}