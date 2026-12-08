# 🌦️ Weather Microservice

### A GIS-oriented backend service for managing locations and providing current weather information.

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.0-brightgreen?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![PostGIS](https://img.shields.io/badge/PostGIS-Spatial_Data-336791?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![REST API](https://img.shields.io/badge/REST-API-6DB33F?style=for-the-badge)

---

## ✨ Overview

Weather Microservice is a backend application built with **Java 21 and Spring Boot** to provide current weather information for geographical locations within a GIS platform.

The service allows administrators to manage the locations monitored by the system. It retrieves current weather conditions from an external provider, periodically updates the stored data, and exposes the latest information through REST APIs.

For GIS integration, the service also provides a **GeoJSON FeatureCollection** containing geographical points and their associated weather attributes.

The implementation focuses on separation of responsibilities, external API integration, spatial data persistence, fault isolation during synchronization, and GIS-friendly data exchange.

## 🚀 Features

- 📍 Register and manage weather locations
- 🌤️ Retrieve current weather conditions from WeatherAPI
- 🔄 Automatically synchronize weather data every 15 minutes
- 🧩 Process locations independently during synchronization
- 💾 Store the latest weather state for each location
- 🌍 Persist geographical points using PostgreSQL and PostGIS
- 🗺️ Expose weather locations as a GeoJSON FeatureCollection
- 🔌 Isolate external provider communication from business logic
- 🛠️ Manage database schema changes with Flyway

## 🧰 Tech Stack

| Technology | Purpose |
|---|---|
| **Java 21** | Main programming language |
| **Spring Boot 3.3.0** | Application framework |
| **Spring Web** | REST API development |
| **Spring Data JPA** | Repository and persistence abstraction |
| **Hibernate** | ORM and entity persistence |
| **PostgreSQL** | Relational database |
| **PostGIS** | Spatial data storage and support |
| **JTS** | Geometry model for geographical points |
| **Flyway** | Database schema migration |
| **MapStruct** | DTO/entity mapping |
| **WeatherAPI** | External current-weather data provider |
| **Maven** | Dependency management and build |

## 🏁 Getting Started

### Prerequisites

Make sure the following tools and services are available:

- **JDK 21**
- **Maven 3.8+** (or use the Maven Wrapper if included)
- **PostgreSQL**
- **PostGIS** extension
- **WeatherAPI API key**

### 1. Clone the repository

```bash
git clone <repository-url>
cd <project-directory>
```

### 2. Create a PostgreSQL database

Create a database for the service:

```sql
CREATE DATABASE weather_db;
```

Connect to the database and enable PostGIS:

```sql
CREATE EXTENSION IF NOT EXISTS postgis;
```

### 3. Configure the application

Update `src/main/resources/application.yml` to match your local environment.

Example configuration:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/weather_db
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}

  jpa:
    hibernate:
      ddl-auto: validate
    open-in-view: false

  flyway:
    enabled: true

weather:
  provider:
    weather-api:
      base-url: https://api.weatherapi.com/v1
      api-key: ${WEATHER_API_KEY}
```

> **Important:** The example shows the main database and provider settings. Keep the remaining application configuration, including the configured server port and any existing service properties, in your project. Never commit real credentials or API keys to version control.

Set the required environment variables:

```bash
export DB_USERNAME=postgres
export DB_PASSWORD=your_password
export WEATHER_API_KEY=your_weather_api_key
```

### 4. Run the application

Using Maven:

```bash
mvn spring-boot:run
```

Or build and run the executable JAR:

```bash
mvn clean package
java -jar target/<application-name>.jar
```

The API will be available at the port configured in `application.yml`.

## 🧪 Running Tests

Run the test suite with:

```bash
mvn test
```

Tests that interact with the database require a PostgreSQL test database configured for the test environment. External weather-provider calls should be isolated or mocked when running tests without network access.

## 🗂️ Project Structure

The service is organized into layers that separate HTTP handling, business logic, persistence, provider integration, and scheduled processing.

```text
src
├── main
│   ├── java
│   │   └── org.example.weather
│   │       ├── config          # Application and HTTP client configuration
│   │       ├── controller      # REST API endpoints
│   │       ├── dto
│   │       │   ├── request     # Incoming API payloads
│   │       │   └── response    # API response models
│   │       ├── entity          # JPA entities
│   │       ├── exception       # Custom exceptions and error handling
│   │       ├── mapper          # MapStruct mappers
│   │       ├── provider        # External weather-provider integration
│   │       ├── repository      # Spring Data repositories
│   │       ├── scheduler       # Scheduled synchronization
│   │       └── service         # Application and business logic
│   └── resources
│       ├── db
│       │   └── migration       # Flyway migration scripts
│       └── application.yml
└── test
    └── java
