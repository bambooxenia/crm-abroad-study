## Study Abroad CRM System

### Overview
A production-like CRM system for managing real-world study-abroad workflows,
including clients, contracts, appointments, and automated reminders.

### Target Users
- **Admin Panel (B-end):** study-abroad consultants and managers handling contracts, services, and appointments
- **Client App (C-end):** students who view contracts, schedules, and receive reminders

The system supports both **B2B operational workflows** and **B2C user access**
within a single backend architecture.

### Tech Stack
- Backend: Java, Spring Boot, MyBatis-Plus
- Infra: Redis, MinIO, MySQL
- Auth: JWT
- Frontend: Vue 3 (Admin), Uni-app (Client)

### Key Features
- JWT-based authentication & role-based access control  
- CRM workflow modeling: Client → Contract → Service → Appointment  
- Idempotent reminder system using Redis (SETNX + TTL)  
- Secure file storage with MinIO signed URLs  
- Redis caching & paginated queries
