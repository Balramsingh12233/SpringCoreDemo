# Spring Core – IoC & Dependency Injection

A hands-on Java project demonstrating the fundamentals of Spring Core, focusing on the Inversion of Control (IoC) container, Bean management, and Dependency Injection.

## 🚀 Concepts Covered

- **IoC Container:** Understanding how Spring manages application objects.
- **ApplicationContext:** Initializing and accessing the Spring Container.
- **Java-Based Configuration:** Configuring Spring using `@Configuration`.
- **Bean Management:** Creating and registering beans using `@Bean`.
- **Component Scanning:** Automatically discovering components using `@ComponentScan`.
- **Dependency Injection:** Injecting dependencies through constructor injection.
- **@Component vs @Bean:** Understanding the difference between automatic component registration and manual bean configuration.
- **@Primary:** Resolving ambiguity when multiple beans implement the same interface.

## 🛠️ Technologies Used

- Java
- Spring Framework (Spring Context)
- Apache Maven
- IntelliJ IDEA

## 📂 Project Structure

```text
src/main/java/
└── qzoxforge/com/
    ├── Main.java
    ├── AppConfig.java
    ├── User.java
    ├── OrderService.java
    └── payment/
        ├── PaymentService.java
        ├── UPIpayment.java
        └── CradPayment.java
```

## ⚙️ How It Works

1. `Main.java` initializes the Spring IoC Container using `AnnotationConfigApplicationContext`.
2. `AppConfig.java` defines beans using `@Bean` methods.
3. `OrderService` receives `PaymentService` through constructor injection.
4. Spring automatically resolves the dependency and provides the registered payment implementation.
5. The application executes the order and payment operations.

## ▶️ Run the Project

Clone the repository:

```bash
git clone <your-repository-url>
```

Navigate to the project directory:

```bash
cd SpringCoreDemo
```

Build the project:

```bash
mvn clean install
```

Run `Main.java` from your IDE.

## 📌 Sample Output

```text
Paying by UPI
Order Placed
Balram
```

## 🎯 Learning Objective

To understand how Spring manages object creation, configuration, and dependency relationships, reducing manual object management and promoting loosely coupled application design.
