package pl.akademiaqa.pages.sections.searchResultPage;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import lombok.Getter;

import java.util.List;

public class SearchResultSection {

    private Page page;
    @Getter
    private List<Locator> products;

    public SearchResultSection(Page page) {
        this.page = page;
        this.products = page.locator(".js-product").all();
    }
}
