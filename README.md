# BFHL API (Campus Hiring)

This is a Spring Boot REST API built for the Acropolis Campus Hiring API Round.

## Features

- Accepts a POST request with a JSON array at `/bfhl`
- Classifies the items into even numbers, odd numbers, alphabets, and special characters.
- Computes the sum of the numbers.
- Computes the concatenation of all alphabetical characters in reverse order in alternating caps.
- Includes your user details (user_id, email, roll_number) in every response.

## Prerequisites
- Java 17+
- Maven

## How to Run Locally

1. Open a terminal in this directory (`bfhl-api`).
2. Run the application using Maven:
   ```sh
   mvn spring-boot:run
   ```
3. The server will start on port `8080`. 
4. You can send a POST request to `http://localhost:8080/bfhl`:
   ```json
   {
       "data": ["a", "1", "334", "4", "R", "$"]
   }
   ```

## How to Deploy to Render / Railway

To deploy this API quickly to a free provider like Render:

1. Create a new GitHub repository and push this entire `bfhl-api` folder to it.
2. Sign up / Log in to [Render](https://render.com/).
3. Click on **New +** -> **Web Service**.
4. Connect your GitHub account and select the repository you just created.
5. In the configuration:
   - **Environment:** Java (or Docker if you add a Dockerfile)
   - **Build Command:** `mvn clean install -DskipTests`
   - **Start Command:** `java -jar target/bfhl-api-0.0.1-SNAPSHOT.jar`
6. Click **Create Web Service**.
7. Once deployed, Render will give you a public URL (e.g., `https://bfhl-api-xyz.onrender.com`).
8. Append `/bfhl` to this URL and use it to submit in your form!

Good luck with your submission!
