🕒 Lunch & Tea Reminder Scheduler

A Spring Boot scheduler application that automatically sends reminder emails to users at designated times for lunch and tea breaks. Designed to help teams stay on track and improve work-life balance.

Features

✅ Schedule daily email reminders

✅ Configurable times for lunch and tea breaks

✅ Fetches user data from the database dynamically

✅ Spring Boot + Java + Spring Data JPA + MySQL (or H2)

✅ Cron-based scheduler for precise timing

✅ Extensible for other reminders or notifications

Tech Stack

Backend: Spring Boot

Database: MySQL / H2 (in-memory for testing)

Scheduler: @Scheduled with Cron expressions

Email: JavaMailSender / Spring Boot Mail

Build Tool: Maven

Getting Started
1. Clone the repository
git clone https://github.com/Fatimaa1003/scheduled-task-engine.git
cd scheduled-task-engine

2. Configure database

Update application.properties with your database credentials:

spring.datasource.url=jdbc:mysql://localhost:3306/your_db_name
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

3. Configure mail settings
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-email-app-password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true


Note: For Gmail, use an App Password for authentication.

4. Run the application
mvn spring-boot:run


The scheduler will automatically start and send emails at the configured times.

Cron Schedule Examples
Task	Cron Expression	Time
Lunch Reminder	0 30 12 * * ?	12:30 PM daily
Tea Reminder	0 30 16 * * ?	4:30 PM daily
Project Structure
src/main/java
 └─ com.scheduler.example
     ├─ controller   → API controllers (optional)
     ├─ dto          → Data Transfer Objects
     ├─ entity       → JPA Entities
     ├─ repo         → Spring Data Repositories
     ├─ service      → Business logic & scheduler
     └─ SchedulerApplication.java → Spring Boot main class

How it Works

Users are stored in the database with their email details.

BreakReminderSchedulerService runs at scheduled times.

It fetches all users from the database.

Sends a reminder email to each user.

Future Improvements

Add a web interface for users to set their preferred reminder times

Support SMS notifications in addition to email

Multi-language email templates

Configurable holidays and weekends

