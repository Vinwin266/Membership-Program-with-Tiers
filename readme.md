# FirstClub Membership Service

## 📌 Overview
This is a **Spring Boot + PostgreSQL** application for managing a club’s **user memberships, subscription plans, and orders**.  
It provides REST APIs to:
- Subscribe a user to a membership plan
- Change an existing user’s membership plan
- Create and manage orders linked to users

The application is fully containerized using **Docker Compose**, making it easy to spin up locally with **one command**.

---

## ⚙️ Tech Stack
- **Java 17** (Spring Boot)
- **PostgreSQL 15** (database)
- **Docker & Docker Compose** (container orchestration)
- **Postman** (for testing APIs)

---
## 🔒 Concurrency & Data Integrity

This service is designed to safely handle **concurrent requests** (e.g., multiple users subscribing or changing memberships at the same time).

### How Concurrency is Handled
1. **Database Transactions**
    - Each membership update (`subscribe` / `change`) and order creation runs inside a transactional boundary.
    - This ensures **atomicity** (all-or-nothing) and avoids partial updates if a failure occurs.

2. **Optimistic Locking (Business Logic Level)**
    - Before changing a membership plan, the service first **checks if the user already has an active membership**.
    - Prevents duplicate subscriptions or overwriting of another user’s concurrent request.

3. **Auto-Increment Primary Keys**
    - IDs for `users`, `memberships`, and `orders` are generated automatically by PostgreSQL sequences.
    - Prevents race conditions like duplicate `id` values even under concurrent inserts.

4. **Thread-Safe Spring Boot Services**
    - Controllers and service classes are stateless (no mutable shared fields).
    - Thread safety is achieved by **delegating state to the database** and avoiding in-memory mutations.

5. **Isolation Level (Postgres Default: READ COMMITTED)**
    - Ensures that concurrent transactions never read uncommitted/dirty data.
    - For stricter guarantees, this can be tuned (e.g., `SERIALIZABLE`) if needed for business-critical operations.

### Example Scenario
- Two users attempt to subscribe **User 1** to different plans at the same time.
- The first request succeeds and commits.
- The second request checks membership, finds it already assigned, and **fails gracefully** with a clear error message.

This guarantees **consistency** and prevents double-booking of memberships.

## 🚀 Running Locally

### 1️⃣ Prerequisites
Make sure you have:
- [Docker](https://docs.docker.com/get-docker/) installed
- [Docker Compose](https://docs.docker.com/compose/) installed
- (Optional) [Postman](https://www.postman.com/) for API testing

### 2️⃣ Clone the Repository
```bash
git clone https://github.com/<your-username>/firstclub-membership-updated.git
cd firstclub-membership-updated
