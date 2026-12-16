# AI Study Buddy

A simple web app that answers Java, DBMS and programming questions in easy language.

![App screenshot](screenshot.png)

## Features
- Chat-style interface with a black theme
- Example questions to get started
- AI-powered answers using the Gemini API

## Tech Used
- Java
- Spring Boot
- Spring AI
- Gemini API
- React
- Tailwind CSS

## How It Works
The web page sends your question to `/ask`. Spring Boot sends it to Gemini and shows the answer on the page.

## How to Run
1. Get a Gemini API key from Google AI Studio.
2. Set the environment variable `GEMINI_API_KEY`.
3. Run the project as a Spring Boot App.
4. Open http://localhost:8080

## Future Improvements
- Chat memory