package Json_DATA;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.PageFactory;

import Resource.Base;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Fetch_Json_response extends Base {

	public WebDriver driver;

	public Fetch_Json_response(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

	public void Media_URL() {

		ChromeOptions options = new ChromeOptions();
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/apps/edit-profile");
//		driver.get("https://yopmail.com/en/");

		driver.close();
	}

	public void runPostmanCollection() {
		try {
			ProcessBuilder processBuilder = new ProcessBuilder("newman", "run",
					"D:\\manual\\testing_Images\\Training_Center_Staging.postman_collection.json");
			processBuilder.inheritIO(); // To display the command output in the console
			Process process = processBuilder.start();
			int exitCode = process.waitFor();
			if (exitCode == 0) {
				System.out.println("Postman collection executed successfully.");
			} else {
				System.out.println("Postman collection execution failed.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

//	 ===================== modify exited Postman Collection ================

	public void Modify_TIC_Login_Collection() throws JSONException, IOException {
		String postmanCollectionPath = "C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_New_Automation\\Training_Center_Staging.postman_collection.json";
        String content = new String(Files.readAllBytes(Paths.get(postmanCollectionPath)));
        JSONObject postmanCollection = new JSONObject(content);

        // Example Bearer Token (dynamic token can be added here)
        System.out.println("Token use in postman collection" + GetSiteResponsetoken());
        String bearerToken = GetSiteResponsetoken();
        
        // Example base URL for repetitive URLs
        String baseUrl = "http://192.168.11.55:8091/api/v1/development/training-center/applications/store";
        
        String[] jsonIds = {GetTIC_ID(), Get_Classroom_ID(), Get_Laboraty_ID(), Get_Washroom_ID()};
        
        // Step 2: Modify each request in the collection
        JSONArray itemArray = postmanCollection.getJSONArray("item");  // Access the requests

        for (int i = 0; i < itemArray.length(); i++) {
            JSONObject requestObject = itemArray.getJSONObject(i);
            JSONObject requestDetails = requestObject.getJSONObject("request");

            // Step 3: Modify the URL for each request
            String[] id = jsonIds;  // Use dynamic or repetitive ID logic here
            String updatedUrl = baseUrl + id;
            requestDetails.getJSONObject("url").put("raw", updatedUrl);  // Update the URL
            
            // Step 4: Add Bearer token to the headers
            JSONArray headers = requestDetails.getJSONArray("header");
            boolean tokenFound = false;
            
            // Search for an existing Authorization header
            for (int j = 0; j < headers.length(); j++) {
                JSONObject header = headers.getJSONObject(j);
                if (header.getString("key").equalsIgnoreCase("Authorization")) {
                    header.put("value", "Bearer " + bearerToken);  // Update the Bearer token
                    tokenFound = true;
                    break;
                }
            }
            
            // If no Authorization header exists, add it
            if (!tokenFound) {
                JSONObject bearerHeader = new JSONObject();
                bearerHeader.put("key", "Authorization");
                bearerHeader.put("value", "Bearer " + bearerToken);
                bearerHeader.put("type", "text");
                headers.put(bearerHeader);
            }
        }

        // Step 5: Save the modified collection back to a JSON file
        try (FileWriter file = new FileWriter("C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_New_Automation\\Modify_Training_Center_Staging.postman_collection.json")) {
            file.write(postmanCollection.toString(4));  // Pretty print with indentation
            System.out.println("Successfully updated and saved the Postman collection.");
        } catch (IOException e) {
            e.printStackTrace();
        }

		 

		System.out.println("Postman collection updated with dynamic body content.");
	}
	
//	====================== Test replace or modify post man colection =============
	
	public void runpostmancollection_Training_Center()
	{
		  // URL from Postman collection
        String url = "http://192.168.11.55:8091/api/v1/development/training-center/applications/store";

        // Replace with the dynamic auth token
        String authToken = GetSiteResponsetoken();

        // JSON Body payload (this would be replaced with dynamic content if necessary)
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", GetTIC_ID());
        requestBody.put("type", "TRAINING_CENTER");
        requestBody.put("media_url", "{\"image_url\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_labs/captured_1737462650626424_202501211800.jpg,https://lmddata.s3.us-east-2.amazonaws.com/center_labs/captured_1737462659834276_202501211800.jpg\",\"latitude\":21.1601661,\"longitude\":72.8118421,\"video_url\":{\"video_url\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_labs/processed_video_1737462667447_202501211801.mp4\",\"video_thumbnail\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_labs/captured_1737462675181752_202501211801.jpg\"}}");

        // RestAssured request to perform POST
        RequestSpecification request = RestAssured.given();

        // Set the Authorization Bearer token
        request.header("Authorization", "Bearer " + authToken);

        // Set the content type to JSON
        request.header("Content-Type", "application/json");

        // Add the request body
        request.body(requestBody.toString());

        // Execute the POST request
        Response response = request.post(url);

        // Print response status code and body
        System.out.println("Response Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        
	}
	
	public void runpostmancollection_Classroom()
	{
		  // URL from Postman collection
        String url = "http://192.168.11.55:8091/api/v1/development/training-center/applications/store";

        // Replace with the dynamic auth token
        String authToken = GetSiteResponsetoken();

        // JSON Body payload (this would be replaced with dynamic content if necessary)
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", Get_Classroom_ID());
        requestBody.put("type", "CLASSROOM");
        requestBody.put("media_url", "{\"image_url\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/captured_1737634356161815_202501231742.jpg,https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/captured_1737634363000772_202501231742.jpg\",\"latitude\":21.1601721,\"longitude\":72.8118437,\"video_url\":{\"video_url\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/processed_video_1737634369050_202501231742.mp4\",\"video_thumbnail\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/captured_1737634370905876_202501231742.jpg\"}}");

        // RestAssured request to perform POST
        RequestSpecification request = RestAssured.given();

        // Set the Authorization Bearer token
        request.header("Authorization", "Bearer " + authToken);

        // Set the content type to JSON
        request.header("Content-Type", "application/json");

        // Add the request body
        request.body(requestBody.toString());

        // Execute the POST request
        Response response = request.post(url);

        // Print response status code and body
        System.out.println("Response Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        
	}

	public void runpostmancollection_Laboratry()
	{
		  // URL from Postman collection
        String url = "http://192.168.11.55:8091/api/v1/development/training-center/applications/store";

        // Replace with the dynamic auth token
        String authToken = GetSiteResponsetoken();

        // JSON Body payload (this would be replaced with dynamic content if necessary)
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", Get_Laboraty_ID());
        requestBody.put("type", "LABORATORY");
        requestBody.put("media_url", "{\"image_url\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_labs/captured_1737634388566609_202501231743.jpg,https://lmddata.s3.us-east-2.amazonaws.com/center_labs/captured_1737634394116539_202501231743.jpg\",\"latitude\":21.1601673,\"longitude\":72.8118388,\"video_url\":{\"video_url\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_labs/processed_video_1737634400273_202501231743.mp4\",\"video_thumbnail\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_labs/captured_1737634402411638_202501231743.jpg\"}}");

        // RestAssured request to perform POST
        RequestSpecification request = RestAssured.given();

        // Set the Authorization Bearer token
        request.header("Authorization", "Bearer " + authToken);

        // Set the content type to JSON
        request.header("Content-Type", "application/json");

        // Add the request body
        request.body(requestBody.toString());

        // Execute the POST request
        Response response = request.post(url);

        // Print response status code and body
        System.out.println("Response Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        
	}
    
	public void runpostmancollection_Male_Washroom()
	{
		  // URL from Postman collection
        String url = "http://192.168.11.55:8091/api/v1/development/training-center/applications/store";

        // Replace with the dynamic auth token
        String authToken = GetSiteResponsetoken();

        // JSON Body payload (this would be replaced with dynamic content if necessary)
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", Get_Washroom_ID());
        requestBody.put("type", "MALE_CENTER_AREA");
        requestBody.put("media_url", "{\"image_url\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/captured_1737634423689640_202501231743.jpg,https://lmddata.s3.us-east-2.amazonaws.com/center_area/captured_1737634432342800_202501231743.jpg\",\"latitude\":21.1601647,\"longitude\":72.8118425,\"video_url\":{\"video_url\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/processed_video_1737634438467_202501231744.mp4\",\"video_thumbnail\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/captured_1737634441254373_202501231744.jpg\"}}");

        // RestAssured request to perform POST
        RequestSpecification request = RestAssured.given();

        // Set the Authorization Bearer token
        request.header("Authorization", "Bearer " + authToken);

        // Set the content type to JSON
        request.header("Content-Type", "application/json");

        // Add the request body
        request.body(requestBody.toString());

        // Execute the POST request
        Response response = request.post(url);

        // Print response status code and body
        System.out.println("Response Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        
	}
    
	public void runpostmancollection_Female_Washroom()
	{
		  // URL from Postman collection
        String url = "http://192.168.11.55:8091/api/v1/development/training-center/applications/store";

        // Replace with the dynamic auth token
        String authToken = GetSiteResponsetoken();

        // JSON Body payload (this would be replaced with dynamic content if necessary)
        JSONObject requestBody = new JSONObject();
        requestBody.put("id", Get_Washroom_ID());
        requestBody.put("type", "FEMALE_CENTER_AREA");
        requestBody.put("media_url", "{\"image_url\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/captured_1737634481641065_202501231744.jpg,https://lmddata.s3.us-east-2.amazonaws.com/center_area/captured_1737634476042144_202501231744.jpg\",\"latitude\":21.1601703,\"longitude\":72.8118499,\"video_url\":{\"video_url\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/processed_video_1737634460944_202501231744.mp4\",\"video_thumbnail\":\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/captured_1737634465058588_202501231744.jpg\"}}");

        // RestAssured request to perform POST
        RequestSpecification request = RestAssured.given();

        // Set the Authorization Bearer token
        request.header("Authorization", "Bearer " + authToken);

        // Set the content type to JSON
        request.header("Content-Type", "application/json");

        // Add the request body
        request.body(requestBody.toString());

        // Execute the POST request
        Response response = request.post(url);

        // Print response status code and body
        System.out.println("Response Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        
	}
    
    
	
	
//	================ Final Run of Collection with newman =============
	
	public void Newman_TIC_Login_Run_Postman_Collection_CMD() {

		try {
			// Get the current working directory
			String currentDir = System.getProperty("user.dir");
			System.out.println("Current Directory: " + currentDir);

			// Command to run Newman from the current directory
			String command = "newman run C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_New_Automation\\Modify_Training_Center_Staging.postman_collection.json --reporters cli";

			// Create a process builder to run the command
			ProcessBuilder processBuilder = new ProcessBuilder("cmd", "/c", command);

			// Set the current working directory for the process
			processBuilder.directory(new java.io.File(currentDir));

			// Start the process
			Process process = processBuilder.start();

			// Capture output from the command
			BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
			String line;
			while ((line = reader.readLine()) != null) {
				System.out.println(line); // Print each line of the Newman output
			}

			// Wait for the process to complete and get the exit code
			int exitCode = process.waitFor();
			System.out.println("Newman process exited with code " + exitCode);
		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}
	}
	



	public void Fetch_Typs_IDs() {

		// Replace this with the actual JSON response
		String jsonResponse = GetSiteResponse(); // Your JSON response here

		// Parse the JSON response
		JSONObject responseObj = new JSONObject(jsonResponse);
		JSONObject dataObj = responseObj.getJSONObject("data");

		// Get the training center ID
		String trainingCenterId = dataObj.getString("id");
		System.out.println("Training Center ID: " + trainingCenterId);
		SaveTIC_ID(trainingCenterId);

		
		
		// Get the classrooms
		JSONArray classroomsArray = dataObj.getJSONArray("training_center_classrooms");
		for (int i = 0; i < classroomsArray.length(); i++) {
			JSONObject classroomObj = classroomsArray.getJSONObject(i);
			String classroomId = classroomObj.getString("id");
			System.out.println("Classroom ID: " + classroomId);
			Save_Classroom_ID(classroomId);
		}

		// Get the labs
		JSONArray labsArray = dataObj.getJSONArray("training_center_labs");
		for (int i = 0; i < labsArray.length(); i++) {
			JSONObject labObj = labsArray.getJSONObject(i);
			String labId = labObj.getString("id");
			System.out.println("Lab ID: " + labId);
			Save_Laboraty_ID(labId);
		}

		// Get washroom details
		JSONObject washroomsObj = dataObj.getJSONObject("washrooms");
		String washroomId = washroomsObj.getString("id");
		System.out.println("Washroom ID: " + washroomId);
		Save_Washroom_ID(washroomId);
	}
	
//	================= Fwetch Center id from response
	public void Fetch_Center_ID() {

		// Replace this with the actual JSON response
		String jsonResponse = GetSiteResponse(); // Your JSON response here

		// Parse the JSON response
		JSONObject responseObj = new JSONObject(jsonResponse);
		JSONObject dataObj = responseObj.getJSONObject("data");

		
	}
	
//	==================== Fertch Generated Token from rtesponse =======================
	
	public String Final_Token;
	
	public void Fetch_Generated_Berrar_Token() {

		// Replace this with the actual JSON response
		String jsonResponse = GetSiteResponsetoken(); // Your JSON response here

		
		
		// Parse the JSON response
		JSONObject responseObj = new JSONObject(jsonResponse);
		JSONObject dataObj = responseObj.getJSONObject("data");
		
		// Get the training center ID
		JSONObject UserObj = dataObj.getJSONObject("user");
		String training_CenterId = UserObj.getString("center_id");
		System.out.println("Training Center ID: " + training_CenterId);
		SaveTIC_Center_ID(training_CenterId);

		// Get the training center ID
		String Auth_Token = dataObj.getString("token");
		System.out.println("Generated Token " + Auth_Token);

		Final_Token = Auth_Token;
		SaveSiteResponsetoken(Final_Token);
	}
//	==================== Fertch Generated Token of oem from rtesponse =======================
	
	public String Final_OEM_Token;
	
	public void Fetch_Generated_Berrar_Token_Of_OEM() {
		
		// Replace this with the actual JSON response
		String jsonResponse = GetSiteResponsetokenOfOem(); // Your JSON response here
		
		System.out.println(jsonResponse);
		
		// Parse the JSON response
		JSONObject responseObj = new JSONObject(jsonResponse);
		JSONObject dataObj = responseObj.getJSONObject("data");
		
		// Get the training center ID
		String Auth_Token = dataObj.getString("token");
		System.out.println("Generated Token " + Auth_Token);
		
		Final_OEM_Token = Auth_Token;
		SaveSiteResponsetokenOfOEM(Final_OEM_Token);
	}
	
//	====================== Test replace or modify post man colection =============
	
	public void runpostmancollection_Physical_Assessment()
	{
		String Centerid = GetTIC_Center_ID();
		  // URL from Postman collection
//        String url = "http://192.168.11.55:8091/api/v1/development/oem/service-and-training-centers/" + Centerid + "/update-status";
        
        String URL1 = "http://192.168.11.55:8091/api/v1/development/oem/service-and-training-centers/";
        String URL2 = "/update-status";
        String Final_Url = URL1 + Centerid + URL2;

        // Replace with the dynamic auth token
        String authToken = GetSiteResponsetokenOfOem();

        // JSON Body payload (this would be replaced with dynamic content if necessary)
        JSONObject requestBody = new JSONObject();
        requestBody.put("status", "REQUEST_FOR_PHYSICAL_ASSESSMENT_APPROVED");
        requestBody.put("assessment_type", 1);
        requestBody.put("checklist_data", "{\\\"mainHeader\\\":\\\"Russo and Ingram Inc\\\",\\\"centerCode\\\":\\\"HCC-241243000001\\\",\\\"location\\\":\\\"Chorasi\\\",\\\"sections\\\":[{\\\"title\\\":\\\"center_profile\\\",\\\"isSectionCompleted\\\":true,\\\"isExpanded\\\":true,\\\"contents\\\":[{\\\"title\\\":\\\"Training Center\\\",\\\"isContentCompleted\\\":true,\\\"isExpanded\\\":false,\\\"subContents\\\":[{\\\"title\\\":\\\"Training Center 1\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734497073242415_202412181014.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/IMG_1737625892723.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"t1\\\"},{\\\"title\\\":\\\"Training Center 2\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734332514773154_202412161231.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/IMG_1737625904558.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"t2\\\"},{\\\"title\\\":\\\"Training Center 3\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734502236057401_202412181140.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"/data/user/0/com.nirbharkaushalasscesor.mobile.app.dev/cache/VID_1737625925558.png\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":true,\\\"videoPath\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/VID_1737625925558.mp4\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"t3\\\"}]}]},{\\\"title\\\":\\\"center_classrooms\\\",\\\"isSectionCompleted\\\":true,\\\"isExpanded\\\":true,\\\"contents\\\":[{\\\"title\\\":\\\"CLASSROOMS - 1\\\",\\\"isContentCompleted\\\":true,\\\"isExpanded\\\":null,\\\"subContents\\\":[{\\\"title\\\":\\\"CLASSROOMS - 1 1\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734497073242415_202412181014.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/IMG_1737625946325.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"c11\\\"},{\\\"title\\\":\\\"CLASSROOMS - 1 2\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734332514773154_202412161231.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/IMG_1737625958602.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"c12\\\"},{\\\"title\\\":\\\"CLASSROOMS - 1 3\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734502236057401_202412181140.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"/data/user/0/com.nirbharkaushalasscesor.mobile.app.dev/cache/VID_1737625974765.png\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":true,\\\"videoPath\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/VID_1737625974765.mp4\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"c13\\\"}]},{\\\"title\\\":\\\"CLASSROOMS - 2\\\",\\\"isContentCompleted\\\":true,\\\"isExpanded\\\":null,\\\"subContents\\\":[{\\\"title\\\":\\\"CLASSROOMS - 2 1\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734497073242415_202412181014.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/IMG_1737625993684.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"c21\\\"},{\\\"title\\\":\\\"CLASSROOMS - 2 2\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734332514773154_202412161231.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/IMG_1737626003238.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"c22\\\"},{\\\"title\\\":\\\"CLASSROOMS - 2 3\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734502236057401_202412181140.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"/data/user/0/com.nirbharkaushalasscesor.mobile.app.dev/cache/VID_1737626022568.png\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":true,\\\"videoPath\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/VID_1737626022568.mp4\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"c23\\\"}]}]},{\\\"title\\\":\\\"center_labs\\\",\\\"isSectionCompleted\\\":true,\\\"isExpanded\\\":true,\\\"contents\\\":[{\\\"title\\\":\\\"LABS - 2\\\",\\\"isContentCompleted\\\":true,\\\"isExpanded\\\":null,\\\"subContents\\\":[{\\\"title\\\":\\\"LABS - 2 1\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734497073242415_202412181014.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_labs/IMG_1737626045289.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"l21\\\"},{\\\"title\\\":\\\"LABS - 2 2\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734332514773154_202412161231.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_labs/IMG_1737626055610.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"l22\\\"},{\\\"title\\\":\\\"LABS - 2 3\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734502236057401_202412181140.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"/data/user/0/com.nirbharkaushalasscesor.mobile.app.dev/cache/VID_1737626069835.png\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":true,\\\"videoPath\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_labs/VID_1737626069835.mp4\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"l23\\\"}]}]},{\\\"title\\\":\\\"center_area\\\",\\\"isSectionCompleted\\\":true,\\\"isExpanded\\\":true,\\\"contents\\\":[{\\\"title\\\":\\\"Male Washroom\\\",\\\"isContentCompleted\\\":true,\\\"isExpanded\\\":true,\\\"subContents\\\":[{\\\"title\\\":\\\"Male Washroom 1\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734497073242415_202412181014.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/IMG_1737626093194.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"m1\\\"},{\\\"title\\\":\\\"Male Washroom 2\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734332514773154_202412161231.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/IMG_1737626105565.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"m2\\\"},{\\\"title\\\":\\\"Male Washroom 3\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734502236057401_202412181140.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"/data/user/0/com.nirbharkaushalasscesor.mobile.app.dev/cache/VID_1737626125005.png\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":true,\\\"videoPath\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/VID_1737626125005.mp4\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"m3\\\"}]},{\\\"title\\\":\\\"Female Washroom\\\",\\\"isContentCompleted\\\":true,\\\"isExpanded\\\":true,\\\"subContents\\\":[{\\\"title\\\":\\\"Female Washroom 1\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734497073242415_202412181014.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/IMG_1737626151088.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"f1\\\"},{\\\"title\\\":\\\"Female Washroom 2\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734332514773154_202412161231.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/IMG_1737626162360.jpg\\\",\\\"writeRemark\\\":true,\\\"isVideo\\\":false,\\\"videoPath\\\":\\\"\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"f2\\\"},{\\\"title\\\":\\\"Female Washroom 3\\\",\\\"imageUploadedByCenter\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_profile/captured_1734502236057401_202412181140.jpg\\\",\\\"imageUploadedByCenterAssessor\\\":\\\"/data/user/0/com.nirbharkaushalasscesor.mobile.app.dev/cache/VID_1737626184004.png\\\",\\\"writeRemark\\\":false,\\\"isVideo\\\":true,\\\"videoPath\\\":\\\"https://lmddata.s3.us-east-2.amazonaws.com/center_area/VID_1737626184004.mp4\\\",\\\"isExpanded\\\":null,\\\"remark\\\":\\\"f3\\\"}]}]}],\\\"facilities\\\":\\\"{\\\\\\\"facilityDetails\\\\\\\":{\\\\\\\"total_area\\\\\\\":{\\\\\\\"isAvailable\\\\\\\":false,\\\\\\\"remarks\\\\\\\":\\\\\\\"vuuvchcu\\\\\\\"},\\\\\\\"tot_available\\\\\\\":{\\\\\\\"isAvailable\\\\\\\":false,\\\\\\\"remarks\\\\\\\":\\\\\\\"vufufhu\\\\\\\"},\\\\\\\"service_center_open_area\\\\\\\":{\\\\\\\"isAvailable\\\\\\\":false,\\\\\\\"remarks\\\\\\\":\\\\\\\"igighiguvhv\\\\\\\"},\\\\\\\"service_center_close_area\\\\\\\":{\\\\\\\"isAvailable\\\\\\\":true,\\\\\\\"remarks\\\\\\\":\\\\\\\"uvguh\\\\\\\"},\\\\\\\"classification_of_center\\\\\\\":{\\\\\\\"isAvailable\\\\\\\":false,\\\\\\\"remarks\\\\\\\":\\\\\\\"chcuf\\\\\\\"},\\\\\\\"powerBackup\\\\\\\":{\\\\\\\"isAvailable\\\\\\\":true,\\\\\\\"remarks\\\\\\\":\\\\\\\"ufufgf\\\\\\\"},\\\\\\\"internetAvailability\\\\\\\":{\\\\\\\"isAvailable\\\\\\\":true,\\\\\\\"remarks\\\\\\\":\\\\\\\"ycfu\\\\\\\"},\\\\\\\"differentlyAbledFacilities\\\\\\\":[{\\\\\\\"equipmentTitle\\\\\\\":\\\\\\\"Facilities maintaining Hygiene and Sanitation\\\\\\\",\\\\\\\"equipmentItems\\\\\\\":[{\\\\\\\"name\\\\\\\":\\\\\\\"filter\\\\\\\",\\\\\\\"isChecked\\\\\\\":false},{\\\\\\\"name\\\\\\\":\\\\\\\"purifyer\\\\\\\",\\\\\\\"isChecked\\\\\\\":false},{\\\\\\\"name\\\\\\\":\\\\\\\"Test Watwer\\\\\\\",\\\\\\\"isChecked\\\\\\\":false},{\\\\\\\"name\\\\\\\":\\\\\\\"test\\\\\\\",\\\\\\\"isChecked\\\\\\\":true},{\\\\\\\"name\\\\\\\":\\\\\\\"fdgfdg fdgfdgfd\\\\\\\",\\\\\\\"isChecked\\\\\\\":false}],\\\\\\\"isAvailable\\\\\\\":false,\\\\\\\"remarks\\\\\\\":\\\\\\\"ffuf\\\\\\\"},{\\\\\\\"equipmentTitle\\\\\\\":\\\\\\\"Facilities for Ensuring Medical & Safety\\\\\\\",\\\\\\\"equipmentItems\\\\\\\":[{\\\\\\\"name\\\\\\\":\\\\\\\"sdsds\\\\\\\",\\\\\\\"isChecked\\\\\\\":false},{\\\\\\\"name\\\\\\\":\\\\\\\"belt\\\\\\\",\\\\\\\"isChecked\\\\\\\":true},{\\\\\\\"name\\\\\\\":\\\\\\\"fire tank\\\\\\\",\\\\\\\"isChecked\\\\\\\":true}],\\\\\\\"isAvailable\\\\\\\":false,\\\\\\\"remarks\\\\\\\":\\\\\\\"jvcugg\\\\\\\"}]},\\\\\\\"residentialFacilities\\\\\\\":[{\\\\\\\"type\\\\\\\":\\\\\\\"MAN\\\\\\\",\\\\\\\"availability\\\\\\\":true,\\\\\\\"capacity\\\\\\\":525,\\\\\\\"totalArea\\\\\\\":55,\\\\\\\"address\\\\\\\":\\\\\\\"fgdfg\\\\\\\",\\\\\\\"isAvailable\\\\\\\":false,\\\\\\\"remarks\\\\\\\":\\\\\\\"hkiigg\\\\\\\"}]}\\\"}");

        // RestAssured request to perform POST
        RequestSpecification request = RestAssured.given();

        // Set the Authorization Bearer token
        request.header("Authorization", "Bearer " + authToken);

        // Set the content type to JSON
        request.header("Content-Type", "application/json");

        // Add the request body
        request.body(requestBody.toString());

        // Execute the POST request
        Response response = request.put(Final_Url);

        // Print response status code and body
        System.out.println("Response Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        
	}
	
//	======================= Postman collections for take selfie  Of Faculty ==================
	
	public void runpostmancollection_faculty_attendance_Assessment()
	{
		String Centerid = GetTIC_Center_ID();
		  // URL from Postman collection
//        String url = "http://192.168.11.55:8091/api/v1/development/oem/service-and-training-centers/" + Centerid + "/update-status";
        
        String Final_Url = "http://192.168.11.55:8091/api/v1/development/faculty-app/auth/login";
//        String URL2 = "/update-status";
//        String Final_Url = URL1 + Centerid + URL2;

        // Replace with the dynamic auth token
//        String authToken = GetSiteResponsetokenOfOem();

        // JSON Body payload (this would be replaced with dynamic content if necessary)
        JSONObject requestBody = new JSONObject();
        requestBody.put("center_code", "TIC-250203010268");
        requestBody.put("email", "christopherjeery@yopmail.com");
        requestBody.put("password", "Test@123");
        requestBody.put("device_type", "android");
        requestBody.put("device_token", "string");
        requestBody.put("device_id", "string");

        // RestAssured request to perform POST
        RequestSpecification request = RestAssured.given();

        // Set the Authorization Bearer token
//        request.header("Authorization", "Bearer " + authToken);

        // Set the content type to JSON
        request.header("Content-Type", "application/json");

        // Add the request body
        request.body(requestBody.toString());

        // Execute the POST request
        Response response = request.post(Final_Url);

        // Print response status code and body
        System.out.println("Response Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        
	}
}
