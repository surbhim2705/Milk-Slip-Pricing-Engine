# 🥛 Milk Slip Pricing Engine

A Java-based milk delivery pricing application that processes milk delivery records from a CSV file, calculates payable amounts, validates expected prices, and identifies rejected or capped deliveries.

The project uses **Java BigDecimal** for accurate financial calculations and decimal rounding.

## 📌 Project Overview

The Milk Slip Pricing Engine reads individual milk delivery records and processes them according to their acceptance status.

For accepted deliveries, it calculates the payable amount using the rounded milk quantity and expected rate. It then compares the calculated amount with the expected amount and displays whether the result is correct.

It also displays non-accepted deliveries along with their status and rejection reasons.

## 🎯 Features

- Reads CSV files line by line using `BufferedReader`.
- Processes only deliveries with `ACCEPTED` status.
- Uses `BigDecimal` for accurate monetary calculations.
- Rounds milk quantity to one decimal place using `HALF_UP`.
- Calculates delivery amounts using the expected rate.
- Rounds final amounts to two decimal places.
- Compares calculated amounts with expected amounts.
- Displays `OK` or `WRONG` for each accepted delivery.
- Displays rejected and capped deliveries with their reasons.
- Calculates the total amount of accepted deliveries.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| BigDecimal | Accurate financial calculations |
| BufferedReader | Reading CSV files |
| File Handling | Reading input data |
| Exception Handling | Handling file and data errors |
| CSV | Delivery data storage |
| VS Code | Development environment |
| Git & GitHub | Version control and hosting |

## 📂 Project Structure

```text
Milk-Slip-Pricing-Engine/
│
├── MilkDeliveryCheck.java
│
├── starter/
│   └── data/
│       └── golden_cases.csv
│
├── README.md
└── .gitignore
```

## ⚙️ Calculation Logic

The application follows these calculation steps:

1. Read the CSV file line by line.
2. Skip the CSV header.
3. Filter records with `ACCEPTED` status.
4. Round the delivered litres to one decimal place.
5. Multiply rounded litres by the expected rate.
6. Round the calculated amount to two decimal places.
7. Compare the calculated amount with the expected amount.
8. Display `OK` when both amounts match; otherwise display `WRONG`.
9. Display all non-accepted deliveries with their status and reason.
10. Calculate the total amount of accepted deliveries.

### Calculation Formula

**Amount = Rounded Litres × Expected Rate**

### Example Calculation

| Description | Value |
|---|---:|
| Delivered Litres | 5.0 |
| Expected Rate | ₹35.60 |
| Calculated Amount | ₹178.00 |
| Expected Amount | ₹178.00 |
| Validation | OK |

## 💻 How to Run the Project

### Prerequisites

- Java JDK 21 or compatible version
- Visual Studio Code or another Java IDE
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/surbhim2705/Milk-Slip-Pricing-Engine.git
```

### 2. Navigate to the Project Directory

```bash
cd Milk-Slip-Pricing-Engine
```

### 3. Compile the Java Program

```bash
javac MilkDeliveryCheck.java
```

### 4. Run the Application

```bash
java MilkDeliveryCheck starter/data/golden_cases.csv
```

## 📊 Test Results

The application is tested using the provided `golden_cases.csv` dataset.

| Test Description | Expected Result |
|---|---:|
| Total delivery records | 36 |
| Accepted deliveries | 20 |
| Non-accepted deliveries | 16 |
| Correct amount comparisons | 20 |
| Incorrect amount comparisons | 0 |

### Sample Output

```text
ACCEPTED DELIVERIES

G01   5.0   178.00   178.00   OK
G02   6.5   204.04   204.04   OK
G03   6.0   281.70   281.70   OK

...

ROWS NOT ACCEPTED

G06 | REJECTED_LOW_FAT
G08 | CAPPED
G11 | REJECTED_LOW_SNF

...

Accepted rows: 20
Total amount: Rs. 4448.85
```

**Validation Result:** All 20 accepted delivery amounts match their expected amounts.

## 💡 Why BigDecimal Instead of double?

Financial calculations require accurate decimal precision.

The `double` data type can introduce floating-point precision errors. Therefore, this project uses Java's `BigDecimal` class.

Advantages:

- Accurate decimal arithmetic.
- Reliable monetary calculations.
- Controlled rounding using `RoundingMode.HALF_UP`.
- Accurate comparison of calculated and expected amounts.

## 📚 Java Concepts Demonstrated

- Classes and Objects
- File Handling
- BufferedReader
- BigDecimal
- RoundingMode
- Conditional Statements
- Loops
- Exception Handling
- String Manipulation

## 👩‍💻 Author

**Surbhi Mane**

GitHub: [@surbhim2705](https://github.com/surbhim2705)

## 🔗 Project Repository

[Milk-Slip-Pricing-Engine](https://github.com/surbhim2705/Milk-Slip-Pricing-Engine)

---

⭐ If you find this project useful, feel free to explore the repository and give it a star!
