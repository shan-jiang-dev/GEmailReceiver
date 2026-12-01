<div align="center">

<img src="src/main/resources/static/images/snail-mail-logo.png" width="180" alt="Snail Mail Logo">

## Snail Mail - A Cute Little Corner for Emails
Snail Mail is a Java Spring Boot application that integrates with Gmail using IMAP to retrieve and manage emails. It automatically checks for newly received emails and provides an intuitive web interface for viewing emails and sending emails.

</div>

## App Screenshots

**Inbox**

<img src="src/main/resources/static/images/inbox.png"  alt="Homepage layout">

**Compose a New Email**

<img src="src/main/resources/static/images/compose-new-email.png" alt="send mail modal">

## Related Project

This project is part of the SnailMail email management system and works alongside [SnailMailSender](https://github.com/shan-jiang-dev/SnailMailSender), which handles email composition and sending.

## Features

- **Gmail Integration:** Connects to Gmail using IMAP to retrieve incoming emails.

- **Automatic Email Retrieval:** Fetches existing emails when the application starts.

- **New Email Notifications:** Automatically checks for newly received emails every 10 seconds.

- **Email Inbox:** Displays email senders, subjects, and received dates.

- **Email Details:** Click on an email to view its full content.

- **Send Emails:** Send emails through an integrated email-sending service.

- **Dynamic Web Interface:** Uses Thymeleaf to render email information dynamically.

- **Email Sorting:** Displays emails in chronological order, with the newest emails first.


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
