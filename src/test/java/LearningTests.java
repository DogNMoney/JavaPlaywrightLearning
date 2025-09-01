import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LearningTests {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeClass
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
    }

    @Test
    public void testTitle() {
        page.navigate("https://playwright.dev/");
        String title = page.title();
        System.out.println("Page title is: " + title);
        Assert.assertTrue(title.contains("Playwright"));
    }

    @AfterClass
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}
