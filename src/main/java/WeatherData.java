/**
 * Weather Data model class to store weather information
 * Contains all weather-related data fields with appropriate getters and setters
 */
public class WeatherData {
    
    // Location information
    private String cityName;
    private double latitude;
    private double longitude;
    
    // Temperature data
    private double temperatureCelsius;
    private double feelsLikeTemperature;
    
    // Weather condition information
    private String weatherCondition;
    private String weatherMain;
    private String weatherIcon;
    
    // Atmospheric data
    private int humidityPercentage;
    private double pressureHpa;
    private int visibilityMeters;
    
    // Wind information
    private double windSpeedMps; // meters per second
    private int windDirectionDegrees;
    
    /**
     * Default constructor
     */
    public WeatherData() {
        // Initialize with default values
        this.cityName = "";
        this.temperatureCelsius = 0.0;
        this.weatherCondition = "";
        this.humidityPercentage = 0;
        this.windSpeedMps = 0.0;
    }
    
    /**
     * Constructor with basic weather parameters
     * 
     * @param cityName The name of the city
     * @param temperatureCelsius Temperature in Celsius
     * @param weatherCondition Description of weather condition
     * @param humidityPercentage Humidity percentage
     * @param windSpeedMps Wind speed in meters per second
     */
    public WeatherData(String cityName, double temperatureCelsius, String weatherCondition, 
                      int humidityPercentage, double windSpeedMps) {
        this.cityName = cityName;
        this.temperatureCelsius = temperatureCelsius;
        this.weatherCondition = weatherCondition;
        this.humidityPercentage = humidityPercentage;
        this.windSpeedMps = windSpeedMps;
    }
    
    // Getter and Setter methods for all fields
    
    /**
     * Get city name
     * @return city name as string
     */
    public String getCityName() {
        return cityName;
    }
    
    /**
     * Set city name
     * @param cityName the city name to set
     */
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
    
    /**
     * Get temperature in Celsius
     * @return temperature in Celsius
     */
    public double getTemperatureCelsius() {
        return temperatureCelsius;
    }
    
    /**
     * Set temperature in Celsius
     * @param temperatureCelsius temperature to set
     */
    public void setTemperatureCelsius(double temperatureCelsius) {
        this.temperatureCelsius = temperatureCelsius;
    }
    
    /**
     * Get temperature in Fahrenheit
     * @return temperature converted to Fahrenheit
     */
    public double getTemperatureFahrenheit() {
        return (temperatureCelsius * 9.0 / 5.0) + 32.0;
    }
    
    /**
     * Get feels like temperature
     * @return feels like temperature in Celsius
     */
    public double getFeelsLikeTemperature() {
        return feelsLikeTemperature;
    }
    
    /**
     * Set feels like temperature
     * @param feelsLikeTemperature the feels like temperature to set
     */
    public void setFeelsLikeTemperature(double feelsLikeTemperature) {
        this.feelsLikeTemperature = feelsLikeTemperature;
    }
    
    /**
     * Get weather condition description
     * @return weather condition as string
     */
    public String getWeatherCondition() {
        return weatherCondition;
    }
    
    /**
     * Set weather condition description
     * @param weatherCondition the weather condition to set
     */
    public void setWeatherCondition(String weatherCondition) {
        this.weatherCondition = weatherCondition;
    }
    
    /**
     * Get main weather category
     * @return main weather category
     */
    public String getWeatherMain() {
        return weatherMain;
    }
    
    /**
     * Set main weather category
     * @param weatherMain the main weather category to set
     */
    public void setWeatherMain(String weatherMain) {
        this.weatherMain = weatherMain;
    }
    
    /**
     * Get weather icon code
     * @return weather icon code
     */
    public String getWeatherIcon() {
        return weatherIcon;
    }
    
    /**
     * Set weather icon code
     * @param weatherIcon the weather icon code to set
     */
    public void setWeatherIcon(String weatherIcon) {
        this.weatherIcon = weatherIcon;
    }
    
    /**
     * Get humidity percentage
     * @return humidity percentage
     */
    public int getHumidityPercentage() {
        return humidityPercentage;
    }
    
