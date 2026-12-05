# Online Shop

## 1. Project Overview

Online Shop is a Java-based console application that simulates an online shopping system. It provides essential e-commerce functionalities, including user registration and authentication, profile and address management, product browsing, category navigation, product search and filtering, product details, reviews, and shopping cart management.

The application is designed using a modular, layered architecture, with an emphasis on separation of concerns, maintainability, and the SOLID principles.

This project is developed as part of the Software Design Principles course at Amirkabir University of Technology.

## 2. Team Members

- **Ilkai Farivar**
- **Fateme Vaziri**

## 3. Project Structure

The project follows a modular architecture consisting of three main packages: `model`, `service`, and `cli`.

```text
online-shop/
├── pom.xml
├── .gitignore
└── src/
    └── main/
        └── java/
            └── org/
                └── example/
                    ├── Main.java
                    │
                    ├── model/
                    │   ├── Address.java
                    │   ├── Cart.java
                    │   ├── CartLine.java
                    │   ├── CartView.java
                    │   ├── Category.java
                    │   ├── CategoryId.java
                    │   ├── Email.java
                    │   ├── PhoneNumber.java
                    │   ├── Product.java
                    │   ├── ProductId.java
                    │   ├── ProductQuery.java
                    │   ├── ProductSort.java
                    │   ├── Quantity.java
                    │   ├── ResetToken.java
                    │   ├── Review.java
                    │   ├── ShoppingCart.java
                    │   ├── User.java
                    │   ├── UserId.java
                    │   └── UserRole.java
                    │
                    ├── service/
                    │   ├── AuthService.java
                    │   ├── RegistrationService.java
                    │   ├── PasswordResetService.java
                    │   ├── ProfileService.java
                    │   ├── AddressService.java
                    │   ├── CatalogService.java
                    │   ├── CatalogManagement.java
                    │   ├── CategoryBrowser.java
                    │   ├── CartService.java
                    │   ├── CartOperations.java
                    │   ├── ProductSearchEngine.java
                    │   ├── ProductSearch.java
                    │   ├── ProductLookup.java
                    │   ├── ProductFilter.java
                    │   ├── ActiveOnlyFilter.java
                    │   ├── KeywordFilter.java
                    │   ├── CategoryFilter.java
                    │   ├── PriceRangeFilter.java
                    │   ├── Authenticator.java
                    │   ├── CurrentUserProvider.java
                    │   ├── PasswordHasher.java
                    │   ├── Sha256PasswordHasher.java
                    │   ├── PasswordPolicy.java
                    │   ├── DefaultPasswordPolicy.java
                    │   ├── ServiceException.java
                    │   ├── UserRepository.java
                    │   ├── InMemoryUserRepository.java
                    │   ├── ProductRepository.java
                    │   ├── InMemoryProductRepository.java
                    │   ├── CategoryRepository.java
                    │   ├── InMemoryCategoryRepository.java
                    │   ├── CartRepository.java
                    │   ├── InMemoryCartRepository.java
                    │   ├── ResetTokenStore.java
                    │   └── InMemoryResetTokenStore.java
                    │
                    └── cli/
                        ├── ConsoleApp.java
                        ├── ConsoleIO.java
                        ├── ConsoleCommand.java
                        ├── ProductPrinter.java
                        ├── RegisterCommand.java
                        ├── LoginCommand.java
                        ├── LogoutCommand.java
                        ├── ForgotPasswordCommand.java
                        ├── ProfileCommand.java
                        ├── AddressesCommand.java
                        ├── SearchCommand.java
                        ├── CategoriesCommand.java
                        ├── ProductDetailsCommand.java
                        └── CartCommand.java
```

### Main Components

- **Main:** Acts as the application's entry point and composition root. It initializes dependencies, configures services and repositories, loads sample data, and starts the console application.

- **Model:** Contains domain entities, value objects, and data structures representing users, products, categories, shopping carts, addresses, and other application concepts.

- **Service:** Contains the business logic and application operations. It includes authentication, registration, password recovery, profile management, product catalog operations, search and filtering, and shopping cart management. It also defines interfaces for repositories and provides in-memory implementations.

- **CLI:** Handles user interaction through a console-based interface. Each application operation is handled by a separate command, while `ConsoleApp` manages the main menu and command execution.

### Design Approach

The application uses dependency abstraction, interface-based communication, and separated responsibilities to support maintainability and extensibility. Repository interfaces separate business logic from data storage, while independent command and filtering components allow new functionality to be added with minimal changes to existing code.

## 4. How to Run

### Prerequisites

Make sure the following tools are installed:

- Java Development Kit (JDK) 17 or later
- Apache Maven

### Steps

**1. Clone the repository**

```bash
git clone https://github.com/ftvaziri/online-shop2.git
```

**2. Navigate to the project directory**

```bash
cd online-shop
```

**3. Build the project**

```bash
mvn clean package
```

**4. Run the application**

```bash
java -cp target/classes org.example.Main
```

The application will start in the terminal and display the main menu. Users can interact with the system by selecting the available commands.

### Sample Admin Account

The application initializes sample data, including an administrator account:

- **Email:** admin@shop.com
- **Password:** Admin1234

## Technologies Used

- Java 17
- Apache Maven
- JUnit 5 (testing dependency)
