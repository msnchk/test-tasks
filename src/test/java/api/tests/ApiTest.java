package api.tests;

import api.helpers.DateTimeHelper;
import api.helpers.FileWriterHelper;
import api.helpers.RestAssuredHelper;
import api.models.WeatherRequestParams;
import api.models.WeatherResponse;
import common.PropertyProvider;
import io.restassured.RestAssured;
import io.restassured.common.mapper.TypeRef;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class ApiTest {
    private static final String BASE_URL = PropertyProvider.getProperty("weather.api.base.url");
    private final String latitude = PropertyProvider.getProperty("weather.spb.latitude");
    private final String longitude = PropertyProvider.getProperty("weather.spb.longitude");
    private final String token = PropertyProvider.getProperty("weather.api.token");
    private final static String dateTime = DateTimeHelper.getCurrentDateTime();

    @BeforeMethod
    public void setUp() {
        RestAssuredHelper.setUpRestAssured(BASE_URL);
    }

    @Test
    public void shouldSuccessfullyGetCurrentHourForecastByCoordinates() {
        List<WeatherResponse> responses = RestAssured.given()
                .param(WeatherRequestParams.LAT, latitude)
                .param(WeatherRequestParams.LON, longitude)
                .param(WeatherRequestParams.DATE, dateTime)
                .param(WeatherRequestParams.TOKEN, token)
                .when()
                .get()
                .then()
                .statusCode(200)
                .extract().as(new TypeRef<>() {});

        Assert.assertEquals(
                responses.size(),
                1,
                "Expected exactly 1 forecast in response, but got " + responses.size());
        FileWriterHelper.saveResponseToFile(responses.toString());
    }
}