    /**
     * Set humidity percentage
     * @param humidityPercentage the humidity percentage to set
     */
    public void setHumidityPercentage(int humidityPercentage) {
        this.humidityPercentage = humidityPercentage;
    }
    
    /**
     * Get atmospheric pressure in hPa
     * @return pressure in hPa
     */
    public double getPressureHpa() {
        return pressureHpa;
    }
    
    /**
     * Set atmospheric pressure in hPa
     * @param pressureHpa the pressure to set
     */
    public void setPressureHpa(double pressureHpa) {
        this.pressureHpa = pressureHpa;
    }
    
    /**
     * Get visibility in meters
     * @return visibility in meters
     */
    public int getVisibilityMeters() {
        return visibilityMeters;
    }
    
    /**
     * Set visibility in meters
     * @param visibilityMeters the visibility to set
     */
    public void setVisibilityMeters(int visibilityMeters) {
        this.visibilityMeters = visibilityMeters;
    }
    
    /**
     * Get wind speed in meters per second
     * @return wind speed in m/s
     */
    public double getWindSpeedMps() {
        return windSpeedMps;
    }
    
    /**
     * Set wind speed in meters per second
     * @param windSpeedMps the wind speed to set
     */
    public void setWindSpeedMps(double windSpeedMps) {
        this.windSpeedMps = windSpeedMps;
    }
    
    /**
     * Get wind speed in kilometers per hour
     * @return wind speed converted to km/h
     */
    public double getWindSpeedKmh() {
        return windSpeedMps * 3.6;
    }
    
    /**
     * Get wind speed in miles per hour
     * @return wind speed converted to mph
     */
    public double getWindSpeedMph() {
        return windSpeedMps * 2.237;
    }
    
    /**
     * Get wind direction in degrees
     * @return wind direction in degrees
     */
    public int getWindDirectionDegrees() {
        return windDirectionDegrees;
    }
    
    /**
     * Set wind direction in degrees
     * @param windDirectionDegrees the wind direction to set
     */
    public void setWindDirectionDegrees(int windDirectionDegrees) {
        this.windDirectionDegrees = windDirectionDegrees;
    }
    
    /**
     * Get latitude coordinate
     * @return latitude
     */
    public double getLatitude() {
        return latitude;
    }
    
    /**
     * Set latitude coordinate
     * @param latitude the latitude to set
     */
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }
    
    /**
     * Get longitude coordinate
     * @return longitude
     */
    public double getLongitude() {
        return longitude;
    }
    
    /**
     * Set longitude coordinate
     * @param longitude the longitude to set
     */
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
    
    /**
     * Get wind direction as compass direction
     * @return compass direction (N, NE, E, SE, S, SW, W, NW)
     */
    public String getWindDirectionCompass() {
        String[] compassDirections = {"N", "NNE", "NE", "ENE", "E", "ESE", "SE", "SSE", 
                                    "S", "SSW", "SW", "WSW", "W", "WNW", "NW", "NNW"};
        int directionIndex = (int) Math.round(windDirectionDegrees / 22.5) % 16;
        return compassDirections[directionIndex];
    }
    
    /**
     * Convert weather data to string representation
     * @return formatted string with weather information
     */
    @Override
    public String toString() {
        return String.format("WeatherData{cityName='%s', temperature=%.1f°C, condition='%s', " +
                           "humidity=%d%%, windSpeed=%.1f m/s, pressure=%.1f hPa}", 
                           cityName, temperatureCelsius, weatherCondition, 
                           humidityPercentage, windSpeedMps, pressureHpa);
    }
    
    /**
     * Check if weather data is valid
     * @return true if essential data is present, false otherwise
     */
    public boolean isValidWeatherData() {
        return cityName != null && !cityName.trim().isEmpty() &&
               weatherCondition != null && !weatherCondition.trim().isEmpty() &&
               temperatureCelsius > -100 && temperatureCelsius < 100 &&
               humidityPercentage >= 0 && humidityPercentage <= 100;
    }
}
