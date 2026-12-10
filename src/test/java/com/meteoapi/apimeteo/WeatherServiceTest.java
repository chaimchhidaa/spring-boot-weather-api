package com.meteoapi.apimeteo;

import com.meteoapi.apimeteo.config.WeatherProperties;
import com.meteoapi.apimeteo.dtos.*;
import com.meteoapi.apimeteo.exceptions.*;
import com.meteoapi.apimeteo.services.OpenMeteoWeatherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class WeatherServiceTest {
    @Mock
    private RestClient restClient;
    private OpenMeteoWeatherService openMeteoWeatherService;
    @Mock
    private RestClient.RequestHeadersUriSpec<?> requestHeadersUriSpec;
    @Mock
    private RestClient.RequestHeadersSpec<?> requestHeadersSpec;
    @Mock
    private RestClient.ResponseSpec responseSpec;
    @BeforeEach void setUp(){
        WeatherProperties weatherProperties = new WeatherProperties();
        weatherProperties.setApiUrl("http://test");
        weatherProperties.setGeocodingUrl("http://testgecoding");
        openMeteoWeatherService = new OpenMeteoWeatherService(restClient,weatherProperties);

    }

    @Test
    void shouldThrowExceptionWhenCityIsEmpty() {
        CityMandatoryException cityMandatoryException = assertThrows(CityMandatoryException.class, () ->
                openMeteoWeatherService.getWeather("")
        );
        assertEquals("city doit etre renseigne", cityMandatoryException.getMessage());

    }

    @Test
    void shouldThrowExceptionWhenCityIsNotFound() {
        //openMeteoWeatherService.setGeocodingApiUri("http://test");
        GeocodingResponse response = new GeocodingResponse();
        response.setResults(Collections.emptyList());
        doReturn(requestHeadersUriSpec)
                .when(restClient)
                .get();

        doReturn(requestHeadersSpec)
                .when(requestHeadersUriSpec)
                .uri(anyString());

        when(requestHeadersSpec.retrieve())
                .thenReturn(responseSpec);

        when(responseSpec.body(GeocodingResponse.class))
                .thenReturn(response);
        CityNotFoundException cityNotFoundException = assertThrows(
                CityNotFoundException.class,
                () -> openMeteoWeatherService.getWeather("sjfhnsh")
        );
        assertEquals("Ville inexistante : sjfhnsh", cityNotFoundException.getMessage());

    }

    @Test
    void shouldReturnWeatherWhenCityIsFound() {
        //openMeteoWeatherService.setGeocodingApiUri("http://testgecoding");
        //openMeteoWeatherService.setWeatherApiUri("http://test");
        GeocodingResult geocodingResult = new GeocodingResult();
        geocodingResult.setName("Tunis");
        geocodingResult.setLatitude(10.2);
        geocodingResult.setLongitude(22.3);
        GeocodingResponse response = new GeocodingResponse();
        response.setResults(List.of(geocodingResult));
        doReturn(requestHeadersUriSpec)
                .when(restClient)
                .get();

        doReturn(requestHeadersSpec)
                .when(requestHeadersUriSpec)
                .uri(anyString());

        when(requestHeadersSpec.retrieve())
                .thenReturn(responseSpec);

        when(responseSpec.body(GeocodingResponse.class))
                .thenReturn(response);
        WeatherResponse weatherResponse = new WeatherResponse();
        CurrentWeather currentWeather = new CurrentWeather();
        currentWeather.setRelative_humidity_2m(12.5);
        currentWeather.setTemperature_2m(45.0);
        weatherResponse.setCurrentWeather(currentWeather);
        when(responseSpec.body(WeatherResponse.class))
                .thenReturn(weatherResponse);
        WeatherDto response2 = openMeteoWeatherService.getWeather("Tunis");
        assertNotNull(response2);
        assertEquals("Tunis",response2.getCity());
        assertEquals(12.5,response2.getHumidity());
        assertEquals(45.0,response2.getTemperature());


    }

    @Test
    void shouldThrowExceptionWhenCurrentWeatherIsNull() {
        //openMeteoWeatherService.setGeocodingApiUri("http://testgecoding");
        //openMeteoWeatherService.setWeatherApiUri("http://test");
        GeocodingResult geocodingResult = new GeocodingResult();
        geocodingResult.setName("Tunis");
        geocodingResult.setLatitude(10.2);
        geocodingResult.setLongitude(22.3);
        GeocodingResponse response = new GeocodingResponse();
        response.setResults(List.of(geocodingResult));
        WeatherResponse weatherResponse = new WeatherResponse();
        weatherResponse.setCurrentWeather(null);
        doReturn(requestHeadersUriSpec)
                .when(restClient)
                .get();

        doReturn(requestHeadersSpec)
                .when(requestHeadersUriSpec)
                .uri(anyString());

        when(requestHeadersSpec.retrieve())
                .thenReturn(responseSpec);

        when(responseSpec.body(GeocodingResponse.class))
                .thenReturn(response);

        when(responseSpec.body(WeatherResponse.class))
                .thenReturn(weatherResponse);
        WeatherServiceInvalidResponseException weatherServiceInvalidResponseException = assertThrows(
                WeatherServiceInvalidResponseException.class,
                () -> openMeteoWeatherService.getWeather("Tunis")
        );
        assertEquals("Réponse invalide du service météo", weatherServiceInvalidResponseException.getMessage());


    }
    @Test
    void shouldThrowExceptionWhenWeatherResponseIsNull() {
        //openMeteoWeatherService.setGeocodingApiUri("http://testgecoding");
        //openMeteoWeatherService.setWeatherApiUri("http://test");
        GeocodingResult geocodingResult = new GeocodingResult();
        geocodingResult.setName("Tunis");
        geocodingResult.setLatitude(10.2);
        geocodingResult.setLongitude(22.3);
        GeocodingResponse response = new GeocodingResponse();
        response.setResults(List.of(geocodingResult));
        doReturn(requestHeadersUriSpec)
                .when(restClient)
                .get();

        doReturn(requestHeadersSpec)
                .when(requestHeadersUriSpec)
                .uri(anyString());

        when(requestHeadersSpec.retrieve())
                .thenReturn(responseSpec);

        when(responseSpec.body(GeocodingResponse.class))
                .thenReturn(response);

        when(responseSpec.body(WeatherResponse.class))
                .thenReturn(null);
        WeatherServiceInvalidResponseException weatherServiceInvalidResponseException = assertThrows(
                WeatherServiceInvalidResponseException.class,
                () -> openMeteoWeatherService.getWeather("Tunis")
        );
        assertEquals("Réponse invalide du service météo", weatherServiceInvalidResponseException.getMessage());


    }
    @Test
    void shouldThrowExceptionWhenWeatherServiceIsDown() {
        //openMeteoWeatherService.setGeocodingApiUri("http://testgecoding");
        //openMeteoWeatherService.setWeatherApiUri("http://test");
        GeocodingResult geocodingResult = new GeocodingResult();
        geocodingResult.setName("Tunis");
        geocodingResult.setLatitude(10.2);
        geocodingResult.setLongitude(22.3);
        GeocodingResponse response = new GeocodingResponse();
        response.setResults(List.of(geocodingResult));
        doReturn(requestHeadersUriSpec)
                .when(restClient)
                .get();

        doReturn(requestHeadersSpec)
                .when(requestHeadersUriSpec)
                .uri(anyString());

        when(requestHeadersSpec.retrieve())
                .thenReturn(responseSpec);

        when(responseSpec.body(GeocodingResponse.class))
                .thenReturn(response);

        when(responseSpec.body(WeatherResponse.class))
                .thenThrow( new RestClientException(""));
        WeatherServiceDown  weatherServiceDown = assertThrows(
                WeatherServiceDown.class,
                () -> openMeteoWeatherService.getWeather("Tunis")
        );
        assertEquals("Weather service down: ", weatherServiceDown.getMessage());


    }
    @Test
    void shouldThrowExceptionWhenGeocodingServiceIsDown() {
        //openMeteoWeatherService.setGeocodingApiUri("http://testgecoding");
        doReturn(requestHeadersUriSpec)
                .when(restClient)
                .get();
        doReturn(requestHeadersSpec)
                .when(requestHeadersUriSpec)
                .uri(anyString());
        when(requestHeadersSpec.retrieve())
                .thenReturn(responseSpec);

        when(responseSpec.body(GeocodingResponse.class))
                .thenThrow( new RestClientException(""));

        GeoCodingServiceDownException geoCodingServiceDownException = assertThrows(
                GeoCodingServiceDownException.class,
                () -> openMeteoWeatherService.getWeather("Tunis")
        );
        assertEquals("GeoCoding service down: ", geoCodingServiceDownException.getMessage());


    }
    @Test
    void shouldThrowExceptionWhenCityIsOnlySpaces() {
        CityMandatoryException cityMandatoryException = assertThrows(CityMandatoryException.class, () ->
                openMeteoWeatherService.getWeather("   ")
        );
        assertEquals("city doit etre renseigne", cityMandatoryException.getMessage());

    }
}
