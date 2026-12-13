
package application;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RandomNos {

    // Generates unique lottery numbers based on the given count, minimum and maximum
    public static List<Integer> generateLottoNumbers(int count, int min, int max) {

        // Check if the input values are valid
        if (count <= 0 || min > max || (max - min + 1) < count) {
            throw new IllegalArgumentException("Invalid parameters for lotto number generation.");
        }

        // Create a SecureRandom object to generate random numbers
        SecureRandom secureRandom = new SecureRandom();

        // Create a list to store all available numbers
        List<Integer> availableNumbers = new ArrayList<>();

        // Add every number from the minimum to the maximum into the list
        for (int i = min; i <= max; i++) {
            availableNumbers.add(i);
        }

        // Shuffle the list randomly using SecureRandom
        Collections.shuffle(availableNumbers, secureRandom);

        // Create another list to store the selected lottery numbers
        List<Integer> selectedNumbers = new ArrayList<>();

        // Select the first 'count' numbers from the shuffled list
        for (int i = 0; i < count; i++) {
            selectedNumbers.add(availableNumbers.get(i));
        }

        // Sort the selected numbers in ascending order
        Collections.sort(selectedNumbers);

        // Return the generated lottery numbers
        return selectedNumbers;
    }

    public static void main(String[] args) {

        // Set the number of lottery numbers to generate
        int numberOfLottoNumbers = 6;

        // Set the minimum and maximum lottery numbers
        int minNumber = 0;
        int maxNumber = 100;

        try {
            // Generate the lottery numbers
            List<Integer> lottoNumbers = generateLottoNumbers(
                numberOfLottoNumbers, minNumber, maxNumber
            );

            // Display the generated numbers in the console
            System.out.println("Securely generated Lotto Numbers: " + lottoNumbers);

        } catch (IllegalArgumentException e) {

            // Display an error message if the input values are invalid
            System.err.println("Error: " + e.getMessage());
        }
    }
}
