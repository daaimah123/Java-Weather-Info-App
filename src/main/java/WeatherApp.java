import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Main Weather Information Application
 * This class creates the main GUI window and handles user interactions
 */
public class WeatherApp extends JFrame {
    
    // GUI Components with meaningful names
    private JTextField cityInputField;
    private JButton searchWeatherButton;
    private JButton viewHistoryButton;
    private JButton toggleUnitsButton;
    private JLabel temperatureDisplayLabel;
    private JLabel humidityDisplayLabel;
    private JLabel windSpeedDisplayLabel;
    private JLabel weatherConditionLabel;
    private JLabel weatherIconLabel;
    private JTextArea forecastDisplayArea;
    private JPanel mainContentPanel;
    private JPanel backgroundPanel;
    
    // Application state variables
    private WeatherService weatherService;
    private List<WeatherSearchHistory> searchHistoryList;
    private boolean isUsingCelsius;
    private WeatherData currentWeatherData;
    
    // Constants for application configuration
    private static final String APPLICATION_TITLE = "Weather Information App";
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    private static final String DEFAULT_CITY = "Enter city name...";
    
    /**
     * Constructor initializes the weather application
     */
    public WeatherApp() {
        initializeApplicationComponents();
        setupUserInterface();
        configureEventHandlers();
        setApplicationDefaults();
    }
    
    /**
     * Initialize core application components and services
     */
    private void initializeApplicationComponents() {
        weatherService = new WeatherService();
        searchHistoryList = new ArrayList<>();
        isUsingCelsius = true;
        currentWeatherData = null;
    }
    
    /**
     * Set up the main user interface components
     */
    private void setupUserInterface() {
        setTitle(APPLICATION_TITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLocationRelativeTo(null);
        
        createMainLayout();
        createInputComponents();
        createDisplayComponents();
        createControlButtons();
        
        updateBackgroundBasedOnTime();
    }
    
    /**
     * Create the main layout structure
     */
    private void createMainLayout() {
        backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                paintDynamicBackground(graphics);
            }
        };
        backgroundPanel.setLayout(new BorderLayout());
        
        mainContentPanel = new JPanel(new GridBagLayout());
        mainContentPanel.setOpaque(false);
        backgroundPanel.add(mainContentPanel, BorderLayout.CENTER);
        