```

> Package and class names may need minor adjustments to match the final repository layout.

## 🔌 API Endpoints

### Locations

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/weather/locations` | Retrieve registered locations and their latest weather data |
| `POST` | `/api/weather/locations` | Register a new location |
| `DELETE` | `/api/weather/locations/{id}` | Permanently delete a location |
| `GET` | `/api/weather/locations/geojson` | Retrieve locations and weather data as GeoJSON |
| `POST` | `/api/weather/locations/sync_all` | Synchronize weather data for all locations  |

### Create a Location

**POST** `/api/weather/locations`

Registers a geographical location to be monitored by the service.

Once created, the location is included in subsequent scheduled synchronization runs.

### Get Locations

**GET** `/api/weather/locations`

Returns the registered locations with their latest stored weather information.

### Delete a Location

**DELETE** `/api/weather/locations/{id}`

Permanently removes the specified location from the database.

The current implementation uses hard deletion.

### Get GeoJSON

**GET** `/api/weather/locations/geojson`

Returns all registered locations and their latest weather attributes in GeoJSON FeatureCollection format.

## 🗺️ GeoJSON Support

The service exposes a GIS-compatible endpoint that represents each weather location as a GeoJSON `Feature`.

A simplified response example:

```json
{
  "type": "FeatureCollection",
  "features": [
    {
      "type": "Feature",
      "geometry": {
        "type": "Point",
        "coordinates": [51.3890, 35.6892]
      },
      "properties": {
        "name": "Example Location",
        "country": "Example Country",
        "temperature": 22.5,
        "feelsLike": 24.0,
        "humidity": 45,
        "wind": 12.0,
        "pressure": 1012.0,
        "precipitation": 0.0,
        "observedAt": "2026-12-08T06:00:00Z"
      }
    }
  ]
}
```

> The values above are illustrative. GeoJSON coordinates follow the `[longitude, latitude]` order.

## 🔄 Weather Synchronization

Weather data is refreshed automatically every **15 minutes**.

### Synchronization Flow

1. The scheduler starts a synchronization run.
2. The service loads the registered weather locations.
3. Each location's coordinates are sent to the configured weather provider.
4. The provider response is mapped to the application's weather fields.
5. The latest weather information and observation timestamp are persisted.
6. Processing continues with the next location.

```text
             Scheduler
                 |
                 v
        Load Registered Locations
                 |
                 v
         Process Each Location
                 |
                 v
          Request Weather Data
                 |
                 v
          Map Provider Response
                 |
                 v
          Update Latest Weather
                 |
                 v
            Next Location
```

### Failure Isolation

Each location is processed independently. If a provider request fails for one location, the synchronization process should log the failure and continue with the remaining locations.

This prevents a temporary provider or network issue for one location from stopping updates for all other locations.

### Data Retention

The service stores only the **latest weather state** for each registered location. It does not currently maintain a historical time series of weather observations.

## 🧠 Design Decisions

### 1. Separate Provider Integration

Communication with WeatherAPI is isolated in a dedicated provider component rather than being implemented directly inside the service or controller.

**Why?**

- Keeps external API details out of business logic.
- Makes provider communication easier to test and mock.
- Allows the external provider to be replaced with less impact on the rest of the application.
- Provides a clear boundary for handling provider-specific request and response formats.

### 2. Store the Latest Weather State

The database keeps the most recent weather information for each location instead of inserting a new record for every synchronization.

**Why?**

