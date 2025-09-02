package Core;

import PageObjects.CookiesDisposalPage;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class BasicTestsFixture {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeClass
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();

        declineCookies();
    }

    @AfterClass
    public void tearDown() {
        browser.close();
        playwright.close();
    }

    private void declineCookies(){
        page.navigate("https://www.youtube.com/");

        CookiesDisposalPage cookiesDisposalPage = new CookiesDisposalPage(page);
        cookiesDisposalPage.clickDeclineCookiesButton();
    }
}