        add(backgroundPanel);
    }
    
    /**
     * Create input components for user interaction
     */
    private void createInputComponents() {
        GridBagConstraints layoutConstraints = new GridBagConstraints();
        
        // City input field
        cityInputField = new JTextField(DEFAULT_CITY, 20);
        cityInputField.setFont(new Font("Arial", Font.PLAIN, 14));
        cityInputField.setForeground(Color.GRAY);
        
        // Add placeholder text behavior
        cityInputField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent focusEvent) {
                if (cityInputField.getText().equals(DEFAULT_CITY)) {
                    cityInputField.setText("");
                    cityInputField.setForeground(Color.BLACK);
                }
            }
            
            public void focusLost(java.awt.event.FocusEvent focusEvent) {
                if (cityInputField.getText().isEmpty()) {
                    cityInputField.setText(DEFAULT_CITY);
                    cityInputField.setForeground(Color.GRAY);
                }
            }
        });
        
        layoutConstraints.gridx = 0;
        layoutConstraints.gridy = 0;
        layoutConstraints.gridwidth = 2;
        layoutConstraints.insets = new Insets(20, 20, 10, 20);
        mainContentPanel.add(cityInputField, layoutConstraints);
    }
    
    /**
     * Create display components for weather information
     */
    private void createDisplayComponents() {
        GridBagConstraints layoutConstraints = new GridBagConstraints();
        
        // Weather icon display
        weatherIconLabel = new JLabel();
        weatherIconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        layoutConstraints.gridx = 0;
        layoutConstraints.gridy = 1;
        layoutConstraints.gridwidth = 2;
        layoutConstraints.insets = new Insets(10, 20, 10, 20);
        mainContentPanel.add(weatherIconLabel, layoutConstraints);
        
        // Temperature display
        temperatureDisplayLabel = new JLabel("Temperature: --");
        temperatureDisplayLabel.setFont(new Font("Arial", Font.BOLD, 18));
        temperatureDisplayLabel.setForeground(Color.WHITE);
        layoutConstraints.gridy = 2;
        mainContentPanel.add(temperatureDisplayLabel, layoutConstraints);
        
        // Weather condition display
        weatherConditionLabel = new JLabel("Condition: --");
        weatherConditionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        weatherConditionLabel.setForeground(Color.WHITE);
        layoutConstraints.gridy = 3;
        mainContentPanel.add(weatherConditionLabel, layoutConstraints);
        
        // Humidity display
        humidityDisplayLabel = new JLabel("Humidity: --");
        humidityDisplayLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        humidityDisplayLabel.setForeground(Color.WHITE);
        layoutConstraints.gridy = 4;
        mainContentPanel.add(humidityDisplayLabel, layoutConstraints);
        
        // Wind speed display
        windSpeedDisplayLabel = new JLabel("Wind Speed: --");
        windSpeedDisplayLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        windSpeedDisplayLabel.setForeground(Color.WHITE);
        layoutConstraints.gridy = 5;
        mainContentPanel.add(windSpeedDisplayLabel, layoutConstraints);
        
        // Forecast display area
        forecastDisplayArea = new JTextArea(5, 40);
        forecastDisplayArea.setEditable(false);
        forecastDisplayArea.setFont(new Font("Arial", Font.PLAIN, 12));
        forecastDisplayArea.setBorder(BorderFactory.createTitledBorder("5-Day Forecast"));
        JScrollPane forecastScrollPane = new JScrollPane(forecastDisplayArea);
        layoutConstraints.gridy = 6;
        layoutConstraints.insets = new Insets(20, 20, 10, 20);
        mainContentPanel.add(forecastScrollPane, layoutConstraints);
    }
    
    /**
     * Create control buttons for user actions
     */
    private void createControlButtons() {
        GridBagConstraints layoutConstraints = new GridBagConstraints();
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setOpaque(false);
        
        // Search weather button
        searchWeatherButton = new JButton("Get Weather");
        searchWeatherButton.setFont(new Font("Arial", Font.BOLD, 14));
        searchWeatherButton.setBackground(new Color(70, 130, 180));
        searchWeatherButton.setForeground(Color.BLACK);
        buttonPanel.add(searchWeatherButton);
        
        // Toggle units button
        toggleUnitsButton = new JButton("Switch to °F");
        toggleUnitsButton.setFont(new Font("Arial", Font.PLAIN, 12));
        toggleUnitsButton.setBackground(new Color(100, 149, 237));
        toggleUnitsButton.setForeground(Color.BLACK);
        buttonPanel.add(toggleUnitsButton);
        
        // View history button
        viewHistoryButton = new JButton("View History");
        viewHistoryButton.setFont(new Font("Arial", Font.PLAIN, 12));
        viewHistoryButton.setBackground(new Color(60, 179, 113));
        viewHistoryButton.setForeground(Color.BLACK);
        buttonPanel.add(viewHistoryButton);
        
        layoutConstraints.gridx = 0;
        layoutConstraints.gridy = 7;
        layoutConstraints.gridwidth = 2;
        layoutConstraints.insets = new Insets(20, 20, 20, 20);
        mainContentPanel.add(buttonPanel, layoutConstraints);
    }
    
    /**
     * Configure event handlers for user interactions
     */
    private void configureEventHandlers() {
        // Search weather button action
        searchWeatherButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                performWeatherSearch();
            }
        });
        
        // Toggle units button action
        toggleUnitsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                toggleTemperatureUnits();
            }
        });
        
        // View history button action
        viewHistoryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                displaySearchHistory();
            }
        });
        
        // Enter key support for city input
        cityInputField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                performWeatherSearch();
            }
        });
    }
    
    /**
     * Set default application state
     */
    private void setApplicationDefaults() {
        isUsingCelsius = true;
        updateBackgroundBasedOnTime();
    }
    
    /**
     * Perform weather search for the entered city
     */
    private void performWeatherSearch() {
        String cityName = cityInputField.getText().trim();
        
        // Validate user input
        if (cityName.isEmpty() || cityName.equals(DEFAULT_CITY)) {
            showErrorMessage("Please enter a valid city name.");
            return;
        }
        
        // Show loading state
        searchWeatherButton.setText("Loading...");
        searchWeatherButton.setEnabled(false);
        
        // Perform weather search in background thread
        SwingWorker<WeatherData, Void> weatherSearchWorker = new SwingWorker<WeatherData, Void>() {
            @Override
            protected WeatherData doInBackground() throws Exception {
                return weatherService.getCurrentWeather(cityName);
            }
            
            @Override
            protected void done() {
                try {
                    WeatherData weatherData = get();
                    if (weatherData != null) {
                        currentWeatherData = weatherData;
                        updateWeatherDisplay(weatherData);
                        addToSearchHistory(cityName, weatherData);
                        updateBackgroundBasedOnWeather(weatherData);
                    } else {
                        showErrorMessage("Unable to fetch weather data. Please check the city name and try again.");
                    }
                } catch (Exception exception) {
                    showErrorMessage("Error occurred while fetching weather data: " + exception.getMessage());
                } finally {
                    searchWeatherButton.setText("Get Weather");
                    searchWeatherButton.setEnabled(true);
                }
            }
        };
        
        weatherSearchWorker.execute();
    }
    
    /**
     * Update the weather display with fetched data
     */
    private void updateWeatherDisplay(WeatherData weatherData) {
        // Update temperature display
        double temperature = isUsingCelsius ? weatherData.getTemperatureCelsius() : weatherData.getTemperatureFahrenheit();
        String temperatureUnit = isUsingCelsius ? "°C" : "°F";
        temperatureDisplayLabel.setText(String.format("Temperature: %.1f%s", temperature, temperatureUnit));
        
        // Update weather condition
        weatherConditionLabel.setText("Condition: " + weatherData.getWeatherCondition());
        
        // Update humidity
        humidityDisplayLabel.setText("Humidity: " + weatherData.getHumidityPercentage() + "%");
        
        // Update wind speed
        double windSpeed = isUsingCelsius ? weatherData.getWindSpeedKmh() : weatherData.getWindSpeedMph();
        String windUnit = isUsingCelsius ? "km/h" : "mph";
        windSpeedDisplayLabel.setText(String.format("Wind Speed: %.1f %s", windSpeed, windUnit));
        
        // Update weather icon
        updateWeatherIcon(weatherData.getWeatherCondition());
        
        // Update forecast
        updateForecastDisplay(weatherData);
    }
    
    /**
     * Update weather icon based on conditions
     */
    private void updateWeatherIcon(String weatherCondition) {
        String iconText = getWeatherIconText(weatherCondition);
        weatherIconLabel.setText(iconText);
        weatherIconLabel.setFont(new Font("Arial", Font.PLAIN, 48));
        weatherIconLabel.setForeground(Color.YELLOW);
    }
    
    /**
     * Get appropriate icon text for weather condition
     */
    private String getWeatherIconText(String condition) {
        String lowerCondition = condition.toLowerCase();
        
        if (lowerCondition.contains("clear") || lowerCondition.contains("sunny")) {
            return "☀";
        } else if (lowerCondition.contains("cloud")) {
            return "☁";
        } else if (lowerCondition.contains("rain")) {
            return "🌧";
        } else if (lowerCondition.contains("snow")) {
            return "❄";
        } else if (lowerCondition.contains("storm") || lowerCondition.contains("thunder")) {
            return "⛈";
        } else if (lowerCondition.contains("fog") || lowerCondition.contains("mist")) {
            return "🌫";
        } else {
            return "🌤";
        }
    }
    
    /**
     * Update forecast display area
     */
    private void updateForecastDisplay(WeatherData weatherData) {
        StringBuilder forecastText = new StringBuilder();
        forecastText.append("5-Day Weather Forecast for ").append(weatherData.getCityName()).append(":\n\n");
        
        // Generate sample forecast data
        String[] days = {"Tomorrow", "Day 2", "Day 3", "Day 4", "Day 5"};
        for (int dayIndex = 0; dayIndex < days.length; dayIndex++) {
            double forecastTemp = weatherData.getTemperatureCelsius() + (Math.random() * 10 - 5);
            if (!isUsingCelsius) {
                forecastTemp = forecastTemp * 9/5 + 32;
            }
            String unit = isUsingCelsius ? "°C" : "°F";
            
            forecastText.append(days[dayIndex]).append(": ")
                       .append(String.format("%.1f%s", forecastTemp, unit))
                       .append(" - ").append(weatherData.getWeatherCondition())
                       .append("\n");
        }
        
        forecastDisplayArea.setText(forecastText.toString());
    }
    
    /**
     * Toggle between Celsius and Fahrenheit units
     */
    private void toggleTemperatureUnits() {
        isUsingCelsius = !isUsingCelsius;
        toggleUnitsButton.setText(isUsingCelsius ? "Switch to °F" : "Switch to °C");
        
        // Update display if weather data is available
        if (currentWeatherData != null) {
            updateWeatherDisplay(currentWeatherData);
        }
    }
    
    /**
     * Add search to history tracking
     */
    private void addToSearchHistory(String cityName, WeatherData weatherData) {
        LocalDateTime searchTime = LocalDateTime.now();
        WeatherSearchHistory historyEntry = new WeatherSearchHistory(cityName, weatherData, searchTime);
        searchHistoryList.add(0, historyEntry); // Add to beginning of list
        
        // Keep only last 10 searches
        if (searchHistoryList.size() > 10) {
            searchHistoryList = searchHistoryList.subList(0, 10);
        }
    }
    
    /**
     * Display search history in a dialog
     */
    private void displaySearchHistory() {
        if (searchHistoryList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No search history available.", "Search History", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder historyText = new StringBuilder();
        historyText.append("Recent Weather Searches:\n\n");
        
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm");
        
        for (WeatherSearchHistory historyEntry : searchHistoryList) {
            historyText.append("City: ").append(historyEntry.getCityName()).append("\n");
            historyText.append("Temperature: ").append(String.format("%.1f°C", historyEntry.getWeatherData().getTemperatureCelsius())).append("\n");
            historyText.append("Condition: ").append(historyEntry.getWeatherData().getWeatherCondition()).append("\n");
            historyText.append("Search Time: ").append(historyEntry.getSearchTime().format(timeFormatter)).append("\n");
            historyText.append("─────────────────────────────────\n");
        }
        
        JTextArea historyDisplayArea = new JTextArea(historyText.toString());
        historyDisplayArea.setEditable(false);
        historyDisplayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane historyScrollPane = new JScrollPane(historyDisplayArea);
        historyScrollPane.setPreferredSize(new Dimension(400, 300));
        
        JOptionPane.showMessageDialog(this, historyScrollPane, "Search History", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Paint dynamic background based on time of day
     */
    private void paintDynamicBackground(Graphics graphics) {
        Graphics2D graphics2d = (Graphics2D) graphics;
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        
        // Get current hour to determine background
        int currentHour = LocalDateTime.now().getHour();
        
        Color topColor, bottomColor;
        
        if (currentHour >= 6 && currentHour < 12) {
            // Morning - light blue to white
            topColor = new Color(135, 206, 250);
            bottomColor = new Color(255, 255, 255);
        } else if (currentHour >= 12 && currentHour < 18) {
            // Afternoon - blue to light blue
            topColor = new Color(70, 130, 180);
            bottomColor = new Color(135, 206, 250);
        } else if (currentHour >= 18 && currentHour < 21) {
            // Evening - orange to purple
            topColor = new Color(255, 140, 0);
            bottomColor = new Color(128, 0, 128);
        } else {
            // Night - dark blue to black
            topColor = new Color(25, 25, 112);
            bottomColor = new Color(0, 0, 0);
        }
        
        GradientPaint backgroundGradient = new GradientPaint(0, 0, topColor, 0, panelHeight, bottomColor);
        graphics2d.setPaint(backgroundGradient);
        graphics2d.fillRect(0, 0, panelWidth, panelHeight);
    }
    
    /**
     * Update background based on current time
     */
    private void updateBackgroundBasedOnTime() {
        repaint();
    }
    
    /**
     * Update background based on weather conditions
     */
    private void updateBackgroundBasedOnWeather(WeatherData weatherData) {
        // This method can be enhanced to change background based on weather
        // For now, it maintains time-based background
        updateBackgroundBasedOnTime();
    }
    
    /**
     * Show error message to user
     */
    private void showErrorMessage(String errorMessage) {
        JOptionPane.showMessageDialog(this, errorMessage, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Main method to start the application
     */
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception exception) {
            System.err.println("Could not set system look and feel: " + exception.getMessage());
        }
        
        // Create and display the application
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new WeatherApp().setVisible(true);
            }
        });
    }
}
