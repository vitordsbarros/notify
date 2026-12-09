# Notify

A simple Java notification system designed to demonstrate object-oriented programming, interface-based abstraction, and the Strategy Design Pattern.

## Overview

**Notify** is a Java project that demonstrates how a notification system can support multiple delivery channels through a common interface.

The application separates notification data from delivery providers, allowing the same notification to be processed by different implementations without changing the core notification structure.

Currently, the project includes three notification providers:

- **Email** – Uses the recipient's email address.
- **SMS** – Uses the recipient's phone number.
- **WhatsApp** – Uses the recipient's phone number.

> **Note:** This project currently simulates notification delivery by generating formatted output. It does not integrate with external email, SMS, or WhatsApp APIs.

## Features

- Multiple notification channels.
- Shared notification interface.
- Separation of data models and delivery logic.
- Reusable notification objects.
- Extensible provider architecture.
- Demonstration of object-oriented programming principles.

## Project Structure

```text
notify/
├── entities/
│   ├── Message.java
│   ├── Notification.java
│   └── User.java
│
├── services/
│   ├── INotificationProvider.java
│   ├── NotificationEmailProvider.java
│   ├── NotificationSmsProvider.java
│   └── NotificationWhatsappProvider.java
│
└── App.java
```

### Architecture

The project is organized into two main packages:

**Entities**

Contains the classes responsible for representing the application's data:

- `User`: Stores the recipient's name, email address, and phone number.
- `Message`: Represents the content of a notification.
- `Notification`: Combines a user and a message into a single notification object.

**Services**

Contains the notification providers and their common interface:

- `INotificationProvider`: Defines the contract that every notification provider must implement.
- `NotificationEmailProvider`: Handles email notification formatting.
- `NotificationSmsProvider`: Handles SMS notification formatting.
- `NotificationWhatsappProvider`: Handles WhatsApp notification formatting.

## How It Works

The notification process follows a simple workflow:

1. A `User` object is created with the recipient's information.
2. A `Message` object is created with the notification content.
3. Both objects are combined into a `Notification`.
4. A notification provider is instantiated.
5. The provider processes the notification through the `send()` method.
6. The formatted result is returned and displayed.

## Usage Example

```java
public class App {
    void main(){
        User user = new User("Username", "meuEmail@gmail.com", "+00 00 0-0000-0000");
        Message message = new Message("Mensagem enviada com sucesso!");
        Notification notification = new Notification(user, message);

        INotificationProvider emailProvider = new NotificationEmailProvider();
        INotificationProvider smsProvider = new NotificationSmsProvider();
        INotificationProvider whatsappProvider = new NotificationWhatsappProvider();

        IO.println(emailProvider.send(notification));
        IO.println(smsProvider.send(notification));
        IO.println(whatsappProvider.send(notification));
    }
}
```

## Design Principles

### Interface-Based Abstraction

All notification providers implement the `INotificationProvider` interface.

This establishes a common contract through which different notification channels can be accessed consistently.

### Strategy Design Pattern

The project demonstrates the Strategy Design Pattern by encapsulating each notification channel in its own implementation.

Instead of depending on a specific provider, the application can work with the `INotificationProvider` interface.

This makes it easier to introduce new notification channels without modifying the existing notification entities.

### Separation of Concerns

The project separates:

- Data representation (`entities`).
- Notification delivery logic (`services`).
- Application execution (`App.java`).

This organization improves code readability, maintainability, and extensibility.

## Future Improvements

Possible improvements for future versions include:

- Integrating real email delivery through SMTP.
- Implementing SMS delivery through an external provider.
- Integrating the WhatsApp Business API.
- Adding exception handling and input validation.
- Introducing automated unit tests.
- Implementing dependency injection.
- Adding notification status tracking.

## Getting Started

### Prerequisites

- Java Development Kit (JDK).
- An IDE such as IntelliJ IDEA, Eclipse, or Visual Studio Code.

### Running the Project

1. Clone the repository:

```bash
git clone https://github.com/vitordsbarros/notify.git
```

2. Navigate to the project directory:

```bash
cd notify
```

3. Open the project in your preferred Java IDE.

4. Run `App.java` using a JDK compatible with the Java source syntax used by the project.

## Author

**Vitor S. Barros**

GitHub: [@vitordsbarros](https://github.com/vitordsbarros)

---

This project is part of my journey in software development, focusing on Java, object-oriented programming, software design principles, and backend engineering.
