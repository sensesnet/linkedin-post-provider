package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import page.linkedin_pages.AuthenticationPage;
import page.linkedin_pages.EshtedTechPostPage;
import page.linkedin_pages.HomePage;
import page.linkedin_pages.LandingPage;

public class PageContainer
{

    private static AuthenticationPage authenticationPage;
    private static LandingPage landingPage;
    private static HomePage homePage;
    private static EshtedTechPostPage eshtedTechPostPage;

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

    public static EshtedTechPostPage getEshtedTechPostPage(WebDriver driver)
    {
        if (eshtedTechPostPage == null)
        {
            eshtedTechPostPage = new EshtedTechPostPage();
            PageFactory.initElements(driver, homePage);
        }
        return eshtedTechPostPage;
    }
}
