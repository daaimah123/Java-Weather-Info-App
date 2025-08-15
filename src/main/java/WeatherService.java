import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import org.json.JSONObject;
import org.json.JSONArray;

/**
 * Weather Service class handles API integration with OpenWeatherMap
 * Provides methods to fetch current weather and forecast data
 */
public class WeatherService {
    
    // API configuration constants
    private static final String API_BASE_URL = "https://api.openweathermap.org/data/2.5/weather";
    private static final String FORECAST_API_URL = "https://api.openweathermap.org/data/2.5/forecast";
    private static final String API_KEY = "e3b86d96f97c4a316fee329e8b35515f";
    private static final String UNITS_METRIC = "metric";
    private static final int CONNECTION_TIMEOUT = 5000;
    private static final int READ_TIMEOUT = 10000;
    
    /**
     * Fetch current weather data for specified city
     * 
     * @param cityName The name of the city to get weather for
     * @return WeatherData object containing weather information, or null if error
     */
    public WeatherData getCurrentWeather(String cityName) {
        try {
            // Construct API URL with parameters
            String encodedCityName = URLEncoder.encode(cityName, "UTF-8");
            String apiUrl = String.format("%s?q=%s&appid=%s&units=%s", 
                                        API_BASE_URL, encodedCityName, API_KEY, UNITS_METRIC);
            
            // Make HTTP request to weather API
            String jsonResponse = makeHttpRequest(apiUrl);
            
            if (jsonResponse != null) {
                return parseWeatherDataFromJson(jsonResponse);
            }
            
        } catch (Exception exception) {
            System.err.println("Error fetching weather data: " + exception.getMessage());
            exception.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Make HTTP request to specified URL and return response
     * 
     * @param requestUrl The URL to make request to
     * @return JSON response as string, or null if error
     */
    private String makeHttpRequest(String requestUrl) {
        HttpURLConnection connection = null;
        BufferedReader responseReader = null;
        
        try {
            // Create connection
            URL url = new URL(requestUrl);
            connection = (HttpURLConnection) url.openConnection();
            
            // Configure connection
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(CONNECTION_TIMEOUT);
            connection.setReadTimeout(READ_TIMEOUT);
            connection.setRequestProperty("User-Agent", "WeatherApp/1.0");
            
            // Check response code
            int responseCode = connection.getResponseCode();
            if (responseCode != HttpURLConnection.HTTP_OK) {
                System.err.println("HTTP Error: " + responseCode);
                return null;
            }
            
            // Read response
            responseReader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder responseBuilder = new StringBuilder();
            String inputLine;
            
            while ((inputLine = responseReader.readLine()) != null) {
                responseBuilder.append(inputLine);
            }
            
            return responseBuilder.toString();
            
        } catch (Exception exception) {
            System.err.println("Error making HTTP request: " + exception.getMessage());
            return null;
        } finally {
            // Clean up resources
            if (responseReader != null) {
                try {
                    responseReader.close();
                } catch (Exception exception) {
                    System.err.println("Error closing reader: " + exception.getMessage());
                }
            }
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
    
    /**
     * Parse weather data from JSON response
     * 
     * @param jsonResponse JSON string from weather API
     * @return WeatherData object with parsed information
     */
    private WeatherData parseWeatherDataFromJson(String jsonResponse) {
        try {
            JSONObject jsonObject = new JSONObject(jsonResponse);
            
            // Extract city name
            String cityName = jsonObject.getString("name");
            String countryCode = jsonObject.getJSONObject("sys").getString("country");
            String fullCityName = cityName + ", " + countryCode;
            
            // Extract temperature data
            JSONObject mainData = jsonObject.getJSONObject("main");
            double temperatureCelsius = mainData.getDouble("temp");
            double feelsLikeTemperature = mainData.getDouble("feels_like");
            int humidityPercentage = mainData.getInt("humidity");
            double pressureHpa = mainData.getDouble("pressure");
            
            // Extract weather condition
            JSONArray weatherArray = jsonObject.getJSONArray("weather");
            JSONObject weatherInfo = weatherArray.getJSONObject(0);
            String weatherCondition = weatherInfo.getString("description");
            String weatherMain = weatherInfo.getString("main");
            String weatherIcon = weatherInfo.getString("icon");
            
            // Extract wind data
            JSONObject windData = jsonObject.getJSONObject("wind");
            double windSpeedMps = windData.getDouble("speed"); // meters per second
            int windDirectionDegrees = windData.optInt("deg", 0);
            
            // Extract visibility (if available)
            int visibilityMeters = jsonObject.optInt("visibility", 0);
            
            // Extract timezone and location data
            JSONObject coordinatesData = jsonObject.getJSONObject("coord");
            double latitude = coordinatesData.getDouble("lat");
            double longitude = coordinatesData.getDouble("lon");
            
            // Create and return WeatherData object
            WeatherData weatherData = new WeatherData();
            weatherData.setCityName(fullCityName);
            weatherData.setTemperatureCelsius(temperatureCelsius);
            weatherData.setFeelsLikeTemperature(feelsLikeTemperature);
            weatherData.setHumidityPercentage(humidityPercentage);
            weatherData.setPressureHpa(pressureHpa);
            weatherData.setWeatherCondition(capitalizeWords(weatherCondition));
            weatherData.setWeatherMain(weatherMain);
            weatherData.setWeatherIcon(weatherIcon);
            weatherData.setWindSpeedMps(windSpeedMps);
            weatherData.setWindDirectionDegrees(windDirectionDegrees);
            weatherData.setVisibilityMeters(visibilityMeters);
            weatherData.setLatitude(latitude);
            weatherData.setLongitude(longitude);
            
            return weatherData;
            
        } catch (Exception exception) {
            System.err.println("Error parsing weather data: " + exception.getMessage());
            exception.printStackTrace();
            return null;
        }
    }
    
    /**
     * Capitalize first letter of each word in a string
     * 
     * @param input The input string to capitalize
     * @return Capitalized string
     */
    private String capitalizeWords(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        
        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = true;
        
        for (char character : input.toCharArray()) {
            if (Character.isWhitespace(character)) {
                capitalizeNext = true;
                result.append(character);
            } else if (capitalizeNext) {
                result.append(Character.toUpperCase(character));
                capitalizeNext = false;
            } else {
                result.append(Character.toLowerCase(character));
            }
        }
        
        return result.toString();
    }
    
    /**
     * Get 5-day weather forecast for specified city
     * 
     * @param cityName The name of the city to get forecast for
     * @return Array of WeatherData objects for forecast, or null if error
     */
    public WeatherData[] getWeatherForecast(String cityName) {
        try {
            // Construct forecast API URL
            String encodedCityName = URLEncoder.encode(cityName, "UTF-8");
            String forecastUrl = String.format("%s?q=%s&appid=%s&units=%s", 
                                             FORECAST_API_URL, encodedCityName, API_KEY, UNITS_METRIC);
            
            // Make HTTP request
            String jsonResponse = makeHttpRequest(forecastUrl);
            
            if (jsonResponse != null) {
                return parseForecastDataFromJson(jsonResponse);
            }
            
        } catch (Exception exception) {
            System.err.println("Error fetching forecast data: " + exception.getMessage());
            exception.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Parse forecast data from JSON response
     * 
     * @param jsonResponse JSON string from forecast API
     * @return Array of WeatherData objects
     */
    private WeatherData[] parseForecastDataFromJson(String jsonResponse) {
        try {
            JSONObject jsonObject = new JSONObject(jsonResponse);
            JSONArray forecastList = jsonObject.getJSONArray("list");
            
            // Get city information
            JSONObject cityInfo = jsonObject.getJSONObject("city");
            String cityName = cityInfo.getString("name");
            String countryCode = cityInfo.getString("country");
            
            // Parse forecast entries (typically 40 entries for 5 days, every 3 hours)
            WeatherData[] forecastData = new WeatherData[Math.min(5, forecastList.length())];
            
            for (int index = 0; index < forecastData.length; index++) {
                JSONObject forecastEntry = forecastList.getJSONObject(index * 8); // Take every 8th entry (24 hours apart)
                
                // Parse similar to current weather
                JSONObject mainData = forecastEntry.getJSONObject("main");
                double temperature = mainData.getDouble("temp");
                int humidity = mainData.getInt("humidity");
                
                JSONArray weatherArray = forecastEntry.getJSONArray("weather");
                String condition = weatherArray.getJSONObject(0).getString("description");
                
                JSONObject windData = forecastEntry.getJSONObject("wind");
                double windSpeed = windData.getDouble("speed");
                
                // Create forecast weather data
                WeatherData dayForecast = new WeatherData();
                dayForecast.setCityName(cityName);
                dayForecast.setTemperatureCelsius(temperature);
                dayForecast.setHumidityPercentage(humidity);
                dayForecast.setWeatherCondition(capitalizeWords(condition));
                dayForecast.setWindSpeedMps(windSpeed);
                
                forecastData[index] = dayForecast;
            }
            
            return forecastData;
            
        } catch (Exception exception) {
            System.err.println("Error parsing forecast data: " + exception.getMessage());
            return null;
        }
    }
    
    /**
     * Validate API key configuration
     * 
     * @return true if API key is configured, false otherwise
     */
    public boolean isApiKeyConfigured() {
        return API_KEY != null && !API_KEY.equals("YOUR_API_KEY_HERE") && !API_KEY.trim().isEmpty();
    }
}
