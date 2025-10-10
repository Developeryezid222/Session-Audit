# 🧠 Distributed Architecture for Session Auditing
This project was born out of a personal curiosity to explore how Kafka and Redis operate within a microservices architecture. I wanted to understand their roles in distributed systems through hands-on experimentation, and this implementation helped me grasp their real-world behavior in a scalable and secure environment.


A scalable and secure microservices-based system designed to audit user sessions, enforce usage limits, and manage login events. Built for cloud environments with full CI/CD integration and Docker Hub deployment.

## 🚀 Key Features

- **Session Auditing**: Tracks user activity across services.
- **Usage Limit Control**: Enforces access and consumption rules.
- **Login Event Management**: Monitors authentication attempts, blocks, and successful logins.
- **Distributed Architecture**: Modular microservices with independent scaling.
- **CI/CD Pipeline**: Automated build, test, and deployment flow.
- **Docker Hub Integration**: Versioned image publishing with traceability.

## 🛠️ Tech Stack

| Component         | Technology               |
|------------------|--------------------------|
| Backend           | Java + Spring Boot       |
| Messaging         | Apache Kafka             |
| Data Storage      | Redis / PostgreSQL       |
| Containerization  | Docker                   |
| Orchestration     | Docker Compose / CI/CD   |
| Security          | JWT / OAuth2             |
| Observability     | Structured logs + metrics|

## 📦 Project Structure

```bash
├── login-service
├── audit-service
├── usage-limit-service
├── gateway-service
├── config-server
├── discovery-server
└── ci-cd-pipeline
``
Each microservice is independently deployable and communicates via Kafka. The gateway handles routing and access control, while the config and discovery servers enable dynamic configuration and service registration.
🔄 CI/CD & Docker Hub
• 	CI/CD Workflow: Includes validation, testing, image building, and automated deployment.
• 	Image Traceability: Docker images are tagged and published with version control.
• 	Error Handling: Logs and validation steps ensure reliable deployments.

📚 Documentation
Includes:
• 	Architecture overview and design patterns
• 	Microservice-specific use cases
• 	Deployment strategies and rollback procedures
• 	Troubleshooting guides and best practices


🌍 Real-World Applications
Perfect for:
• 	SaaS platforms with multi-user environments
• 	Authentication and access control systems
• 	Cloud-native applications requiring scalability and traceability
