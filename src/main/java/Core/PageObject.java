package Core;

import com.microsoft.playwright.Page;

public class PageObject {
    protected Page page;

    public PageObject(Page page) {
        this.page = page;
    }
}