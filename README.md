<div align="center">

<img src="src/main/resources/static/images/mailbee-logo.png" width="180" alt="MailBee Logo">

A Java Spring Boot application that integrates with Gmail using IMAP to retrieve and process emails.

</div>

## App Screenshots

Homepage
<img src="src/main/resources/static/images/homepage.png"  alt="Homepage layout">

Compose a New Email
<img src="src/main/resources/static/images/compose-new-email.png" alt="send mail modal">

## Features

- **Gmail Integration:** Connect to Gmail using the IMAP protocol.
- **Initial Email Fetch:** Automatically retrieve existing emails when the Spring Boot application starts.
- **Automatic Email Checking:** Check for newly received emails every 10 seconds.
- **Email Processing:** Extract the sender, subject, received date, and email content.
- **Email Object Mapping:** Convert JavaMail `Message` objects into custom `Email` objects.
- **Email Content Extraction:** Support plain text and multipart email content.
- **Web Interface:** Display retrieved emails in an HTML table using Thymeleaf.

## Tech Stack

- Java 21
- Spring Boot 4.2.0
- Spring MVC
- Spring Mail / Jakarta Mail
- Thymeleaf
- Lombok
- Maven
- Bootstrap

## Project Structure

```text
GEmailReceiver
│
├── src/main/java/com/example/GEmailReceiver
│   │
│   ├── Controller
│   │   └── GEmailReceiverController.java
│   │
│   ├── Entity
│   │   └── Email.java
│   │
│   ├── Service
│   │   └── GEmailReceiverService.java
│   │
│   └── GEmailReceiverApplication.java
│
├── src/main/resources
│   └── templates
│       └── inbox.html
│
└── pom.xml
```

## Application Workflow

### 1. Connect to Gmail

The application uses IMAP to connect to the Gmail server.

Connection settings include:
- Host: `imap.gmail.com`
- Port: `993`
- SSL: Enabled

### 2. Retrieve Emails

When the application starts, `@PostConstruct` automatically calls `initialMails()` to retrieve existing emails from the Inbox.

### 3. Process Email Data

The application uses JavaMail's `Message` object to retrieve email information.

Each email is converted into a custom `Email` object containing:

- From
- Subject
- Received Date
- Content

### 4. Check for New Emails

The application uses Spring's `@Scheduled` annotation to check the Inbox every second.

When new emails are detected, they are retrieved and added to the email list.

### 5. Display Emails

The Controller retrieves the email list from the Service and passes it to the Thymeleaf View using `Model.addAttribute()`.

Thymeleaf uses `th:each` to iterate through the email list and display each email in an HTML table.

## Key Concepts

This project demonstrates the following Java and Spring Boot concepts:

- Dependency Injection
- Spring `@Service` and `@Controller`
- `@PostConstruct` lifecycle annotation
- `@Scheduled` task scheduling
- JavaMail `Session`, `Store`, `Folder`, and `Message`
- Java Collections (`List` and `ArrayList`)
- Java Enhanced For Loop
- Exception Handling
- Spring MVC `Model` and `model.addAttribute()`
- Thymeleaf template expressions (`th:each` and `th:text`)
- MIME and multipart email processing

## Getting Started

### Prerequisites

- Java 21 or later
- Maven
- A Gmail account with IMAP access enabled
- A Gmail App Password

### Configuration

Before running the application, configure your Gmail credentials.

For security, store your Gmail address and App Password in environment variables rather than hardcoding them in the source code.

Example:

```text
GMAIL_USERNAME=your-email@gmail.com
GMAIL_APP_PASSWORD=your-app-password
```

Update the Gmail connection code to read these environment variables.

### Run the Application

Clone the repository:

```bash
git clone https://github.com/shan-jiang-dev/GEmailReceiver.git
```

Navigate to the project directory:

```bash
cd GEmailReceiver
```

Run the application using Maven:

```bash
./mvnw spring-boot:run
```

Open your browser and visit:

```text
http://localhost:8080/
```

## License

This project is licensed under the MIT License.
