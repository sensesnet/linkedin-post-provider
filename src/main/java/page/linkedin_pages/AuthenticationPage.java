package page.linkedin_pages;

import entities.PersonDetails;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import util.json.JSONParser;

import java.io.IOException;
import java.util.Random;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.given;

/**
 * @author sensesnet <br />
 * Copyright 2019 Eshted LLC. All rights reserved.
 * <p>
 * Sign In Linkedin page
 */
public class AuthenticationPage
{
    private final Logger log = Logger.getLogger(AuthenticationPage.class);

    @FindBy(xpath = "//input[@id='username']")
    public WebElement loginInput;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement passwordInput;

    @FindBy(xpath = "//button[text()='Войти']")
    public WebElement loginButton;

    public void signInToLinkedin() throws IOException
    {
        JSONParser jsonParser = new JSONParser();
        PersonDetails personDetails =
                jsonParser.getPersonDetails(5);
//        jsonParser.getPersonDetails("USER_" + this.getNewInteger(10, 1));
        loginInput.sendKeys(personDetails.getLogin());
        passwordInput.sendKeys(personDetails.getPassword());
        given().pollInSameThread().await().atMost(40, SECONDS).pollInterval(1, SECONDS)
                .until(loginButton::isDisplayed);
        loginButton.click();
        log.info("[Step] Person "+personDetails.getLogin()+" has sign in to Linkedin.");
    }

    private int getNewInteger(int max, int min)
    {
        Random rand = new Random();
        return rand.nextInt((max - min) + 1) + min;
    }
}
