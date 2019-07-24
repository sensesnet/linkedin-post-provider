package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import page.linkedin_pages.AuthenticationPage;
import page.linkedin_pages.HomePage;
import page.linkedin_pages.LandingPage;

public class PageContainer
{

    private AuthenticationPage authenticationPage;

    private LandingPage landingPage;

    private HomePage homePage;

    public static AuthenticationPage getAuthenticationPage(WebDriver driver)
    {
        if (authenticationPage == null)
        {
            authenticationPage = new AuthenticationPage();
            PageFactory.initElements(driver, authenticationPage);
        }
        return authenticationPage;
    }

    public static LandingPage getLandingPage(WebDriver driver)
    {
        if (landingPage == null)
        {
            landingPage = new LandingPage();
            PageFactory.initElements(driver, landingPage);
        }
        return landingPage;
    }

    public static HomePage getHomePage(WebDriver driver)
    {
        if (homePage == null)
        {
            homePage = new HomePage();
            PageFactory.initElements(driver, homePage);
        }
        return homePage;
    }
}
