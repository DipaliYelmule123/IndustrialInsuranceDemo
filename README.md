# Industrial Insurance Project - Backend

This is a Spring Boot 4.0.5 backend application for the Industrial Insurance system, utilizing Java 17 and MySQL.

## 🚀 Getting Started

### 1. Database Configuration
Ensure you have MySQL running and create a database named `insurance`. Update the `src/main/resources/application.properties` with your local credentials.

* **Database URL:** `jdbc:mysql://localhost:3306/insurance`

### 2. Email Service (Forgot Password)
The email notification system is currently **disabled (commented out)** in the properties file to allow for seamless local testing of other features without requiring SMTP credentials immediately.

To enable the Forgot Password email functionality:
1. Create a free account at [Mailtrap.io](https://mailtrap.io).
2. Navigate to your **Inboxes** -> **SMTP Settings**.
3. Open `src/main/resources/application.properties`.
4. **Uncomment** the mail configuration lines and enter your unique Mailtrap credentials:

   ```properties
   # spring.mail.host=sandbox.smtp.mailtrap.io
   # spring.mail.port=2525
   # spring.mail.username=YOUR_USERNAME
   # spring.mail.password=YOUR_PASSWORD