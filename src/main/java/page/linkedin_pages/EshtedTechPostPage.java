package page.linkedin_pages;

import entities.PersonDetails;
import entities.PostDetails;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import util.json.JSONParser;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.given;

/**
 * @author sensesnet <br />
 * Copyright 2019 Eshted LLC. All rights reserved.
 * <p>
 * Linkedin EchtedTech page
 */
public class EshtedTechPostPage
{
    private final Logger log = Logger.getLogger(EshtedTechPostPage.class);

    @FindBy(xpath = "//span[text()='EshtedTech']/..")
    public WebElement linkToEshtedTechPage;

    @FindBy(xpath = "//button[text()='Start a post']")
    public WebElement startPostButton;

    @FindBy(xpath = "//span[text()='What do you want to talk about?']/../..")
    public WebElement postTextArea;

    @FindBy(xpath = "//button[@data-control-name='share.select_image']")
    public WebElement addPhotoButton;

    @FindBy(xpath = "//button[@data-control-name='confirm_selected_photo']")
    public WebElement nextButton;

    @FindBy(xpath = "//button[@data-control-name='share.post']")
    public WebElement postButton;

    public void createNewPost() throws IOException
    {
        JSONParser jsonParser = new JSONParser();
        PostDetails postDetails =
                jsonParser.getPostDetails(this.getNewInteger(10, 0));
        given().pollInSameThread().await().atMost(40, SECONDS).pollInterval(1, SECONDS)
                .until(linkToEshtedTechPage::isDisplayed);
        linkToEshtedTechPage.click();
        given().pollInSameThread().await().atMost(40, SECONDS).pollInterval(1, SECONDS)
                .until(startPostButton::isDisplayed);
        startPostButton.click();
        given().pollInSameThread().await().atMost(40, SECONDS).pollInterval(1, SECONDS)
                .until(postTextArea::isDisplayed);
        postTextArea.sendKeys(postDetails.getPostText() + "\n" + postDetails.getPostTags());
        given().pollInSameThread().await().atMost(40, SECONDS).pollInterval(1, SECONDS)
                .until(addPhotoButton::isDisplayed);
        addPhotoButton.click();
        this.selectPhoto(postDetails.getPostPhoto());
        given().pollInSameThread().await().atMost(40, SECONDS).pollInterval(1, SECONDS)
                .until(postButton::isDisplayed);
        postButton.click();
        log.info("[Step] Post new post has been added!");
    }

    private int getNewInteger(int max, int min)
    {
        Random rand = new Random();
        return rand.nextInt((max - min) + 1) + min;
    }

    private void selectPhoto(String photoName)
    {
        File postImage = new File("src\\test\\resources\\photoFolder\\" + photoName + ".jpg");

        try
        {
            Robot robot = new Robot();
            for (char ch : postImage.getAbsolutePath().substring(2).toCharArray())
            {
                int keyCode = KeyEvent.getExtendedKeyCodeForChar(ch);
                robot.keyPress(keyCode);
                robot.keyRelease(keyCode);
            }
            robot.keyPress(KeyEvent.VK_ENTER);
        }
        catch (AWTException e)
        {
            e.getLocalizedMessage();
        }
    }
}
