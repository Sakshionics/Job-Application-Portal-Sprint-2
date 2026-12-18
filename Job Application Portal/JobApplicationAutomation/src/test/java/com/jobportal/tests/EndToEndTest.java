package com.jobportal.tests;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
public class EndToEndTest extends BaseTest {
    @Test
    public void completeApplication() {
        driver.findElement(By.id("fullName"))
              .sendKeys("Kerri Gonsavle");
        driver.findElement(By.id("email"))
              .sendKeys("Kerri@example.com");
        driver.findElement(By.id("phone"))
              .sendKeys("9876543210");
        driver.findElement(By.id("education"))
              .sendKeys("BSc IT");
        driver.findElement(By.id("experience"))
              .sendKeys("Fresher");
        driver.findElement(By.id("jobRole"))
              .sendKeys("Java Developer");
        driver.findElement(By.id("coverLetter"))
              .sendKeys("I am interested in this role.");
        driver.findElement(By.id("declaration")).click();
        driver.findElement(By.id("submitBtn")).click();
        String result = driver.findElement(
            By.id("result")
        ).getText();
        Assert.assertEquals(
            result,
            "Application submitted successfully!"
        );
        System.out.println(result);
    }
}