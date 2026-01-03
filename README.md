# Finflow
## Personal finance management software. UBC student project.

### What the application will do

The purpose of this application is to be a personal financial management tool. It allows users to **input**, **track**, **categorize**, and **visualize** their financial activity. The functionality of application allows to record *deposits* and *payments*, specifying the *recipient*, *sender*, *category*, *date*, and *amount*.

Users will be able to categorize each transaction, in other words, assign it to a particular category. The application will be able to generate useful graphs and pie charts to present various financial statistics in a user-friendly visual format, such as total spend categorized by expense type, spend over time, or spend by payee.

### Who will use the application

The application is designed for anyone who wants to keep better track of their finances and better understand their financial behaviour. The application is believed to be particularly useful for the following groups of people:
- students
- young entrepreneurs
- people who are new to budgeting

The interface of the program will allow for an easy **monitoring of cash flow**, making it easier to identify current *spending habits* and making decisions regarding future spending. 

### Why this project is of interest to you

This project is of great interest to me because I believe that it is important to improve financial literacy at a young age. An application like this facilitates the process of tracking one's budget and gaining insights into current spending patterns, thus allowing to plan and make decisions to reconsider future spending. 

## User Stories
### **Transactions and expenses**
- As a user, I want to be able to add a new transaction to my financial records and specify the date, amount, type (deposit or payment), recipient/sender, description, and spending category.
- As a user, I want to be able to add an arbitrary number of new transactions.
- As a user, I want to be able to view a list of transactions or remove any particular transaction.
- As a user, I want to be able to view a list of all transactions within a specified timeframe. 
- As a user, I want to be able to categorize a transaction and assign it to a category like *"food"*, *"rent"*, *"entertainment"*.
- As a user, I want to be able to add an expense category to the list of expense categories. 
### **Balance and graphs**
- As a user, I want to be able to to view my current balance.
- As a user, I want to be able to generate and view a pie chart that showcases a proportion of my spending in each of the categories.
- As a user, I want to be able to view graphs that shows my balance over time.
### **Safe and load**
- As a user, I want the option to save the entire state of my budget data, including accounts, transactions, payees, and categories, to a designated file so that I can close the application without losing financial records.
- As a user, I want the option to load the entire state of my budget data from a file when starting the application so that I can resume where I stopped at the end of previous session.

## **Instructions for End User**
- You can view the panel that displays **the Transactions** that have already been **added to the Account** by:

Viewing the main panel on the **left side** of the application window with the title **"All Transactions"**, displaying all transactions for the **currently selected account**.

- You can **add a new transaction to the account** by:

Clicking the **"Actions"** menu item, then selecting **"Add new transaction"**. A dialog window will open to enter transaction details.

- You can **filter transactions** and **display transactions within the specific time period** by:

Clicking the **"Actions"** menu item, then selecting **"Filter transactions by date"**. Enter the start and end dates in the format (YYYY-MM-DD) to see a subset of transactions.

- You can **view transactions by category pie chart** by:

Looking at the **Pie Chart** located in the **right panel** of the main window, titled **"Spending Distribution by Category"**. When transactions are added or loaded, the pie chart updates automatically, showing the proportion of expenses by category.

- You can **save the state of my application** by:

Clicking the **"File"** menu item, then selecting **"Save state"**.

- You can **reload the state of my application** by:

Clicking the **"File"** menu item, then selecting **"Load state"**. Apart from that, a window will offer the option to load data when the application is launched.

- You can see the **Monthly Spending Report** by clicking **"Actions"** in the menu bar, and then selecting **Monthly Spending Report**. A new window will appear. You can see how much you spent each month.

- You can see the **Category Spending Report** by clicking **"Actions"** in the menu bar, and then selecting **Category Spending Report**. A window will appear asking for the number of month (1-12). After that, a new window will appear asking for a year. After both of that, the report will be shown. You can see how much was spent in each category. 

### **Additional Information**
## **"Phase 4: Task 2"**
--- Finflow Event Log ---

