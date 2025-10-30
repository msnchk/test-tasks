package ui.helpers;

import java.util.ArrayList;

import static com.codeborne.selenide.Selenide.switchTo;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class TabsHelper {
    private TabsHelper () {}

    public static void switchToNextTab() {
        int lastIndex = new ArrayList<>(getWebDriver().getWindowHandles()).size() - 1;
        switchTo().window(lastIndex);
    }
}
