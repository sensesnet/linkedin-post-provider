package test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import page.PreCondition;

/**
 * @author sensesnet <br />
 * Copyright 2019 Eshted LLC. All rights reserved.
 * <p>
 * Main test post provider.
 */

public class PostProviderTest extends PreCondition
{
    @Test
    public void createPost(String userType, String postType)
    {
        getLandingPage().loadPage();
        getLandingPage().goToAuthPage();
        getAuthenticationPage().signInToLinkedin(userType);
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

