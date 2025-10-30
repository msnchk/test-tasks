package api.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class WeatherResponse {
    @JsonProperty("dt_forecast")
    private String forecastDate;

    @JsonProperty("temp_100")
    private double temp100;

    @JsonProperty("temp_2")
    private double temp2;

    @JsonProperty("temp_100_cel")
    private double temp100Cel;

    @JsonProperty("temp_2_cel")
    private double temp2Cel;

    @JsonProperty("dew_point_cel")
    private double dewPointCel;

    @JsonProperty("temp_feels_cel")
    private double tempFeelsCel;

    @JsonProperty("wind_speed_100")
    private double windSpeed100;

    @JsonProperty("wind_speed_10")
    private double windSpeed10;

    @JsonProperty("wind_dir_100")
    private double windDir100;

    @JsonProperty("wind_dir_10")
    private double windDir10;

    @JsonProperty("pres_80")
    private double pressure80;

    @JsonProperty("pres_surf")
    private double pressureSurf;

    @JsonProperty("vlaga_2")
    private double vlaga2;

    @JsonProperty("vidimost_surf")
    private double visibilitySurf;

    @JsonProperty("insolation_surf")
    private double insolationSurf;

    @JsonProperty("oblachnost_atmo")
    private double oblachnostAtmo;

    @JsonProperty("uv_index")
    private int uvIndex;

    @JsonProperty("height_area")
    private double heightArea;

    @JsonProperty("weather_condition")
    private int weatherCondition;

    @Override
    public String toString() {
        return String.format("Прогноз на %s%n" +
                "Температура: %.1f°C," +
                "ощущается как %.1f°C %n" +
                "Влажность: %.1f%% %n" +
                "Атмосферное давление: %.1f Па %n" +
                "Ветер: %.1f м/сек %n" +
                "Облачность: %.1f%% %n",
                forecastDate,
                temp2Cel,
                tempFeelsCel,
                vlaga2,
                pressureSurf,
                windSpeed10,
                oblachnostAtmo
        );
    }
}
