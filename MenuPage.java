package com.heba.qa.pages;

import com.heba.qa.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MenuPage extends BasePage {

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    public MenuPage(WebDriver driver) {
        super(driver);
    }

    public void logout() {
        click(logoutLink);
    }
}
