
package application;

import java.util.Hashtable;
import java.util.List;

public class LottoHashTable {

    // Create a Hashtable to store lottery results
    private Hashtable<Integer, List<Integer>> lottoResults;

    // Constructor to initialize the Hashtable
    public LottoHashTable() {
        lottoResults = new Hashtable<>();
    }

    // Store a lottery result using its run number as the key
    public void addResult(int runNumber, List<Integer> numbers) {
        lottoResults.put(runNumber, numbers);
    }

    // Retrieve lottery numbers using the run number
    public List<Integer> getResult(int runNumber) {
        return lottoResults.get(runNumber);
    }

    // Display all stored lottery results
    public void displayResults() {
        for (Integer runNumber : lottoResults.keySet()) {
            System.out.println(
                "Run " + runNumber + ": " + lottoResults.get(runNumber)
            );
        }
    }
}
