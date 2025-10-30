package ui.pages.gazis;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selectors.byAttribute;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class AnkeyIDMPage {
    private SelenideElement heading = $("h1");
    private SelenideElement materials =  $(byAttribute("href", "#materialy"));
    private SelenideElement ankeyIDMManual = $(byText("Руководство пользователя Ankey IDM"));

    public String getHeadingText() {
        return heading.getText();
    }

    public void downloadAnkeyIDMManual() {
        materials.scrollIntoCenter().click();
        ankeyIDMManual.scrollIntoCenter().download();
    }
}
