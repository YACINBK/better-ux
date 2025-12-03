# 🎨 UX Insight Platform

> AI-Powered UX Analysis Platform combining Computer Vision, OCR, and LLM for actionable UI/UX insights

[![Status](https://img.shields.io/badge/status-refactoring-yellow)]()
[![Version](https://img.shields.io/badge/version-1.0--working-blue)]()
[![License](https://img.shields.io/badge/license-MIT-green)]()

---

## 📋 Overview

The UX Insight Platform is a sophisticated tool that analyzes user interfaces and user interactions using cutting-edge AI technologies:

- **Computer Vision**: Detects UI elements (buttons, inputs, links, etc.)
- **OCR**: Extracts text from UI elements for semantic understanding
- **LLM + RAG**: Generates professional UX consultant-level insights
- **Multi-Image Analysis**: Analyzes user journeys across multiple screens
- **Interaction Tracking**: Maps user actions to detected UI elements

---

## 🏗️ Architecture

### Microservices Architecture

```
┌─────────────────┐
│  Angular 20     │  Frontend (Port 4200)
│  Dashboard      │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│  Spring Boot    │  API Gateway (Port 8080)
│  Gateway        │  - Orchestration
└────────┬────────┘  - File handling
         │           - Database
         ├──────────────────────┬──────────────────┐
         ▼                      ▼                  ▼
┌─────────────────┐   ┌─────────────────┐   ┌──────────────┐
│  FastAPI LLM    │   │ FastAPI Vision  │   │  PostgreSQL  │
│  (Port 5000)    │   │  (Port 5001)    │   │  (Port 5432) │
│  - RAG System   │   │  - PyTorch      │   │              │
│  - ChromaDB     │   │  - EasyOCR      │   │              │
│  - Multi-LLM    │   │  - Detection    │   │              │
└─────────────────┘   └─────────────────┘   └──────────────┘
```

---

## 🚀 Quick Start

### Prerequisites

- **Java 17+** (for Spring Boot)
- **Python 3.9+** (for FastAPI services)
- **Node.js 18+** (for Angular)
- **PostgreSQL 15** (or use Docker)
- **Ollama** (for local LLM) or API keys for cloud LLMs

### Option 1: Docker Compose (Recommended)

```bash
# Clone the repository
git clone https://github.com/YOUR_USERNAME/ux-insight-platform.git
cd ux-insight-platform

# Copy environment file
cp .env.example .env
# Edit .env with your API keys

# Build and run
docker-compose up --build
```

**Note**: First build takes 15-30 minutes due to ML dependencies (PyTorch, CUDA, etc.)

### Option 2: Manual Setup

#### 1. Backend - Spring Boot

```bash
cd backend/springboot/ux_beta
mvn clean install
mvn spring-boot:run
```

#### 2. Backend - FastAPI LLM

```bash
cd backend/fastapi_llm
pip install -r requirements.txt
python populate_chroma.py  # Populate RAG database
uvicorn main:app --host 0.0.0.0 --port 5000
```

#### 3. Backend - FastAPI Vision

```bash
cd backend/fastapi_vision
pip install -r requirements.txt
uvicorn main:app --host 0.0.0.0 --port 5001
```

#### 4. Frontend - Angular

```bash
cd frontend
npm install
ng serve
```

#### 5. Database - PostgreSQL

```bash
# Create database
createdb -U postgres uxdb

# Run init script
psql -U postgres -d uxdb -f backend/postgres/init.sql
```

---

## 📊 Features

### ✅ Current Features

- **Screenshot Analysis**: Upload UI screenshots for AI-powered analysis
- **Interaction Tracking**: Upload JSON files with user interaction data
- **Vision Analysis**: PyTorch-based UI element detection
- **OCR Enhancement**: Text extraction from UI elements
- **Screen Classification**: Identify screen types (login, dashboard, etc.)
- **LLM Analysis**: RAG-powered UX insights
- **Multi-Image Support**: Analyze user journeys across screens
- **Dashboard**: View analysis history and statistics

### 🚧 In Progress (Refactoring)

- **Service Layer**: Extracting business logic from controllers
- **Proper Logging**: SLF4J for Java, python-json-logger for Python
- **DTOs**: Data Transfer Objects for clean API contracts
- **Validation**: Bean Validation and Pydantic models
- **Error Handling**: Centralized exception handling
- **API Documentation**: OpenAPI/Swagger docs
- **Testing**: Unit and integration tests

### 🔮 Planned Features

- **Real-time Analysis**: WebSocket-based live analysis
- **A/B Testing**: Compare multiple UI versions
- **Heatmap Generation**: Visualize interaction hotspots
- **Accessibility Scoring**: WCAG compliance analysis
- **Export Reports**: PDF/HTML report generation

---

## 🛠️ Technology Stack

### Backend

- **Spring Boot 3.5.3** - API Gateway and orchestration
- **FastAPI** - Python microservices
- **PostgreSQL 15** - Relational database
- **ChromaDB** - Vector database for RAG
- **PyTorch** - Computer vision models
- **EasyOCR** - Text extraction
- **Sentence Transformers** - Embeddings

### Frontend

- **Angular 20** - Modern SPA framework
- **Angular Material** - UI components
- **RxJS** - Reactive programming

### ML/AI

- **PyTorch TorchScript** - UI element detection models
- **EasyOCR** - Multi-language OCR
- **Ollama** - Local LLM inference
- **OpenAI/Mistral/DeepSeek** - Cloud LLM providers

---

## 📖 Documentation

- [Implementation Plan](docs/implementation_plan.md)
- [Logging Analysis](docs/logging_analysis.md)
- [Git Workflow](docs/git_workflow.md)
- [API Documentation](http://localhost:8080/swagger-ui.html) (when running)

---

## 🔄 Refactoring Progress

### Phase 1: Backend - Spring Boot ⏳
- [ ] Add SLF4J logging
- [ ] Create service layer
- [ ] Add DTOs and validation
- [ ] Add exception handling
- [ ] Add OpenAPI documentation

### Phase 2: Backend - FastAPI Services ⏳
- [ ] Restructure projects
- [ ] Add proper logging
- [ ] Add Pydantic models
- [ ] Add error handling
- [ ] Add API documentation

### Phase 3: Frontend ⏳
- [ ] Add state management (NgRx)
- [ ] Improve error handling
- [ ] Add loading states
- [ ] Enhance type safety

### Phase 4: Testing & Documentation ⏳
- [ ] Unit tests
- [ ] Integration tests
- [ ] API documentation
- [ ] User guides

---

## 🤝 Contributing

This project is currently under active refactoring. Contributions are welcome after the refactoring is complete.

---

## 📝 License

MIT License - See LICENSE file for details

---

## 👥 Authors

- **YACIN** - Initial work and refactoring

---

## 🙏 Acknowledgments

- WebUI models for UI element detection
- EasyOCR for text extraction
- ChromaDB for vector database
- Ollama for local LLM inference

---

## 📧 Contact

For questions or feedback, please open an issue on GitHub.

---

**Note**: This project is currently being refactored to industry standards. The main branch contains the working version, and the develop branch contains ongoing refactoring work.
