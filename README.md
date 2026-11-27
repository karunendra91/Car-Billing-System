# Car Garage Billing System

A small command-line car-garage billing application written in **Java**. It lets you register customers and their cars, choose garage services, and print an invoice total in the terminal.

## Features

- Add a customer with a phone number and car details.
- Look up a customer by car number.
- Choose one or more services and calculate an invoice total.
- Built using Java's standard library; no third-party dependencies or database are required.

### Available services

| Service | Price |
| --- | ---: |
| Car wash | $400 |
| Oiling | $600 |
| Tyre | $1,200 |
| Punture | $200 |
| Polishing | $2,400 |

Prices and the `$` display are defined in the source code. Change them in `src/GarageService.java` if needed.

## Requirements

- Java Development Kit (JDK) installed. JDK 8 or later is suitable for the code in this project.
- A terminal/command prompt, or an IDE such as IntelliJ IDEA.

Check that Java and the Java compiler are available:

```bash
java -version
javac -version
```

If either command is not recognized, install a JDK and configure your system `PATH` (and `JAVA_HOME`, if needed).

## Setup and run from a terminal

1. Clone the repository and enter its folder:

   ```bash
   git clone https://github.com/karunendra91/Car-Billing-System.git
   cd Car-Billing-System
   ```

2. Compile the Java source files into an output folder:

   ```bash
   javac -d out src/*.java
   ```

   On Windows Command Prompt, you can use:

   ```bat
   javac -d out src\*.java
   ```

3. Start the application:

   ```bash
   java -cp out GarageBillingApp
   ```

## Use the application

1. Choose **1. Add Customer** and enter the customer's name, phone number, car number, and model.
2. Choose **2. Display Services**, enter the car number, then select service numbers from the list.
3. Enter **0** when you have finished selecting services. The invoice shows the selected services and total.
4. Choose **3. Exit** to close the program.

> The current input code reads each field as a single word, so enter names and car models without spaces. Customer and car data are held in memory only and are cleared when the program exits.

## Open in IntelliJ IDEA

1. Clone or download this repository.
2. In IntelliJ IDEA, select **Open** and choose the project folder (or open `Car Garage Billing System.iml`).
3. Configure a JDK for the project if IntelliJ prompts you.
4. Open `src/GarageBillingApp.java` and run its `main` method.

## Project structure

```text
Car-Billing-System/
├── src/
│   ├── Car.java                 # Car details
│   ├── Customer.java            # Customer details and associated car
│   ├── GarageBillingApp.java    # Command-line entry point and menu
│   ├── GarageService.java       # Customer registry and available services
│   ├── Invoice.java             # Invoice items and total calculation
│   └── Service.java             # Service name and price
├── Car Garage Billing System.iml
└── README.md
```

## Technologies

- **Language:** Java (100% of the repository's detected language composition)
- **Java APIs:** `java.util` collections and `java.util.Scanner` for console input
- **Build:** `javac`; no Maven or Gradle configuration is included

## Notes

This is a simple educational console project. It does not persist customer records or invoices between runs, and its service list and prices are defined directly in `GarageService.java`.
