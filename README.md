# RAG-Based Chat Application
# Spring Boot + Ollama + Prompt Builder

This project demonstrates a Retrieval-Augmented Generation (RAG) system built using Spring Boot and Ollama, enabling intelligent question-answering over uploaded documents (PDFs/text) using semantic search + prompt building.
Features
PDF upload and text extraction Document chunking Embedding generation Semantic search (Top-K chunks) Context building LLM response using Ollama End-to-end RAG pipeline Fully testable via Postman

# RAG Flow
PDF Upload → Text Extraction → Chunking → Embeddings → Semantic Search → Context Building → Context + Question → LLM → Answer ✅ All steps are implemented

# Tech Stack
Java 17 Spring Boot 3.5 Apache PDFBox / Tika Ollama (local LLM)

# REST APIs
Postman Prerequisites Java 17+ Ollama installed and running brew install ollama ollama serve ollama pull llama3.2

# Run Application
./mvnw spring-boot:run

# App runs on http://localhost:8080
APIs
Upload PDF POST /api/rag/upload

# Chat (RAG)
POST /api/rag/chat

# Request:
{
    "question" :"I am mohana"
}
# Sample Response:
{
    "answer": "Hello! I don't have any information about you, Mohana. Could you please provide more context or ask a question? I'm here to help!"
}

# Current Status
PDF ingestion ✅ Context injection ✅ RAG working end-to-end ✅ Ollama LLM integration ✅

# Planned Enhancements
Vector DB integration Streaming responses Source citations Prompt optimization Docker & Kubernetes support

# Author
** Mohana P ** Lead Consultant – Java & Microservices Engineer Exploring AI, RAG, and LLM integration with Spring Boot

# Contributions
This project is built as a real-world GenAI backend reference for Java developers moving into AI + Microservices. Contributions and improvements are welcome.
