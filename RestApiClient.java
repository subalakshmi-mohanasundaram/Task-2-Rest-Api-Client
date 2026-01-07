import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/*
 * CODTECH Internship
 * Task 2 - REST API Client
 * Domain: Java Programming
 *
 * This program consumes a public REST API
 * and displays data in a structured format.
 */

public class RestApiClient {

    public static void main(String[] args) {

        try {
            // API URL
            URL url = new URL("https://jsonplaceholder.typicode.com/users");

            // Create HTTP connection
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            // Read response
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );

            String line;
            StringBuilder response = new StringBuilder();

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            // Display raw JSON response
            System.out.println("REST API Response:\n");
            System.out.println(response.substring(0, 200) + "...");

        } catch (Exception e) {
            System.out.println("Error while calling REST API");
            e.printStackTrace();
        }
    }
}
