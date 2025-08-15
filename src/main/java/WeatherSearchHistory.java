import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Weather Search History class to store search history entries
 * Tracks user searches with timestamps for history functionality
 */
public class WeatherSearchHistory {
    
    // History entry data
    private String cityName;
    private WeatherData weatherData;
    private LocalDateTime searchTime;
    
    // Date formatter for display
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm");
    
    /**
     * Constructor for weather search history entry
     * 
     * @param cityName The city that was searched
     * @param weatherData The weather data retrieved
     * @param searchTime The time when search was performed
     */
    public WeatherSearchHistory(String cityName, WeatherData weatherData, LocalDateTime searchTime) {
        this.cityName = cityName;
        this.weatherData = weatherData;
        this.searchTime = searchTime;
    }
    
    /**
     * Get the city name that was searched
     * @return city name
     */
    public String getCityName() {
        return cityName;
    }
    
    /**
     * Set the city name
     * @param cityName the city name to set
     */
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
    
    /**
     * Get the weather data from the search
     * @return weather data object
     */
    public WeatherData getWeatherData() {
        return weatherData;
    }
    
    /**
     * Set the weather data
     * @param weatherData the weather data to set
     */
    public void setWeatherData(WeatherData weatherData) {
        this.weatherData = weatherData;
    }
    
    /**
     * Get the search timestamp
     * @return search time as LocalDateTime
     */
    public LocalDateTime getSearchTime() {
        return searchTime;
    }
    
    /**
     * Set the search timestamp
     * @param searchTime the search time to set
     */
    public void setSearchTime(LocalDateTime searchTime) {
        this.searchTime = searchTime;
    }
    
    /**
     * Get formatted search time for display
     * @return formatted time string
     */
    public String getFormattedSearchTime() {
        return searchTime.format(DISPLAY_FORMATTER);
    }
    
    /**
     * Get a summary of this search history entry
     * @return formatted summary string
     */
    public String getSearchSummary() {
        return String.format("%s - %.1f°C, %s (%s)", 
                           cityName, 
                           weatherData.getTemperatureCelsius(),
                           weatherData.getWeatherCondition(),
                           getFormattedSearchTime());
    }
    
    /**
     * Convert history entry to string representation
     * @return formatted string representation
     */
    @Override
    public String toString() {
        return String.format("WeatherSearchHistory{cityName='%s', searchTime=%s, temperature=%.1f°C}", 
                           cityName, getFormattedSearchTime(), weatherData.getTemperatureCelsius());
    }
    
    /**
     * Check if this history entry is valid
     * @return true if entry has valid data, false otherwise
     */
    public boolean isValidHistoryEntry() {
        return cityName != null && !cityName.trim().isEmpty() &&
               weatherData != null && weatherData.isValidWeatherData() &&
               searchTime != null;
    }
    
    /**
     * Compare this history entry with another for sorting
     * @param otherEntry the other history entry to compare
     * @return negative if this is older, positive if newer, 0 if same time
     */
    public int compareByTime(WeatherSearchHistory otherEntry) {
        return this.searchTime.compareTo(otherEntry.searchTime);
    }
}
