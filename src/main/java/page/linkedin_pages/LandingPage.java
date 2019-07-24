package page.linkedin_pages;

import driver.Driver;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.given;

/**
 * @author sensesnet <br />
 * Copyright 2019 Eshted LLC. All rights reserved.
 * <p>
 * Linkedin landing page
 */
public class LandingPage
{
    private final Logger log = Logger.getLogger(AuthenticationPage.class);
    public static final String URL = "https://www.linkedin.com/";

    @FindBy(xpath = "//h2[text()='LinkedIn']")
    public WebElement header;

    @FindBy(xpath = "//a[text()='Войти']")
    public WebElement openAuthPageButton;

    public void loadPage()
    {
        Driver.getWebDriver().get(URL);
        given().pollInSameThread().await().atMost(40, SECONDS).pollInterval(1, SECONDS)
                .until(header::isDisplayed);
        log.info("[Step] Landing page " + URL + " is opened!");
    }

    public void goToAuthPage()
    {
        given().pollInSameThread().await().atMost(40, SECONDS).pollInterval(1, SECONDS)
                .until(openAuthPageButton::isDisplayed);
        openAuthPageButton.click();
        log.info("[Step] 'Sign in' page is opened!");
    }
}
