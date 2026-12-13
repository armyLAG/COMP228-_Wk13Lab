
package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class LottoResultDAO {

    // Save lottery results into the database
    public void saveResult(int runNumber, List<Integer> numbers) {

        // SQL statement to insert lottery results
        String sql = "INSERT INTO lotto_results (run_number, lotto_numbers) VALUES (?, ?)";

        // Connect to the database and execute the SQL statement
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            // Set the lottery run number
            statement.setInt(1, runNumber);

            // Convert the list of numbers into a string and store it
            statement.setString(2, numbers.toString());

            // Execute the insert statement
            statement.executeUpdate();

            System.out.println("Lottery results saved successfully!");

        } catch (SQLException e) {

            // Display an error if saving fails
            System.err.println("Error saving lottery results: " + e.getMessage());
        }
    }
}
