package ui.pages.yandex;

import com.codeborne.selenide.SelenideElement;
import ui.helpers.TabsHelper;
import ui.pages.gazis.GazisMainPage;

import static com.codeborne.selenide.Selectors.byCssSelector;
import static com.codeborne.selenide.Selenide.$;

public class DzenSearchPage {
    private SelenideElement gazisInSearchResults =  $(byCssSelector("a.Link.Link_theme_normal[href='https://www.gaz-is.ru/']"));

    public GazisMainPage selectFromSearchResultGazisSite() {
        gazisInSearchResults.click();
        TabsHelper.switchToNextTab();
        return new GazisMainPage();
    }
}
