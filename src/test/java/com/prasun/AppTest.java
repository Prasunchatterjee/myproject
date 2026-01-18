package com.prasun;


import junit.framework.TestCase;
import junit.framework.TestSuite;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class AppTest
{
    WebDriver driver;
    HomePage homePage;
    
    @Test
    public void testApp() throws InterruptedException
    {
        //System.setProperty("webdriver.chrome.driver","/home/prasun/Documents/DriversDependencies/chromedriver-linux64");

        driver = new ChromeDriver();
        driver.get("https://www.airindia.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        homePage= new HomePage(driver);
        homePage.acceptBtn.click();
        Thread.sleep(2000);
    }
    @AfterMethod
    public void tearDown(){
        driver.close();
    }
}
