# MOT Checker

This looks up any UK vehicle's full MOT history by registration.

Built using **Spring Boot REST API (Java 21)** and uses the **DVSA MOT History API**, with a **React frontend** coming soon!

## How to run
```bash
cd backend && ./mvnw spring-boot:run 
```

Then open:

http://localhost:8080/api/vehicles/DEMO123

## Demo Mode
This runs in demo mode by default, so you don't need to apply for a API key.

For real lookups, set `DVSA_DEMO_MODE=false` and add the following environment variables:

```bash
DVSA_CLIENT_ID=your-client-id
DVSA_CLIENT_SECRET=your-client-secret
DVSA_API_KEY=your-api-key
DVSA_TOKEN_URL=your-token-url
```

## API
`GET /api/vehicles/{registration}`
- `200 OK` - Vehicle JSON returned.
- `404 Not Found` - Vehicle not found.
