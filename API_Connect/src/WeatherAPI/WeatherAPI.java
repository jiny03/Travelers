package WeatherAPI;

import java.time.LocalDate;

public interface WeatherAPI {
    WeatherData getWeather(String location, LocalDate date);
}
