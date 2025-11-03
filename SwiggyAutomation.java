package com.swiggy.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class SwiggyAutomation {

    public static void takeScreenshot(WebDriver driver, String fileName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            // Fixed incorrect path concatenation
            String destPath = "D:\\academics\\Frugal\\Swiggy\\target\\" + fileName + ".png";
            FileUtils.copyFile(src, new File(destPath));
            System.out.println("Screenshot saved: " + destPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Setup ChromeDriver properly
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.manage().window().maximize();

        driver.get("https://www.shine.com");

        // Click Login button
        WebElement login = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Login']")));
        login.click();
        Thread.sleep(2000);

        // Enter email and password
        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_email_login")));
        email.sendKeys("riteshjaiswal2923@gmail.com");

        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_password")));
        password.sendKeys("Hello2469@");

        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.className("cls_base_1_pw_login_btn")));
        loginBtn.click();

        // Wait for search bar and take a screenshot
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_searchBase_new")));
        takeScreenshot(driver, "1_After_Login");
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Search for jobs
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.id("id_searchBase_new")));
        search.click();

        WebElement jobTitleField = wait.until(ExpectedConditions.elementToBeClickable(By.id("id_q")));
        jobTitleField.sendKeys("Software Testing");

        WebElement locationField = wait.until(ExpectedConditions.elementToBeClickable(By.id("id_loc")));
        locationField.sendKeys("Hyderabad");

        WebElement experience = wait.until(ExpectedConditions.elementToBeClickable(By.id("searchBar_experience")));
        experience.click();

        WebElement experienceOption = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("item-key-2")));
        experienceOption.click();
        Thread.sleep(2000);

        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("id_new_search_submit_button")));
        searchButton.click();

        takeScreenshot(driver, "2_JobSearchDetails");

        // Select job listing
        WebElement jobList = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Software Engineer (Java / Spring Boot / Node.js)")));
        String jobTitle = jobList.getText();
        jobList.click();

        takeScreenshot(driver, "3_Selected_Job");

        Thread.sleep(2000);
        WebElement applyButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("id_apply_17615819")));
        applyButton.click();

        WebElement later = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("interviewAssuredModalNova_schedule__SAYZN")));
        later.click();
        Thread.sleep(2000);
        System.out.println("Clicked on later");

        Thread.sleep(5000);
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Save') and not(@disabled)]")));
        saveButton.click();

        takeScreenshot(driver, "4_Applied_Successfully");
        System.out.println("Job Title Applied: " + jobTitle);

        // Print company name if available
        try {
            WebElement companyName = driver.findElement(By.cssSelector(".jdHeaderCompName a"));
            System.out.println("Company Name: " + companyName.getText());
        } catch (Exception e) {
            System.out.println("Company Name element not found");
        }

        // Print confirmation message if any
        try {
            WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'applied') or contains(text(),'Application Submitted')]")));
            System.out.println("Confirmation: " + confirmation.getText());
        } catch (Exception e) {
            System.out.println("No confirmation message detected");
        }

        driver.quit();
    }
}
