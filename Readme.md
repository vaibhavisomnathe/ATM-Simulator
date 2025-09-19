\# **ATM Simulator (Java Console Application)**



A Java console-based ATM Simulator that demonstrates core programming concepts such as OOP, file handling, and menu-driven interaction.  



\## **Overview**

This project simulates an ATM machine, allowing users to securely log in, check balances, deposit and withdraw money, and view transaction history.  

It was built to strengthen understanding of Java fundamentals, file I/O, and object-oriented programming, while providing a hands-on project to showcase on GitHub.  



\##  **Objectives**

This is a Java console-based ATM Simulator that demonstrates the use of:

\- Object-Oriented Programming (OOP) concepts

\- File handling with CSV data

\- Control structures (loops, conditionals)

\- Basic banking operations



\##  **Features**

\- Secure login using account credentials  

\- Deposit and withdraw money  

\- Balance inquiry  

\- Transaction history (logged to CSV)  

\- File-based persistence (account \& transaction storage)  

\- User-friendly console interface  



\##  **Project Structure**



ATM-Simulator/

├── src/

│   ├── Account.java          # Represents user accounts

│   ├── Transaction.java      # Stores transaction details

│   ├── DataStore.java        # Handles reading/writing CSV files

│   └── ATMSimulator.java     # Main class (entry point)

├── data/

│   ├── accounts.csv          # Sample account data (create manually)

│   └── transactions.csv      # Stores transactions (auto-created at runtime)

└── README.md                 # Project documentation



\##  **How to Run**

1. Download or copy this repository to your local system.
2. Open the project in any Java IDE (IntelliJ, Eclipse, NetBeans, or VS Code).
3. Navigate to src/ATMSimulator.java, compile, and run it.
4. Use the sample accounts from `data/accounts.csv` to log in and test ATM operations. 



\## **Technologies Used**

\- Java – Core language  

\- OOP (Object-Oriented Programming) – Classes, objects, encapsulation  

\- File I/O – Reading/writing CSV files  

\- Collections \& Control Flow – Arrays, loops, conditions  

\- CSV Data Persistence – Account \& transaction storage  



\## **Future Improvements**

* Add user registration
* Support for multiple accounts per user
* GUI version using JavaFX





