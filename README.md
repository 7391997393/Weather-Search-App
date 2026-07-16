# Weather Search Application

Full-stack assessment project using React, Tailwind CSS, Java 17, and Spring Boot.

## Features
- Search current weather by city through `GET /api/weather?city=`
- Current conditions, weather icon, sunrise/sunset, humidity, wind, pressure, visibility
- Last five searches in local storage
- Loading and structured error states
- Responsive dark/light UI and Celsius/Fahrenheit toggle
- Backend validation, timeout handling, external API error mapping, and CORS configuration
- Dockerfiles and Docker Compose

## Run locally
1. Create an OpenWeather API key.
2. Set it: `export OPENWEATHER_API_KEY=your_key`
3. Backend: `cd backend && ./mvnw spring-boot:run` (or `mvn spring-boot:run`)
4. Frontend: `cd frontend && npm install && npm run dev`
5. Open `http://localhost:5173`.

The frontend calls only `/api/weather`. Vite proxies it to `http://localhost:8080` in development.

## Docker
`OPENWEATHER_API_KEY=your_key docker compose up --build`
