package com.jobportal.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
public class JobApplicationFormTest extends BaseTest {
    @Test
    public void enterApplicantDetails() {
        driver.findElement(By.id("fullName"))
              .sendKeys("Kerri Gonsavle");
        driver.findElement(By.id("email"))
              .sendKeys("Kerri@example.com");
        driver.findElement(By.id("phone"))
              .sendKeys("9876543210");
        Assert.assertEquals(
            driver.findElement(By.id("fullName"))
                  .getAttribute("value"),
            "Kerri Gonsavle"
        );
    }
    @Test
    public void selectJobDetails() {
        driver.findElement(By.id("education"))
              .sendKeys("BSc IT");
        driver.findElement(By.id("experience"))
              .sendKeys("Fresher");
        driver.findElement(By.id("jobRole"))
              .sendKeys("Java Developer");
        Assert.assertEquals(
        
            driver.findElement(By.id("jobRole"))
                  .getAttribute("value"),
            "Java Developer"
                  );
    }
    @Test
    public void selectDeclaration() {
        driver.findElement(By.id("declaration")).click();
        Assert.assertTrue(
            driver.findElement(By.id("declaration"))
                  .isSelected()
        );
    }
}