package pl.akademiaqa.pages;

import com.microsoft.playwright.Page;
import lombok.Getter;
import pl.akademiaqa.pages.sections.searchResultPage.SearchResultSection;

public class SearchResultPage {

    @Getter
    private SearchResultSection searchResultSection;

    public SearchResultPage(Page page) {
        this.searchResultSection = new SearchResultSection(page);
    }
}