Tue Nov 25 13:11:57 PST 2025
Finflow application initialization/loaded.
---
Tue Nov 25 13:11:58 PST 2025
Finflow application initialization/loaded.
---
Tue Nov 25 13:11:58 PST 2025
Category added: Groceries
---
Tue Nov 25 13:11:58 PST 2025
Category added: Rent
---
Tue Nov 25 13:11:58 PST 2025
Category added: Salary
---
Tue Nov 25 13:11:58 PST 2025
Category added: Entertainment
---
Tue Nov 25 13:11:58 PST 2025
Category added: Electronics
---
Tue Nov 25 13:11:58 PST 2025
Category added: Groceries
---
Tue Nov 25 13:11:58 PST 2025
Category added: Rent
---
Tue Nov 25 13:11:58 PST 2025
Category added: Groceries
---
Tue Nov 25 13:11:58 PST 2025
Category added: Rent
---
Tue Nov 25 13:11:58 PST 2025
Category added: Groceries
---
Tue Nov 25 13:11:58 PST 2025
Category added: Rent
---
Tue Nov 25 13:11:58 PST 2025
Category added: Groceries
---
Tue Nov 25 13:11:58 PST 2025
Category added: Rent
---
Tue Nov 25 13:11:58 PST 2025
Category added: Groceries
---
Tue Nov 25 13:11:58 PST 2025
Category added: Rent
---
Tue Nov 25 13:11:58 PST 2025
Category added: Gas
---
Tue Nov 25 13:11:58 PST 2025
Category added: Groceries
---
Tue Nov 25 13:11:58 PST 2025
Category added: Rent
---
Tue Nov 25 13:11:58 PST 2025
Category added: Groceries
---
Tue Nov 25 13:11:58 PST 2025
Category added: Rent
---
Tue Nov 25 13:11:58 PST 2025
Payee added: Employer
---
Tue Nov 25 13:11:58 PST 2025
Payee added: SaveOnFoods
---
Tue Nov 25 13:11:58 PST 2025
Payee added: Landlord
---
Tue Nov 25 13:11:58 PST 2025
Payee added: 
---
Tue Nov 25 13:11:58 PST 2025
Payee added: test
---
Tue Nov 25 13:11:58 PST 2025
Payee added: Someone
---
Tue Nov 25 13:11:58 PST 2025
Created Account: Main account
---
Tue Nov 25 13:11:58 PST 2025
Created Account: Test
---
Tue Nov 25 13:11:58 PST 2025
Created Account: Main account
---
Tue Nov 25 13:11:58 PST 2025
Created Account: Main account
---
Tue Nov 25 13:11:58 PST 2025
Created Account: Main account
---
Tue Nov 25 13:11:58 PST 2025
Created Account: Main account
---
Tue Nov 25 13:11:58 PST 2025
Created Account: Main account
---
Tue Nov 25 13:11:58 PST 2025
Created Account: Main account
---
Tue Nov 25 13:11:58 PST 2025
Created Account: Main account
---
Tue Nov 25 13:11:59 PST 2025
Created Account: Main account
---
Tue Nov 25 13:11:59 PST 2025
Category added: Groceries
---
Tue Nov 25 13:11:59 PST 2025
Category added: Rent
---
Tue Nov 25 13:12:14 PST 2025
Expense added to Account: Test - Comment: Gas for car
---
Tue Nov 25 13:12:38 PST 2025
Transaction removed from Account: Test - Comment: Gas for car
---
--- End of Log ---

## **"Phase 4: Task 3"**
The current design of the application is good, however it has tight coupling. Specifically, **TransactionDialog** calls the methods gui.getFinflow().getPayees() and gui.getFinflow().getCategories() to find and add new Payee or Category objects. This does not fully align with the **Single Responsibility Principle**, which explains that class should be based around one concept. In our case, the TransactionDialog handles user input, dialog display, and a list of Payees and Categories. 

If I had more time to refactor, I would add a new class with the name like **finflowManager**. The purpose of this class would be to manage creation, lookup, and deletion of Accounts, Payees, and Categories. The TransactionDialog would ask FinflowManager to do the task. So, for example, gui.getFinflow().getPayees() would be finflowManager.findOrCreatePayee(name). Such change will allow to decouple UI, making dialog simpler and application easier to maintain overall. 