package test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import page.PreCondition;

import java.io.IOException;

/**
 * @author sensesnet <br />
 * Copyright 2019 Eshted LLC. All rights reserved.
 * <p>
 * Main test post provider.
 */

public class PostProviderTest extends PreCondition
{

    @Test
    public void createPost() throws IOException
    {
        getLandingPage().loadPage();
        getLandingPage().goToAuthPage();
        getAuthenticationPage().signInToLinkedin();
        getHomePage().goToEshtedTechPage();
        getEshtedTechPostPage().createNewPost();
        getHomePage().logout();
    }

    @Test
    public void registrationPost() throws IOException
    {
        getLandingPage().loadPage();
        getLandingPage().selectUzond();
        getAuthenticationPage().signInToLinkedin();
        getHomePage().goToEshtedTechPage();
        getEshtedTechPostPage().createNewPost();
        getHomePage().logout();
    }

    @Test
    public void publishPost()
    {

    }

    @AfterClass
    public void close()
    {

    }
}
