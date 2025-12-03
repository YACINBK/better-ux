# KNOWLEDGE TRANSFER DOCUMENT FOR LLM CONTINUATION
## UX Insight Project - Stage Report Generation

### PROJECT CONTEXT
**User**: YACIN  
**Project**: beta_ux_project  
**Location**: C:\Users\YACIN\Desktop\beta_ux_project  
**Current Task**: Converting PDF school template to LaTeX report in French  
**School**: Université de Sousse - Ecole Nationale d'Ingénieurs de Sousse  

### CURRENT STATUS
- Successfully converted PDF template to Markdown using marker_single tool
- Created comprehensive French content for sections 1.3 and 1.4
- Need to continue with remaining sections and complete LaTeX conversion
- User prefers direct LaTeX code for Overleaf compilation

### TECHNICAL STACK (PROJECT DETAILS)
**Architecture**: Microservices
- **Frontend**: Angular + TypeScript
- **Backend**: Spring Boot (Gateway) + FastAPI (Services)
- **Database**: PostgreSQL + ChromaDB (vector DB)
- **ML/CV**: PyTorch, FCOS, ResNet-50, EasyOCR
- **LLM**: Ollama (DeepSeek Coder 6.7B, Mistral)
- **Deployment**: Docker + docker-compose
- **Documentation**: LaTeX + Marker (PDF→Markdown conversion)

### PROJECT PURPOSE
Automated UX analysis system that:
1. Detects UI elements in screenshots using computer vision
2. Classifies screen types (login, dashboard, etc.)
3. Extracts text using OCR
4. Generates UX recommendations using RAG + LLM
5. Integrates user interaction data for enhanced analysis

### SCHOOL TEMPLATE REQUIREMENTS
**Language**: French  
**Format**: LaTeX  
**Length**: 25-30 pages  
**Structure**: 
- Cover page (reserved for school template)
- Remerciements
- Sommaire (automatic)
- Fiche-synthèse du stage (table format)
- Chapter 1: Organisme d'accueil et problématique traitée (4-5 pages)
- Chapter 2: Analyse des besoins et conception (5-7 pages)
- Chapter 3: Réalisation (4-6 pages)
- Conclusion générale
- Mon bilan de compétences
- Références
- Annexes
- Principales recommandations

### COMPLETED SECTIONS
✅ **1.3. Problématique traitée et travail demandé** - Complete French content  
✅ **1.4. Démarche-Méthodologie utilisée** - Complete French content  
✅ **Fiche-synthèse du stage** - Table with longtable package (multipage support)

### REMAINING SECTIONS TO COMPLETE
❌ **1.1. Introduction**  
❌ **1.2. Présentation de l'entreprise** (1.2.1, 1.2.2)  
❌ **1.5. Chronogramme des tâches** (table format)  
❌ **1.6. Conclusion**  
❌ **Chapter 2**: All sections (2.1-2.5)  
❌ **Chapter 3**: All sections (3.1-3.6)  
❌ **Conclusion générale**  
❌ **Mon bilan de compétences** (table format)  
❌ **Références**  
❌ **Annexes**  
❌ **Principales recommandations**  

### LATEX PACKAGES REQUIRED
```latex
\usepackage[utf8]{inputenc}
\usepackage[french]{babel}
\usepackage{geometry}
\usepackage{graphicx}
\usepackage{hyperref}
\usepackage{longtable}
\usepackage{array}
\usepackage{ragged2e}
\usepackage{enumitem}
\usepackage{needspace}
\usepackage{float}
\usepackage{placeins}
\usepackage{xcolor}
\usepackage{tikz}
```

### LATEX FORMATTING RULES
- **Font**: Times 12pt (body), Times 14pt (main titles)
- **Spacing**: 12pt before titles, 6pt after
- **Alignment**: Justified text
- **Tables**: Captions above, Times 10pt
- **Figures**: Captions below, Times 10pt
- **Page breaks**: Avoid orphaned titles
- **Multipage tables**: Use longtable package

### KEY TECHNICAL DETAILS FOR CONTENT
**Computer Vision Pipeline**:
- FCOS + ResNet-50 for UI element detection
- ResNet-50 for screen classification (20 types, 90%+ accuracy)
- EasyOCR for text extraction
- TorchScript optimization for production

**LLM Integration**:
- DeepSeek Coder 6.7B for technical analysis
- Mistral for readability enhancement
- Ollama for local deployment
- RAG with ChromaDB + BAAI/bge-small-en-v1.5 embeddings

**Data Collection**:
- Web scraping with Puppeteer
- Simulated user interaction data
- JSON format for tracking data
- Integration via IoU mapping

### USER PREFERENCES
- **Output**: Direct LaTeX code for Overleaf
- **Language**: Professional French
- **Style**: Academic, technical but accessible
- **Tables**: Use longtable for multipage support
- **Images**: Placeholder comments for manual insertion
- **Quality**: Professional, following school standards

### FILES TO REFERENCE
- **Template**: `Modele_Rapport_Stage dete.md` (converted from PDF)
- **Project**: `backend/` directory structure
- **Docker**: `docker-compose.yml`
- **Frontend**: `backend/frontend/` (Angular)
- **APIs**: `backend/fastapi_llm/main.py`, `backend/fastapi_vision/main.py`

### NEXT IMMEDIATE TASKS
1. Complete sections 1.1, 1.2, 1.5, 1.6 for Chapter 1
2. Develop all sections for Chapter 2 (Analysis & Design)
3. Develop all sections for Chapter 3 (Implementation)
4. Create conclusion and competency sections
5. Format references and appendices
6. Ensure proper LaTeX compilation

### CRITICAL SUCCESS FACTORS
- Maintain French academic writing style
- Follow exact school template structure
- Use proper LaTeX formatting (Times font, spacing, etc.)
- Include technical depth while remaining accessible
- Ensure all tables use longtable for multipage support
- Provide placeholder comments for image insertion

### USER COMMUNICATION STYLE
- Direct, technical, professional
- Prefers specific LaTeX code over explanations
- Wants complete, copy-paste ready solutions
- Focuses on practical implementation
- Values quality and adherence to standards

### TECHNICAL CONSTRAINTS
- Must compile in Overleaf
- French language throughout
- School template compliance mandatory
- Professional academic presentation
- 25-30 page target length
- Multipage table support required

This document provides complete context for another LLM to continue the work seamlessly, maintaining the same quality and approach established in the current session.
