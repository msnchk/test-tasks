package ui.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.FileDownloadMode;
import common.PropertyProvider;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import ui.pages.gazis.AnkeyIDMPage;
import ui.pages.gazis.GazisMainPage;
import ui.pages.yandex.DzenMainPage;
import ui.pages.yandex.DzenSearchPage;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UiTest {
    private static final String DZEN_URL = PropertyProvider.getProperty("dzen.base.url");
    private static final String GAZIS_Ankey_IDM_URL = PropertyProvider.getProperty("gazis.base.url")
            + PropertyProvider.getProperty("gazis.ankey-idm.path");

    @BeforeMethod
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.fileDownload = FileDownloadMode.FOLDER;
    }

    @Test
    public void shouldDownloadAnkeyIDMManualE2E() {
        open(DZEN_URL);
        DzenMainPage dzenMainPage = new DzenMainPage();
        DzenSearchPage dzenSearchPage = dzenMainPage.searchFor("Газинформсервис");
        GazisMainPage gazisMainPage = dzenSearchPage.selectFromSearchResultGazisSite();
        AnkeyIDMPage ankeyIDMPage = gazisMainPage.goToAnkeyIDMProduct();

        SoftAssert soft = new SoftAssert();
        soft.assertEquals(
                GAZIS_Ankey_IDM_URL,
                url(),
                "Current url doesn't match expected");
        soft.assertEquals(
                ankeyIDMPage.getHeadingText(),
                "Ankey IDM",
                "Page heading doesn't match expected");
        soft.assertAll();

        ankeyIDMPage.downloadAnkeyIDMManual();
    }
}
