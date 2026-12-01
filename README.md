<div align="center">

<img src="src/main/resources/static/images/snail-mail-logo.png" width="180" alt="Snail Mail Logo">

## Snail Mail - A Cute Little Corner for Emails
Snail Mail is a Java Spring Boot application that integrates with Gmail using IMAP to retrieve and manage emails. It automatically checks for newly received emails and provides an intuitive cute web interface for viewing emails and sending emails.

The system consists of two independent Spring Boot applications: **SnailMail Receiver** using IMAP to retrieve and manage emails, and **SnailMail Sender** using SMTP to compose and send outgoing emails.

</div>

## App Screenshots

**Inbox**

<img src="src/main/resources/static/images/inbox.png"  alt="Homepage layout">

**Compose a New Email**

<img src="src/main/resources/static/images/compose-new-email.png" alt="send mail modal">

## Related Project

This project is part of the SnailMail email management system and works alongside [SnailMailSender](https://github.com/shan-jiang-dev/SnailMailSender), which handles email composition and sending.

## Features

- **Gmail Integration** – Connect to Gmail using IMAP to retrieve incoming emails.
- **Automatic Email Retrieval** – Fetch existing emails when the application starts.
- **New Email Detection** – Automatically check for newly received emails.
- **Email Inbox** – Display email senders, subjects, and received dates.
- **Email Details** – View the full content of individual emails.
- **Email Sorting** – Organize emails chronologically, with the newest emails first.
- **Email Composition** – Compose and send emails through the integrated sending service.
- **Dynamic Web Interface** – Render email information dynamically using Thymeleaf.

## Architecture

SnailMail is organized into two independent Spring Boot applications, each responsible for a specific email-related function.

| Service | Responsibility | Protocol |
|---|---|---|
| SnailMail Receiver | Retrieve and manage incoming emails | IMAP |
| SnailMail Sender | Compose and send outgoing emails | SMTP |

### Project Repositories

- [SnailMail Receiver](https://github.com/shan-jiang-dev/SnailMail) – Handles incoming emails and inbox management.
- [SnailMail Sender](https://github.com/shan-jiang-dev/SnailMailSender) – Handles outgoing email composition and delivery.

Each service maintains its own GitHub repository, Spring Boot application, dependencies, and configuration.


## Project Structure

### SnailMail Receiver

```text
SnailMail/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/GEmailReceiver/
│       │       ├── Controller/
│       │       │   └── GEmailReceiverController.java
│       │       │
│       │       ├── Entity/
│       │       │   └── Email.java
│       │       │
│       │       ├── Service/
│       │       │   └── GEmailReceiverService.java
│       │       │
│       │       └── GEmailReceiverApplication.java
│       │
│       └── resources/
│           ├── templates/
│           │   └── inbox.html
│           └── application.properties
│
├── pom.xml
└── README.md
```

### SnailMail Sender

See the [SnailMail Sender repository](https://github.com/shan-jiang-dev/SnailMailSender) for its source code and project structure.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Spring Boot 4.2 | Backend Framework |
| Spring MVC | Web Layer |
| Spring Mail / Jakarta Mail | Email Integration |
| Thymeleaf | Server-side Rendering |
| Bootstrap | Frontend Styling |
| Lombok | Reduce Boilerplate Code |
| Maven | Dependency Management |
| Gmail IMAP / SMTP | Email Communication |

## Application Workflow

### 1. Connect to Gmail

The Receiver application establishes a connection to Gmail using IMAP.

- Host: `imap.gmail.com`
- Port: `993`
- SSL: Enabled

### 2. Retrieve Existing Emails

When the application starts, `@PostConstruct` triggers the initial email retrieval process.

The application connects to the Gmail Inbox and retrieves existing messages.

### 3. Process Email Data

JavaMail's `Message` object is used to extract email information.

Each message is converted into a custom `Email` object containing:

- Sender
- Subject
- Received Date
- Email Content

### 4. Detect New Emails

Spring's `@Scheduled` annotation periodically checks the Inbox for newly received messages and updates the email list.

### 5. Display Emails

The Controller retrieves email data from the Service layer and passes it to the Thymeleaf view using `Model.addAttribute()`.

Thymeleaf expressions such as `th:each` and `th:text` dynamically render email information on the inbox page.

### 6. Send Emails

The Sender application uses Spring's `JavaMailSender` and `SimpleMailMessage` to compose and deliver outgoing emails through Gmail SMTP.

## Key Concepts

This project demonstrates practical implementation of Java and Spring Boot concepts:

- Dependency Injection
- Spring `@Service` and `@Controller`
- Spring MVC and Model
- `@PostConstruct` lifecycle annotation
- `@Scheduled` task scheduling
- JavaMail `Session`, `Store`, `Folder`, and `Message`
- Java Collections (`List` and `ArrayList`)
- Exception Handling
- Thymeleaf template expressions
- MIME and multipart email processing
- SMTP and IMAP protocols

## 🚀 Getting Started

### Prerequisites

- Java 21 or later
- Maven
- A Gmail account
- Gmail App Password
- IMAP access enabled

### 1. Clone the Repository

```bash
git clone https://github.com/shan-jiang-dev/SnailMail.git
cd SnailMail
```

### 2. Configure Gmail Credentials

Configure your Gmail username and App Password in the application's configuration.

For security, use environment variables instead of hardcoding credentials.

```text
GMAIL_USERNAME=your-email@gmail.com
GMAIL_APP_PASSWORD=your-app-password
```

Make sure the application configuration reads these environment variables.

### 3. Run the Application

```bash
./mvnw spring-boot:run
```

### 4. Open in Browser

```text
http://localhost:8080
```

## Related Project

[SnailMail Sender](https://github.com/shan-jiang-dev/SnailMailSender) is the companion application responsible for sending outgoing emails.

Together, the two applications provide the core functionality of the SnailMail email management system.

## License

This project is licensed under the MIT License.


