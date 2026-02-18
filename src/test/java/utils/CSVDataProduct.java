package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVDataProduct {
    public static Object[][] readCSV(String filePath) {
        List<Object[]> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                // Skip header baris pertama
                if (isHeader) {
                    isHeader = false;
                    continue;
                }


                String[] values = line.split(";");


                if (values.length > 0) {
                    data.add(values);
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
            e.printStackTrace();
        }

        // Convert List ke Array 2D
        return data.toArray(new Object[data.size()][]);
    }

    /**
     * Versi khusus untuk data item
     */
    public static Object[][] getProductData() {
        String csvFile = "src/test/resources/testdata/product_data.csv";
        return readCSV(csvFile);
    }
}
