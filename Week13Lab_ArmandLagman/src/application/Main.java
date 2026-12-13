
package application;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

import java.util.List;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {

            // Create a GridPane layout for the interface
            GridPane root = new GridPane();

            // Set spacing between rows and columns
            root.setHgap(10);
            root.setVgap(10);

            // Add padding around the layout
            root.setPadding(new Insets(20));

            // Align all components to the center
            root.setAlignment(Pos.CENTER);

            // Create the title and labels
            Label titleLabel = new Label("Lotto Number Generator");
            Label minLabel = new Label("Minimum Number:");
            Label maxLabel = new Label("Maximum Number:");
            Label countLabel = new Label("Quantity of Numbers:");

            // Create text fields with default values
            TextField minField = new TextField("0");
            TextField maxField = new TextField("100");
            TextField countField = new TextField("6");

            // Create the button to generate lottery numbers
            Button generateButton = new Button("Generate Numbers");

            // Create a label to display the generated results
            Label resultLabel = new Label("Results will appear here");

            // Create an object of LottoHashTable to store lottery results
            LottoHashTable lottoHashTable = new LottoHashTable();

            // Create an object of LottoResultDAO to save results in MySQL
            LottoResultDAO lottoDAO = new LottoResultDAO();

            // Set an action when the Generate button is clicked
            generateButton.setOnAction(e -> {
                try {

                    // Get the values entered by the user
                    int min = Integer.parseInt(minField.getText());
                    int max = Integer.parseInt(maxField.getText());
                    int count = Integer.parseInt(countField.getText());

                    // Check that the numbers are within the allowed range
                    if (min < 0 || max > 100 || min > max) {
                        throw new IllegalArgumentException(
                            "Numbers must be between 0 and 100."
                        );
                    }

                    // Check that the quantity is valid
                    if (count <= 0 || count > (max - min + 1)) {
                        throw new IllegalArgumentException(
                            "Invalid quantity of lottery numbers."
                        );
                    }

                    // Disable the button while the five threads are running
                    generateButton.setDisable(true);

                    // Create an array to store the five lottery results
                    String[] results = new String[5];

                    // Track how many threads have completed
                    int[] completedRuns = {0};

                    // Clear the previous lottery results
                    resultLabel.setText("");

                    // Create 5 separate threads for lottery generation
                    for (int i = 1; i <= 5; i++) {

                        // Store the current run number
                        int runNumber = i;

                        // Create a new thread
                        Thread lottoThread = new Thread(() -> {

                            // Generate unique lottery numbers
                            List<Integer> lottoNumbers =
                                RandomNos.generateLottoNumbers(count, min, max);

                            // Store the generated numbers in the Hashtable
                            lottoHashTable.addResult(runNumber, lottoNumbers);

                            // Save the generated lottery numbers into MySQL
                            lottoDAO.saveResult(runNumber, lottoNumbers);

                            // Update the JavaFX interface safely
                            Platform.runLater(() -> {

                                // Retrieve the lottery numbers from the Hashtable
                                List<Integer> storedNumbers =
                                    lottoHashTable.getResult(runNumber);

                                // Store each result in its correct position
                                results[runNumber - 1] =
                                    "Run " + runNumber + ": " + storedNumbers;

                                // Count the completed threads
                                completedRuns[0]++;

                                // Display results once all five threads finish
                                if (completedRuns[0] == 5) {

                                    // Display results in numerical order
                                    resultLabel.setText(
                                        String.join("\n", results)
                                    );

                                    // Enable the Generate button again
                                    generateButton.setDisable(false);
                                }
                            });
                        });

                        // Give the thread a name
                        lottoThread.setName("Lotto-Thread-" + runNumber);

                        // Start the thread
                        lottoThread.start();
                    }

                } catch (NumberFormatException ex) {

                    // Display an error if the user enters something other than a number
                    resultLabel.setText("Please enter valid numbers.");

                } catch (IllegalArgumentException ex) {

                    // Display an error if the entered values are invalid
                    resultLabel.setText("Error: " + ex.getMessage());
                }
            });

            // Add the title to the first row
            root.add(titleLabel, 0, 0, 2, 1);

            // Add the minimum number label and text field
            root.add(minLabel, 0, 1);
            root.add(minField, 1, 1);

            // Add the maximum number label and text field
            root.add(maxLabel, 0, 2);
            root.add(maxField, 1, 2);

            // Add the quantity label and text field
            root.add(countLabel, 0, 3);
            root.add(countField, 1, 3);

            // Add the Generate button
            root.add(generateButton, 1, 4);

            // Add the results label at the bottom
            root.add(resultLabel, 0, 5, 2, 1);

            // Create the scene with the GridPane layout
            Scene scene = new Scene(root, 550, 400);

            // Set the window title
            primaryStage.setTitle("Lotto Number Generator");

            // Display the scene in the application window
            primaryStage.setScene(scene);

            // Show the application
            primaryStage.show();

        } catch (Exception e) {

            // Display any errors that occur
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        // Launch the JavaFX application
        launch(args);
    }
}
