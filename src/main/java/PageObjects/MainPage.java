package PageObjects;

import Core.PageObject;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class MainPage extends PageObject {
    public MainPage(Page page) {
        super(page);
    }

    private final Locator searchMovieInput = page.locator(".yt-searchbox-input");

    public MainPage searchMovie(String movieName) {
        searchMovieInput.clear();
        searchMovieInput.fill(movieName);
        searchMovieInput.press("Enter");

        return this;
    }
}
