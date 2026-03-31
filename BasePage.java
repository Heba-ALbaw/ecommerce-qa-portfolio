package com.heba.qa.base;

import com.heba.qa.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    protected WebDriver driver;
    protected WaitUtils waitUtils;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        waitUtils.waitForClickable(element).click();
    }

    protected void type(WebElement element, String text) {
        WebElement visibleElement = waitUtils.waitForVisibility(element);
        visibleElement.clear();
        visibleElement.sendKeys(text);
    }

    protected String getText(WebElement element) {
        return waitUtils.waitForVisibility(element).getText();
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return waitUtils.waitForVisibility(element).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
