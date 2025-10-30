package ui.pages.yandex;

import com.codeborne.selenide.SelenideElement;
import ui.helpers.TabsHelper;

import static com.codeborne.selenide.Selectors.byAttribute;
import static com.codeborne.selenide.Selectors.byCssSelector;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.switchTo;

public class DzenMainPage {
    private SelenideElement inputIframe = $(byCssSelector("iframe[id^='ya-search-iframe']"));
    private SelenideElement searchInput = $(byCssSelector("input[name='text']"));
    private SelenideElement toFindButton =  $(byAttribute("type", "submit"));

    public DzenSearchPage searchFor(String text) {
        switchTo().frame(inputIframe);
        searchInput.setValue(text);
        toFindButton.click();
        TabsHelper.switchToNextTab();
        return new DzenSearchPage();
    }
}
