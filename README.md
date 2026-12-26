# Java-Expense-Tracker
Console based expense tracker developed using java
Java Expense Tracker

A simple console-based expense tracking application developed using Java. The application allows users to record, view, categorise and manage personal expenses, with data stored locally in a CSV file.

Features

* Add Expenses: Record expenses with a category, description, amount and date.
* View Expenses: Display all recorded expenses in a structured format.
* Total Spending: Calculate the total amount spent across recorded expenses.
* Category-wise Summary: View spending grouped by expense category.
* Delete Expenses: Remove an expense using its position in the expense list.
* Persistent Storage: Save and retrieve expense records using CSV file handling.
* Input Validation: Validate expense amounts and handle invalid date inputs.

Technologies Used

* Java
* Java Collections Framework
* Java Streams and Lambda Expressions
* Java I/O and NIO File Handling
* LocalDate API
* CSV File Storage

Project Structure

Java-Expense-Tracker/
├── src/
│   └── expensetracker/
│       └── ExpenseTracker.java
├── .gitignore
└── README.md

How to Run

1. Clone or download this repository.
2. Import the project into Eclipse IDE.
3. Ensure the Java Development Kit (JDK) is configured.
4. Run the ExpenseTracker.java file.
5. Follow the menu displayed in the console.

Application Menu

1) Add expense
2) List all
3) Summary by category
4) Delete expense
5) Quit

Data Storage

Expense records are stored locally in an expenses.csv file. The application loads previously saved records when launched and updates the file whenever expenses are added or deleted.

Author

Sanvi Sinha

* GitHub: @sanvisinha957
* LinkedIn: Sanvi Sinha
