import java.util.Random;
import javafx.animation.PauseTransition;
import javafx.animation.RotateTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;
import javafx.util.Duration;

public class EcoLife_Solutions extends Application {

    private Label cityHeader;
    private Label tempLabel;
    private Label conditionLabel;
    private Label gardenLabel;
    private Label aqiLabel;
    private Label waterLabel;
    private Polygon leafShape;
    private HBox forecastBox;

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root-pane");

        // --- TOP SECTION ---
        VBox topContainer = new VBox(10);
        topContainer.setPadding(new Insets(15));
        topContainer.setAlignment(Pos.CENTER);

        Label brandLabel = new Label("EcoLife Solutions");
        brandLabel.getStyleClass().add("brand-label");

        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER);
        TextField cityInput = new TextField();
        cityInput.setPromptText("Enter Your Community");
        cityInput.getStyleClass().add("text-field");

        Button refreshBtn = new Button("Check Weather");
        refreshBtn.getStyleClass().add("action-button");

        // Requirement: Disable Refresh if empty
        refreshBtn.disableProperty().bind(cityInput.textProperty().isEmpty());

        searchBox.getChildren().addAll(cityInput, refreshBtn);
        
        cityHeader = new Label("Ready to Grow?");
        cityHeader.getStyleClass().add("city-header");

        topContainer.getChildren().addAll(brandLabel, searchBox, cityHeader);
        root.setTop(topContainer);

        // --- CENTER SECTION ---
        VBox centerContainer = new VBox(15);
        centerContainer.setAlignment(Pos.CENTER);
        centerContainer.setPadding(new Insets(20));

        tempLabel = new Label("--°C");
        tempLabel.getStyleClass().add("temp-display");

        conditionLabel = new Label("No Data");
        conditionLabel.getStyleClass().add("condition-label");

        // Shape: Stylized Leaf
        leafShape = new Polygon();
        leafShape.getPoints().addAll(
            25.0, 0.0,   // Top Tip
            50.0, 30.0,  // Right Wide
            25.0, 80.0,  // Bottom Tip
            0.0, 30.0    // Left Wide
        );
        leafShape.setFill(Color.web("#66BB6A")); // Soft Green

        // Eco Specifics: Gardening & Environment Grid
        GridPane statsGrid = new GridPane();
        statsGrid.setHgap(20);
        statsGrid.setVgap(10);
        statsGrid.setAlignment(Pos.CENTER);

        gardenLabel = new Label("Garden: --");
        aqiLabel = new Label("Air Quality: --");
        waterLabel = new Label("Water: --");

        gardenLabel.getStyleClass().add("stat-label");
        aqiLabel.getStyleClass().add("stat-label");
        waterLabel.getStyleClass().add("stat-label");

        statsGrid.add(gardenLabel, 0, 0);
        statsGrid.add(aqiLabel, 1, 0);
        statsGrid.add(waterLabel, 0, 1, 2, 1);

        centerContainer.getChildren().addAll(leafShape, tempLabel, conditionLabel, statsGrid);
        root.setCenter(centerContainer);

        // --- BOTTOM SECTION ---
        forecastBox = new HBox(20);
        forecastBox.setPadding(new Insets(15));
        forecastBox.setAlignment(Pos.CENTER);
        forecastBox.getStyleClass().add("forecast-container");

        // Initial placeholder
        forecastBox.getChildren().add(new Label("Enter community to sync"));
        root.setBottom(forecastBox);

        // --- ACTION ---
        refreshBtn.setOnAction(e -> updateWeather(cityInput.getText()));

        Scene scene = new Scene(root, 400, 600);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        primaryStage.setTitle("EcoLife Solutions");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createForecastCard(String time, String temp, String cond) {
        VBox card = new VBox(5);
        card.setAlignment(Pos.CENTER);
        card.getStyleClass().add("forecast-card");
        card.getChildren().addAll(new Label(time), new Label(temp), new Label(cond));
        return card;
    }

    private void updateWeather(String city) {
        if (city == null || city.trim().isEmpty()) return;

        // 1. Set Loading State
        cityHeader.setText("Connecting to Nature...");
        conditionLabel.setText("Sensing...");
        tempLabel.setText("--");
        gardenLabel.setText("Garden: --");
        aqiLabel.setText("Air Quality: --");
        waterLabel.setText("Water: --");
        forecastBox.getChildren().clear();
        forecastBox.getChildren().add(new Label("Loading..."));

        // 2. Simulate Network Delay (1.5 seconds)
        PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
        pause.setOnFinished(e -> generateSimulatedData(city));
        pause.play();
    }

    private void generateSimulatedData(String city) {
        // Use city hash to make data consistent for the same city name
        Random rand = new Random(city.toLowerCase().hashCode());

        cityHeader.setText("Community: " + city);
        
        // Generate Temp (10 to 30 for pleasant eco feel usually, but random)
        int temp = 10 + rand.nextInt(25);
        tempLabel.setText(temp + "°C");

        // Generate Condition
        String[] conditions = {"Sunny", "Light Rain", "Partly Cloudy", "Breezy", "Morning Dew"};
        conditionLabel.setText(conditions[rand.nextInt(conditions.length)]);

        // Generate Metrics
        String[] gardenTips = {"Great for Planting", "Add Mulch", "Cover Plants", "Harvest Time"};
        gardenLabel.setText("Garden: " + gardenTips[rand.nextInt(gardenTips.length)]);

        int aqi = rand.nextInt(50); // Usually good in eco dreams
        aqiLabel.setText("AQI: " + aqi + " (Good)");

        String[] waterTips = {"Collect Rainwater", "Water Deeply", "No Water Needed", "Check Soil"};
        waterLabel.setText("Water: " + waterTips[rand.nextInt(waterTips.length)]);

        // Animation: Gentle Sway (Wind blowing the leaf)
        RotateTransition rt = new RotateTransition(Duration.millis(2000), leafShape);
        rt.setByAngle(15);
        rt.setCycleCount(4);
        rt.setAutoReverse(true);
        rt.play();

        // Generate Forecast
        forecastBox.getChildren().clear();
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        String[] weathers = {"Sun", "Rain", "Cloud", "Wind"};
        
        int startDay = Math.abs(rand.nextInt(7));
        for (int i = 1; i <= 3; i++) {
            String day = days[(startDay + i) % 7];
            String fTemp = (temp - 2 + rand.nextInt(5)) + "°C";
            String fCond = weathers[rand.nextInt(weathers.length)];
            forecastBox.getChildren().add(createForecastCard(day, fTemp, fCond));
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}