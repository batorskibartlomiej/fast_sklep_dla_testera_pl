package pl.akademiaqa.tests;

import org.junit.jupiter.api.Test;

public class SearchTest extends BaseTest{

    @Test
    void should_return_products_by_search_name_mug(){
        page.navigate("https://skleptestera.dev.co.pl/index.php");
    }
}
