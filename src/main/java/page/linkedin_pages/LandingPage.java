package page.linkedin_pages;

import driver.Driver;
import org.apache.log4j.Logger;
import org.openqa.selenium.Dimension;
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
    private static final String URL = "https://rezerwacja.gdansk.uw.gov.pl:8445/qmaticwebbooking/#/";

    @FindBy(xpath = "//h2[text()='LinkedIn']")
    private WebElement header;

    @FindBy(xpath = "//a[text()='Войти']")
    private WebElement openAuthPageButton;



    @FindBy(xpath = "//div[text()='Wybierz Oddział']/../../..")
    private WebElement selectWybierzOddzial;

    @FindBy(xpath = "//div[contains(text(),'Rzeźnickiej')]/../../../../div")
    private WebElement selectUzondRzeznickiejLabel;
    @FindBy(xpath = "//label[contains(text(),'Składanie wniosków')]/../div")
    private WebElement selectSkładanieWnioskow;



    @FindBy(xpath = "//label[contains(text(),'Składanie wniosków')]/../div")
    private WebElement selectSkładanieWnioskow;


    public void loadPage()
    {
        Driver.getWebDriver().get(URL);
        Driver.getWebDriver().manage().window().setSize(new Dimension(1920, 1080));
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

    public void selectUzond() {

    }
}
