package pl.akademiaqa.pages.sections;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import pl.akademiaqa.pages.SearchResultPage;
import pl.akademiaqa.pages.sections.searchResultPage.SearchResultSection;

public class TopMenuAndSearchSection {

    private Page page;
    private Locator searchInput;


    public TopMenuAndSearchSection(Page page) {
        this.page= page;
        this.searchInput = page.locator("input[name='s']");

    }


    public SearchResultPage searchForProducts(String productName){
        searchInput.fill(productName);
        page.keyboard().press("Enter");
        //page.locator(".js-product").first().waitFor();//oczekwianie na zaladowanie strony
        return new SearchResultPage(page);
    }
}
