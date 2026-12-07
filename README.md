# Practical Spring AI with Ollama

### Build Real-World AI Applications with Spring Boot and the Java Ecosystem

![Practical Spring AI with Ollama by Unni Mana](assets/book-cover.png)

**Learn Spring AI. Explore Ollama. Build Intelligent Java Applications.**

[![Buy on Amazon](https://img.shields.io/badge/Buy%20the%20Book-Amazon-orange?style=for-the-badge&logo=amazon)](https://www.amazon.com/dp/B0HV3NF3Y5)
[![Source Code](https://img.shields.io/badge/Source%20Code-GitHub-black?style=for-the-badge&logo=github)](https://github.com/unnivm/practical-spring-ai)

---

## Bring Generative AI into Your Java Applications

Artificial Intelligence is transforming software development. With large language models, developers can build applications that understand natural language, retrieve information, interact with external tools, and generate intelligent responses.

But do Java developers need to switch to Python to build AI-powered applications?

**Absolutely not!**

With **Spring AI, Spring Boot, and Ollama**, you can bring modern AI capabilities directly into the Java ecosystem.

This repository contains the companion source code for the book **Practical Spring AI with Ollama**, written by **Unni Mana**.

Through one integrated hands-on application, you will explore five important capabilities of modern AI application development.

## What You Will Learn

### 1. Build an AI Chatbot with Spring AI and Ollama

Learn how to integrate a locally running language model into a Spring Boot application.

- Connect Spring AI with Ollama.
- Send prompts to a language model.
- Process AI-generated responses.
- Build conversational application functionality.

### 2. Retrieval-Augmented Generation (RAG)

Make your AI application work with your own information.

- Load information from text files.
- Split documents into manageable chunks.
- Generate embeddings.
- Retrieve relevant information using vector search.
- Provide contextual information to the language model.

### 3. Function Calling and Tool Integration

Go beyond simple question-and-answer interactions.

Learn how an AI model can interact with application-defined functions and tools to perform useful operations.

### 4. Embeddings and Vector Databases

Understand the technology behind semantic search and retrieval-augmented generation.

- Understand what embeddings are.
- Learn how text is represented as vectors.
- Explore vector similarity and information retrieval.
- Understand how vector databases fit into AI applications.

### 5. Build AI-Powered REST APIs with Spring Boot

Bring AI capabilities into conventional backend applications.

Learn how to expose AI functionality through REST endpoints and integrate it into a Spring Boot application architecture.

---

## One Integrated Hands-On Application

All five capabilities come together in one practical application.

Instead of exploring isolated code snippets, you will understand how the different building blocks of Spring AI work together.

```text
                 Spring Boot Application
                          |
                          v
                       Spring AI
                          |
          +---------------+---------------+
          |               |               |
          v               v               v
       Chatbot           RAG         Function Calling
          |               |               |
          v               v               v
        Ollama       Text Files       Application Tools
                          |
                          v
                   Embeddings
                          |
                          v
                   Vector Store
```

The result is a practical foundation for building your own AI-powered Java applications.

---

## Repository Structure

The source code is organized by book chapters.

```text
practical-spring-ai/
│
├── chapter1/
├── chapter2/
├── chapter3/
├── chapter4/
├── chapter5/
├── chapter6/
├── chapter7/
├── chapter8/
│
├── assets/
│   └── book-cover.png
│
├── LICENSE
└── README.md
```

Each chapter folder contains the corresponding source code.

Browse the folders to follow the implementation as you progress through the book.

---

## Getting Started

### Prerequisites

Check the individual chapter projects for their exact requirements. Typical tools include:

- Java Development Kit (JDK).
- Maven.
- Ollama.
- A compatible Ollama language model.
- A compatible embedding model for RAG functionality.

### Step 1: Clone the repository

```bash
git clone https://github.com/unnivm/practical-spring-ai.git

cd practical-spring-ai
```

### Step 2: Install Ollama

Download Ollama:

https://ollama.com/

Start the Ollama service and download the model specified in the relevant chapter.

For example:

```bash
ollama pull llama3.1
```

Use the exact model configured in your chapter project if it differs.

### Step 3: Explore the chapters

Navigate to a chapter folder:

```bash
cd chapter1
```

Follow the instructions and configuration provided in that chapter before running the application.

---

## Who Is This Book For?

This book is designed for developers who want to explore Generative AI without leaving the Java ecosystem.

It is particularly useful for:

- Java developers interested in Generative AI.
- Spring Boot developers exploring AI integration.
- Backend engineers building AI-powered REST services.
- Developers interested in local LLMs and Ollama.
- Software engineers learning Retrieval-Augmented Generation.
- Developers exploring embeddings, vector databases, and tool calling.

Basic knowledge of Java and Spring Boot will help you get the most out of the examples.

---

## Why Spring AI and Ollama?

**Spring AI** provides familiar abstractions for integrating AI capabilities into Spring applications.

**Ollama** makes it possible to run compatible language models locally.

Together, they provide a practical way to experiment with AI-powered applications using technologies Java developers already understand.

---

## Get the Book

Ready to build your own AI-powered Java applications?

**Practical Spring AI with Ollama**

*Build Real-World AI Applications with Spring Boot and the Java Ecosystem.*

**Author:** Unni Mana

[**Get your copy on Amazon →**](https://www.amazon.com/dp/B0HV3NF3Y5)

---

## Contributing

Found an issue or have a suggestion?

Feel free to open an issue or submit a pull request.

Contributions that improve the examples, documentation, and developer experience are welcome.

---

## License

This repository is distributed under the [Apache License 2.0](LICENSE).

---

**Built for Java developers exploring the world of Generative AI.**

[GitHub](https://github.com/unnivm) | [Book on Amazon](https://www.amazon.com/dp/B0HV3NF3Y5)

## Support the Book

If this repository helped you, please consider leaving an honest review on Amazon. Your feedback helps other Java developers discover the book and decide whether it's right for them.

[**Leave a review on Amazon →**](https://www.amazon.com/dp/B0HV3NF3Y5)

Thank you for your support!