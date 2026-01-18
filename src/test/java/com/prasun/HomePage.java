package com.prasun;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    @FindBy(xpath = "//button[contains(@id,'accept-btn')]")
    WebElement acceptBtn;

    public HomePage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }
}
