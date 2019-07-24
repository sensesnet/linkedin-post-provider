package page.linkedin_pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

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

    public void signInToLinkedin(String userType) {
    

    }
}
