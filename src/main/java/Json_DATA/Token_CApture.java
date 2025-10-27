package Json_DATA;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Token_CApture {

	public static String Newman_TIC_Login_Run_Postman_Collection_CMD() {
		String token = null;
		try {
			// Command to run Newman and execute the Postman collection
			ProcessBuilder processBuilder = new ProcessBuilder("newman", "run",
					"/path/to/your_postman_collection.json");
			processBuilder.redirectErrorStream(true);

			// Start the process and capture the output
			Process process = processBuilder.start();
			BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

			String line;
			while ((line = reader.readLine()) != null) {
				System.out.println(line); // Print Newman output (useful for debugging)

				// Check for the token in the output (Assuming token is in the output)
				if (line.contains("access_token")) {
					token = extractToken(line); // Extract token from the output
				}
			}

			// Wait for the process to complete
			int exitCode = process.waitFor();
			if (exitCode == 0) {
				System.out.println("Newman collection ran successfully.");
			} else {
				System.err.println("Newman collection failed with exit code: " + exitCode);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return token; // Return the captured token
	}

	// Method to extract token from the output line
	private static String extractToken(String line) {
		// Assuming token is part of the output like: "access_token: <token_value>"
		int startIndex = line.indexOf("access_token") + "access_token: ".length();
		return line.substring(startIndex).trim();
	}

	public static void main(String[] args) {
		String token = Newman_TIC_Login_Run_Postman_Collection_CMD();
		System.out.println("Extracted Token: " + token);
	}
}
