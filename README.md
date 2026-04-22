## SafeZap 
SafeZap is a WhatsApp-based assistant designed to help users identify potential digital scams using artificial intelligence.

The system allows users to analyze suspicious messages directly from their own WhatsApp by simply forwarding the message or using a command, providing clear and simple explanations especially useful for elderly or non-technical users.

---

## Features
WhatsApp integration using Node.js (whatsapp-web.js)
AI-powered analysis using local LLM (Ollama - Mistral)
Detection of common Brazilian scams (PIX, phishing, fake support, etc.)
Simple and accessible explanations
On-demand analysis (no automatic spam replies)

---

## How It Works
1. User receives a suspicious message
2. User sends it using:
* /analisar "message"
* or by forwarding the message
3. The bot captures the message
4. It sends the message to a Java Spring Boot API
5. The API processes and sends it to a local AI model
6. The AI analyzes and classifies the message
7. A simple explanation is returned to the user

---

## Tech Stack
* **Backend:**  Java + Spring Boot
* **Bot:** Node.js + whatsapp-web.js
* **AI:** Ollama (Mistral model)
* **Communication:** REST API

---

## Setup
### 1. Clone the repository
```bash
git clone https://github.com/dannyykenji/safezap.git
cd safezap
```
### 2. Run the backend (Spring Boot)

You can run the project using IntelliJ or Maven.
```bash
.\mvnw.cmd spring-boot:run
```
### 3. Start the AI (Ollama)
```bash
ollama run mistral
```
Make sure Ollama is installed and running.

### 4. Run the WhatsApp bot
```bash
cd whatsapp-bot
npm install
node index.js
```
Scan the QR Code with WhatsApp Web.

## Usage
### 1. Command
```bash
/analisar "your message here"
```

### 2. Forward a suspicious message to yourself to analyze it.


---

## Project Goals
* Help prevent digital scams
* Provide accessible explanations for vulnerable users
* Demonstrate real-world AI integration

---

## Disclaimer
* This project is for educational purposes.
* AI responses may not be 100% accurate.