- The primary use case is displaying current weather on the GIS map.
- Avoids unnecessary growth of weather-observation records.
- Keeps retrieval straightforward: the client reads the latest state directly.
- Reduces storage and query complexity for the current requirements.

Historical weather analysis can be introduced later if it becomes a requirement.

### 3. Scheduled Synchronization

Weather data is refreshed in the background every 15 minutes instead of being fetched from the external provider whenever a client requests it.

**Why?**

- API requests are served from the local database.
- Reduces response-time dependency on the external provider.
- Avoids repeated provider calls for the same location.
- Keeps the frontend independent of the provider's API contract and availability.

### 4. Independent Processing per Location

A failure while retrieving weather information for one location should not stop the processing of other locations.

**Why?**

- A single provider or network failure should not affect the entire synchronization run.
- Other locations can still receive updated information.
- Failures can be logged and investigated separately.

### 5. PostGIS and JTS for Geographical Data

Location coordinates are stored as a spatial `Point` using PostGIS, with JTS providing the Java geometry representation.

**Why?**

- Uses a standard spatial data type instead of storing coordinates as unrelated numeric fields.
- Keeps the location model compatible with spatial database capabilities.
- Provides a natural representation for geographical points.
- Makes it easier to extend the service with spatial queries in the future.

The geometry uses **SRID 4326 (WGS 84)**.

### 6. GeoJSON for GIS Data Exchange

The service exposes a GeoJSON FeatureCollection for map clients.

**Why?**

- GeoJSON is widely supported by GIS tools and web mapping libraries.
- Each feature combines geographical geometry with its weather attributes.
- The frontend can consume the response directly without reconstructing geographical features from separate API fields.

### 7. Admin-Managed Locations

Locations are explicitly registered and removed through the service API rather than being generated from a fixed grid or discovered automatically.

**Why?**

- Keeps the monitored locations under application control.
- Avoids fetching weather data for unnecessary geographical areas.
- Allows the set of monitored locations to change without modifying application code.

## 🔮 Future Improvements

Potential improvements for future versions:

- 📈 Store historical weather observations for time-series analysis.
- 🔁 Add configurable synchronization intervals.
- ♻️ Introduce retry policies and exponential backoff for transient provider failures.
- 🚦 Handle provider rate limits and request quotas.
- 📊 Add metrics for synchronization duration, failures, and provider response times.
- 🩺 Add health indicators for external provider connectivity.
- 🧪 Expand integration tests for database and provider interactions.
- 🐳 Add Docker and Docker Compose for reproducible local development.
- 🌐 Support additional weather providers through the provider abstraction.
- 🗺️ Add spatial queries and location-based filtering as GIS requirements evolve.

## 🧱 Architecture at a Glance

```mermaid
flowchart TD
    Client["GIS Client"]

    subgraph API["API Layer"]
        Controller["Weather Controller"]
        DTO["Request / Response DTOs"]
    end

    subgraph Application["Application Layer"]
        Service["Weather Services"]
        Mapper["MapStruct Mapper"]
    end

    subgraph Integration["Integration Layer"]
        Provider["Weather Provider"]
        Scheduler["Scheduled Synchronization"]
        External["WeatherAPI"]
    end

    subgraph Persistence["Persistence Layer"]
        Repository["Weather Repository"]
        Entity["Weather Location Entity"]
        Database[("PostgreSQL + PostGIS")]
    end

    Client --> Controller
    Controller --> DTO
    Controller --> Service
    Service --> Mapper
    Service --> Repository
    Service --> Provider
    Scheduler --> Service
    Provider --> External
    Repository --> Entity
    Entity --> Database
    Database --> Entity
    Entity --> Repository
    Repository --> Service
    Service --> Controller
    Controller --> Client
```

## 📌 Notes

- Weather information is retrieved using each location's latitude and longitude.
- The service stores the latest weather state, not historical observations.
- Synchronization runs every 15 minutes.
- A location must be registered before it is included in scheduled synchronization.
- Deleting a location currently performs a hard delete.
- GeoJSON coordinates must be ordered as longitude followed by latitude.
- The weather provider API key should be supplied through environment configuration.

---

### Built with ☕, Java, Spring Boot, and GIS
