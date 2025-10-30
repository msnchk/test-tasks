package ui.pages.gazis;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selectors.byAttribute;
import static com.codeborne.selenide.Selectors.byCssSelector;
import static com.codeborne.selenide.Selenide.$;

public class GazisMainPage {
    private SelenideElement productsMenu =  $(byAttribute("href", "#div109"));
    private SelenideElement ankeyIDM =  $(byCssSelector("[href$='/ankey-idm']"));

    public AnkeyIDMPage goToAnkeyIDMProduct() {
        productsMenu.click();
        ankeyIDM.click();
        return new AnkeyIDMPage();
    }
}
