<h1 align="center">FxVault: Multi-Currency Payment Engine 🏦💱</h1>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=java&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring_Boot-3-6DB33F?style=for-the-badge&logo=spring&logoColor=white" />
  <img src="https://img.shields.io/badge/Angular-18-DD0031?style=for-the-badge&logo=angular&logoColor=white" />
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/Kafka-231F20?style=for-the-badge&logo=apachekafka&logoColor=white" />
  <img src="https://img.shields.io/badge/Redis-DC382D?style=for-the-badge&logo=redis&logoColor=white" />
  <img src="https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white" />
</p>

<p align="center">
  <b>A robust multi-currency payment engine enabling secure, real-time financial transactions, currency conversions, and event-driven webhooks.</b>
</p>

---

## 🌟 Key Features

- 🌍 **Multi-Currency Wallets**: Users can hold and manage multiple currencies in a single unified account.
- 💱 **Foreign Exchange (FX)**: Real-time currency conversion using the OpenExchangeRates API.
- 💸 **Transfers & Transactions**: Send money seamlessly between internal accounts with instant settlement.
- 🚀 **Event-Driven Architecture**: Uses Apache Kafka for asynchronous transaction processing and email receipts.
- 🔗 **Webhooks**: Register endpoints and receive real-time webhook notifications for payment events.
- 🔒 **Security**: Robust JWT-based authentication via Spring Security.
- ⚡ **High Performance**: Redis caching for FX rates to minimize external API calls and ensure low latency.

## 🛠️ Technology Stack

### Backend
- **Core**: Java 17+, Spring Boot 3
- **Data & Persistence**: Spring Data JPA, Hibernate, MySQL
- **Messaging & Eventing**: Apache Kafka
- **Caching**: Redis
- **Security**: Spring Security, JWT

### Frontend
- **Framework**: Angular 18 (Standalone Components)
- **Language**: TypeScript
- **Reactive Programming**: RxJS

## 🚀 Getting Started

### Prerequisites
- [Java 17+](https://adoptium.net/)
- [Node.js & npm](https://nodejs.org/)
- [Docker & Docker Compose](https://www.docker.com/)

### 1. Start Infrastructure Services
Run the following command to spin up MySQL, Redis, Zookeeper, and Kafka using Docker Compose:
```bash
docker-compose up -d
```

### 2. Configure the Application
In `src/main/resources/application.yml`, ensure you have a valid OpenExchangeRates API key if you plan to test live FX conversions:
```yaml
fx:
  api:
    key: YOUR_OPEN_EXCHANGE_RATES_KEY
```

### 3. Start the Backend (Spring Boot)
```bash
./mvnw spring-boot:run
```

*The backend API will be available at `http://localhost:8080`.*

### 4. Start the Frontend (Angular)
```bash
cd frontend
npm install
npm start
```
*The frontend UI will be available at `http://localhost:4200`.*

## 📡 API Endpoints Overview

The application exposes several RESTful endpoints. Here are the key ones:
- `POST /api/auth/register`: Register a new user account.
- `POST /api/auth/login`: Authenticate and retrieve a JWT token.
- `GET /api/wallets`: Fetch all wallets for the authenticated user.
- `POST /api/transfers`: Initiate a multi-currency transfer.
- `GET /api/transactions`: View transaction history.
- `POST /api/webhooks`: Register a webhook URL for transaction events.

## 🏗️ Architecture Diagram

1. **Client (Angular)** ➡️ **API (Spring Boot)**
2. **API** reads/writes to the **MySQL** database.
3. **API** caches FX rates in **Redis** for rapid retrieval.
4. **API** publishes transaction events to **Kafka** topics.
5. Internal listeners consume **Kafka** messages to send Webhooks and generate Email receipts asynchronously.

---

## 👨‍💻 Author

**Pranav Kale** 
- GitHub: [@Pranavkale23](https://github.com/Pranavkale23)

If you find this project interesting, consider giving it a ⭐!

## 📄 License
This project is licensed under the MIT License.
