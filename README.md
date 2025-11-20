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
- You can view the panel that displays the Xs that have already been added to the Y by:

Viewing the main panel on the **left side** of the application window with the title **"All Transactions"**, displaying all transactions for the currently selected account.

- You can generate the first required action related to the user story "adding multiple Xs to a Y" by:

Adding a transaction through clicking the **"Actions"** menu item, then selecting **"Add new transaction"**. A dialog window will open to enter transaction details.

- You can generate the second required action related to the user story "adding multiple Xs to a Y" by:

Clicking the **"Actions"** menu item, then selecting **"Filter transactions by date"**. Enter the start and end dates (YYYY-MM-DD) to see a subset of transactions.

- You can locate my visual component by:

Looking at the **Pie Chart** located in the **right panel** of the main window, titled **"Spending Distribution by Category"**. It updates automatically when transactions are added or loaded, showing the proportion of your expenses by category.

- You can save the state of my application by:

Clicking the **"File"** menu item, then selecting **"Save state"**.

- You can reload the state of my application by:

Clicking the **"File"** menu item, then selecting **"LoadsState"**. Alternatively, a window will offer the option to load data when the application is first launched.

- You can see the **Monthly Spending Report** by clicking **"Actions"** in the menu bar, and then selecting **Monthly Spending Report**. A new window will appear. You can see how much you spent each month.

- You can see the **Category Spending Report** by clicking **"Actions"** in the menu bar, and then selecting **Category Spending Report**. A window will appear asking for the number of month (1-12). After that, a new window will appear asking for a year. After both of that, the report will be shown. You can see how much was spent in each category. 