package PageObjects;

import Core.PageObject;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class CookiesDisposalPage extends PageObject {
    public CookiesDisposalPage(Page page) {
        super(page);
    }

    private final Locator declineCookiesButton = page.getByText("Odrzuć wszystko", new Page.GetByTextOptions().setExact(true));

    public MainPage clickDeclineCookiesButton(){
        declineCookiesButton.click();

        declineCookiesButton.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(1000));

        return new MainPage(page);
    }
}
