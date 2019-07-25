package page.linkedin_pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.given;

/**
 * @author sensesnet <br />
 * Copyright 2019 Eshted LLC. All rights reserved.
 * <p>
 * Linkedin home page
 */
public class HomePage
{
    private final Logger log = Logger.getLogger(HomePage.class);

    @FindBy(xpath = "//span[text()='EshtedTech']/..")
    public WebElement linkToEshtedTechPage;

    @FindBy(xpath = "//button[@id='nav-settings__dropdown-trigger']")
    public WebElement settingsButton;

    @FindBy(xpath = "//a[@href='/m/logout/']")
    public WebElement signOutButton;

    public void goToEshtedTechPage()
    {
        given().pollInSameThread().await().atMost(40, SECONDS).pollInterval(1, SECONDS)
                .until(linkToEshtedTechPage::isDisplayed);
        linkToEshtedTechPage.click();
        log.info("[Step] 'Eshted page' page is opened!");
    }

    public void logout()
    {
        given().pollInSameThread().await().atMost(40, SECONDS).pollInterval(1, SECONDS)
                .until(settingsButton::isDisplayed);
        settingsButton.click();
        signOutButton.click();
        log.info("[Step] Person logout from Linkedin!");
    }
}
