# StreetSide

StreetSide is a location-based service platform utilizing Naver Maps. It allows users to register and promote their shops (food trucks, flea markets), busking performances, protests, and more from specific locations.

## Key Features
1. **Map-based Location Registration**: Register shop/busking/protest information at the user's current location.
2. **Nearby Point Inquiry**: Real-time lookup of StreetSide points registered within a specific radius of the user's location.
3. **Type-based Clustering**: Display points grouped by type depending on the map zoom level.
4. **Location Validation**: Block Fake GPS and prevent duplicate registrations within a close proximity (e.g., 10m).

## Tech Stack
- **Backend**: Java 17, Spring Boot 3.2.5, Spring WebFlux (Reactive)
- **Database**: MongoDB (Reactive)
- **Frontend**: React (Planned/Initial), Node.js
- **Mobile**: Cross-platform (iOS, Android support - TODO)
- **Auth**: OAuth 2.0 (Kakao, Google, Naver, Apple - TODO)

## Requirements
- **Java**: 17 or higher
- **Maven**: 3.8+
- **Node.js**: 20.20.0 or higher
- **npm**: 10.8.2 or higher
- **MongoDB**: 6.0+ (running locally or accessible via URI)

## Project Structure
```text
streetside/
├── streetside-backend/     # Spring Boot Reactive API Server
│   ├── src/
│   └── pom.xml
└── streetside-frontend/    # React Web Frontend
    ├── package.json
    └── (TODO: Frontend implementation)
```

## Getting Started

### 1. Prerequisites
Ensure MongoDB is running on `mongodb://localhost:27017/streetside` (default configuration).

### 2. Backend Setup & Run
```bash
cd streetside-backend
mvn clean install
mvn spring-boot:run
```
The backend API will be available at `http://localhost:8080` (default Spring Boot port).

### 3. Frontend Setup & Run
```bash
cd streetside-frontend
npm install
npm start
```
> **Note**: Frontend is currently in early development. Check `package.json` for available scripts.

## Scripts & Commands

### Backend
- `mvn clean install`: Build the project and install dependencies.
- `mvn spring-boot:run`: Start the Spring Boot application.
- `mvn test`: Run backend unit and integration tests.

### Frontend
- `npm install`: Install dependencies.
- `npm start`: Start the development server (TODO: Define in package.json).
- `npm test`: Run frontend tests.

## Environment Variables & Configuration
- **Backend**: Configuration is managed in `streetside-backend/src/main/resources/application.yml`.
  - `spring.data.mongodb.uri`: MongoDB connection string.
- **Frontend**: (TODO: Define environment variables for API endpoints).

## Testing
- **Backend**: Run tests using `mvn test`.
- **Frontend**: Run tests using `npm test`.

## License
(TODO: Specify License, e.g., MIT, Apache 2.0)

## TODOs
- [ ] Complete React frontend implementation.
- [ ] Implement OAuth 2.0 authentication flows.
- [ ] Add mobile application support.
- [ ] Define production environment configurations.
- [ ] Specify project license.