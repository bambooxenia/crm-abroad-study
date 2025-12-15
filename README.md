## Study Abroad CRM System

### Overview
A production-like CRM system for managing real-world study-abroad workflows,
including clients, contracts, appointments, and automated reminders.

### Target Users
- **Admin Panel (B-end):** study-abroad consultants and managers handling contracts, services, and appointments
- **Client App (C-end):** students who view contracts, schedules, and receive reminders

This repository focuses on the backend services supporting both user groups.

> Note:
> This repository contains the backend implementation only.
> Frontend clients are described at the system level and are not included here.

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
