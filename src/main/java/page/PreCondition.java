package page;

import driver.Driver;
import org.apache.log4j.Logger;
import page.linkedin_pages.AuthenticationPage;
import page.linkedin_pages.EshtedTechPostPage;
import page.linkedin_pages.HomePage;
import page.linkedin_pages.LandingPage;

public class PreCondition extends PageContainer{

    private static final Logger log = Logger.getLogger(PreCondition.class);
    private LandingPage landingPage;
    private AuthenticationPage authenticationPage;
    private HomePage homePage;
    private EshtedTechPostPage eshtedTechPostPage;

    public LandingPage getLandingPage() {
        if (landingPage == null) {
            landingPage = PageContainer.getLandingPage(Driver.getWebDriver());
        }
        return landingPage;
    }

    public AuthenticationPage getAuthenticationPage() {
        if (authenticationPage == null) {
            authenticationPage = PageContainer.getAuthenticationPage(Driver.getWebDriver());
        }
        return authenticationPage;
    }

    public HomePage getHomePage() {
        if (homePage == null) {
            homePage = PageContainer.getHomePage(Driver.getWebDriver());
        }
        return homePage;
    }

    public EshtedTechPostPage getEshtedTechPostPage() {
        if (eshtedTechPostPage == null) {
            eshtedTechPostPage = PageContainer.getEshtedTechPostPage(Driver.getWebDriver());
        }
        return eshtedTechPostPage;
    }
}
