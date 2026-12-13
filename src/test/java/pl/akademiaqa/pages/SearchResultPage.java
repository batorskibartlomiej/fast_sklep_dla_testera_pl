package pl.akademiaqa.pages;
import com.microsoft.playwright.Page;
import lombok.Getter;
import pl.akademiaqa.pages.sections.searchResultPage.SearchResultSection;

import static pl.akademia.qa.utils.PageUtils.*;

public class SearchResultPage {

    @Getter
    private SearchResultSection searchResultSection;

    public SearchResultPage(Page page) {
        waitForPageToLoad(page);
        this.searchResultSection = new SearchResultSection(page);
    }
}
