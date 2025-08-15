# Java Weather Information App
A comprehensive Java Weather GUI application that provides real-time weather information using the OpenWeatherMap API. This application demonstrates API integration, GUI development with Java Swing, error handling, and user-friendly interface design.

![weather info app](https://github.com/user-attachments/assets/165df9cc-b355-45e1-bfe4-c9aa85b5204d)


## Features

### Core Functionality
- **Real-time Weather Data**: Fetches current weather information from OpenWeatherMap API
- **User-friendly GUI**: Clean, intuitive interface built with Java Swing
- **Location Input**: Support for city name input with validation
- **Comprehensive Weather Display**: Shows temperature, humidity, wind speed, and weather conditions

### Advanced Features
- **Weather Icons**: Visual representation of weather conditions using Unicode symbols
- **5-Day Forecast**: Extended weather forecast display
- **Unit Conversion**: Toggle between Celsius/Fahrenheit and km/h/mph
- **Search History**: Track recent weather searches with timestamps
- **Dynamic Backgrounds**: Time-based background gradients (morning, afternoon, evening, night)
- **Error Handling**: Robust error handling for invalid inputs and API failures

## Requirements
- Java 11 or higher
- Internet connection for API access
- Maven 3.6+ (for building from source)
- OpenWeatherMap API key (free registration at https://openweathermap.org/api)

## Installation and Setup
These instructions assume there is an existing repo and the README consumer has this project cloned locally.

### Step 1: API Key Configuration

1. Sign up for a free API key at [OpenWeatherMap](https://openweathermap.org/api)
2. Open `src/main/java/WeatherService.java`
3. Replace `YOUR_API_KEY_HERE` with your actual API key:

```java
private static final String API_KEY = "your_actual_api_key_here";
```

### Step 2: Build the Application

```bash
# Using Maven
mvn clean compile package
# This will create a JAR file in the target directory
```

### Step 4: Run the Application

```bash
# Method 1: Run directly with Maven
mvn exec:java -Dexec.mainClass="WeatherApp"

# Method 2: Run the compiled JAR
java -cp "target/weather-information-app-1.0.0.jar:target/lib/*" WeatherApp

# Method 3: From IDE
# Open the project in your IDE and run the WeatherApp.java main method

```

## Usage Guide

#### Basic Features
1. **Launch the Application**: Run the WeatherApp main class
2. **Enter City Name**: Type a city name in the input field
3. **Get Weather**: Click "Get Weather" button or press Enter
4. **View Results**: Weather information will be displayed with appropriate icons

#### Unit Conversion
- Click "Switch to °F" to toggle between Celsius and Fahrenheit
- Wind speed automatically converts between km/h and mph

#### Search History
- Click "View History" to see your recent searches
- History includes timestamps and weather conditions
- Stores up to 10 recent searches

#### Dynamic Backgrounds
- Background changes automatically based on time of day:
  - **Morning (6 AM - 12 PM)**: Light blue to white gradient
  - **Afternoon (12 PM - 6 PM)**: Blue to light blue gradient
  - **Evening (6 PM - 9 PM)**: Orange to purple gradient
  - **Night (9 PM - 6 AM)**: Dark blue to black gradient

## Application Architecture

#### WeatherApp.java
- **Purpose**: Main application class and GUI controller
- **Key Methods**:
  - `setupUserInterface()`: Creates and configures GUI components
  - `performWeatherSearch()`: Handles weather data retrieval
  - `updateWeatherDisplay()`: Updates GUI with weather information
  - `paintDynamicBackground()`: Renders time-based backgrounds

#### WeatherService.java
- **Purpose**: Handles API integration and HTTP requests
- **Key Methods**:
  - `getCurrentWeather(String cityName)`: Fetches current weather data
  - `makeHttpRequest(String url)`: Performs HTTP requests to API
  - `parseWeatherDataFromJson(String json)`: Parses API response

#### WeatherData.java
- **Purpose**: Data model for weather information
- **Key Features**:
  - Stores all weather parameters (temperature, humidity, wind, etc.)
  - Provides unit conversion methods
  - Includes data validation methods

#### WeatherSearchHistory.java
- **Purpose**: Manages search history functionality
- **Key Features**:
  - Stores search entries with timestamps
  - Provides formatted display methods
  - Supports history validation and comparison

### Design Patterns Used
- **Model-View-Controller (MVC)**: Separation of data, presentation, and logic
- **Observer Pattern**: GUI event handling
- **Factory Pattern**: Weather data creation from API responses

## Error Handling
The application includes comprehensive error handling for:

### Input Validation
- Empty or invalid city names
- Special characters and formatting issues
- Placeholder text handling

### API Errors
- Network connectivity issues
- Invalid API responses
- Rate limiting and timeout handling
- Invalid API keys

### Data Processing Errors
- JSON parsing failures
- Missing data fields
- Invalid data ranges

### User Feedback
- Clear error messages in dialog boxes
- Loading states during API calls
- Graceful degradation for missing features

## Testing

### Manual Testing Checklist
- [ ] Application launches successfully
- [ ] City input accepts valid city names
- [ ] Weather data displays correctly
- [ ] Unit conversion works properly
- [ ] Search history functions correctly
- [ ] Error handling works for invalid inputs
- [ ] Dynamic background changes with time
- [ ] All buttons and interactions work

### Test Cases
1. **Valid City Search**: Enter "London" and verify weather data appears
2. **Invalid City Search**: Enter "InvalidCityName123" and verify error message
3. **Unit Conversion**: Toggle units and verify temperature/wind speed changes
4. **History Functionality**: Perform multiple searches and check history
5. **Error Scenarios**: Test with no internet connection

## Troubleshooting

#### "API Key Error"
- **Cause**: Invalid or missing API key
- **Solution**: Verify API key in WeatherService.java is correct and active

#### "Network Error"
- **Cause**: No internet connection or API server issues
- **Solution**: Check internet connection and try again

#### "City Not Found"
- **Cause**: Invalid city name or spelling
- **Solution**: Check city name spelling and try common variations

#### "Application Won't Start"
- **Cause**: Missing Java version or dependencies
- **Solution**: Ensure Java 11+ is installed and all dependencies are available

### Debug Mode
To enable debug output, add this JVM argument when running:

```bash
java -Djava.util.logging.level=ALL -cp "target/weather-information-app-1.0.0.jar:target/lib/*" WeatherApp
```

## Implementation Details

### API Integration
- Uses OpenWeatherMap Current Weather API
- Implements proper HTTP request handling with timeouts
- Includes retry logic for failed requests
- Handles JSON response parsing with error checking

### GUI Design Principles
- **Responsive Layout**: Uses GridBagLayout for flexible component arrangement
- **User Experience**: Placeholder text, loading states, and clear feedback
- **Accessibility**: Proper color contrast and keyboard navigation support
- **Visual Hierarchy**: Clear information organization and typography

### Performance Considerations
- **Background Threading**: API calls don't block the GUI
- **Efficient Updates**: Only updates changed components
- **Memory Management**: Proper resource cleanup and limited history storage

## Future Enhancements
- **Location Services**: GPS-based location detection
- **Weather Maps**: Integration with weather map APIs
- **Notifications**: Weather alerts and notifications
- **Themes**: Multiple UI themes and customization options
- **Export Features**: Save weather data to files
- **Multiple Locations**: Support for multiple saved locations
- **Caching**: Local caching of weather data
- **Offline Mode**: Basic functionality without internet
- **Configuration**: External configuration file support
- **Logging**: Comprehensive logging system
- **Testing**: Automated unit and integration tests

## Development Proficiencies Demonstrated
This project demonstrates proficiency in:

### Java Programming Concepts
- Object-oriented programming principles
- Exception handling and error management
- File I/O and network programming
- GUI development with Swing
- JSON data processing

### Software Engineering Practices
- Code organization and structure
- Documentation and commenting
- Error handling strategies
- User interface design
- API integration patterns

### Problem-Solving Skills
- Requirements analysis and implementation
- Debugging and troubleshooting
- Performance optimization
- User experience considerations

## Credits and References

### APIs Used
- [OpenWeatherMap API](https://openweathermap.org/api) - Weather data provider

### Libraries and Dependencies
- **org.json**: JSON processing library
- **Java Swing**: GUI framework
- **Java HTTP Client**: Network communication

### Development Tools
- **Maven**: Build and dependency management
- **Java 11**: Programming language and runtime
