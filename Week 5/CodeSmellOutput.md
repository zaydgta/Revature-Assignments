My prompt: 
This is my BankingOperations.java 
Tell me what code smell can you identify

Answer:
Your BankingOperations.java has several identifiable code smells. Some are related to object-oriented design, while others involve JDBC resource management, naming conventions, and maintainability.

I'll separate them by severity so you can understand which ones are worth fixing first.
1. God Class / Large Class
High severity
Your BankingOperations class is responsible for multiple operations:
- Inserting customers into the database.
- Retrieving customers from the database.
- Inserting accounts into the database.
- Retrieving accounts from the database.
- Mapping database rows to Java objects.
- Potentially updating and deleting users (from the commented-out code).
This is a sign that the class has too many responsibilities.

For example:
public void sendToDatabase(Customer customer)


and
public void sendToDatabase(Account account)


Both methods handle database persistence for different entities.

Why it's a code smell:

The class may become difficult to maintain as you add transactions, account withdrawals, deposits, and customer updates.

Possible refactoring:

Split database-related functionality into separate classes:
- CustomerRepository
- AccountRepository
You could leave business logic in BankingOperations.

However, since you're currently learning JDBC, you don't necessarily need to split the class immediately.
2. Duplicate Code / Repeated Logic
Medium severity
Look at these two methods:
public List<Customer> getAllCustomers()


public List<Account> getAllAccounts()


They have nearly identical structures:
Statement statement = conn.createStatement();

ResultSet result = statement.executeQuery(sql);

while (result.next()) {
    // Map row
    // Add object to list
}


The difference is the type of object being created.

This is a form of duplicated structural logic.

Why it's a code smell:

If you change how SQL queries are executed or how resources are managed, you need to make the same changes in multiple places.

Potential refactoring: use a reusable query helper or separate repositories. For your current level, keeping these methods separate is perfectly reasonable.
3. Poor Resource Management
High severity
This is one of the most important issues in your code.

For example:
PreparedStatement ps = conn.prepareStatement(sql);

ps.executeUpdate();


And:
Statement statement = conn.createStatement();

ResultSet result = statement.executeQuery(sql);


You're not closing:
- PreparedStatement
- Statement
- ResultSet
These are database resources.

Why it's a code smell:

They can remain open and consume database resources, potentially causing connection or resource exhaustion.

The recommended solution is try-with-resources:
try (PreparedStatement ps = conn.prepareStatement(sql)) {

    ps.setString(1, customer.getName());
    ps.setString(2, customer.getEmail());
    ps.setLong(3, customer.getNumber());
    ps.setInt(4, customer.getId());

    ps.executeUpdate();

} catch (SQLException e) {
    e.printStackTrace();
}


For queries:
try (
    Statement statement = conn.createStatement();
    ResultSet result = statement.executeQuery(sql)
) {
    while (result.next()) {
        Customer customer = CustomerMapRow(result);
        customers.add(customer);
    }
}


This automatically closes the resources.
4. Tight Coupling to the Database Connection
High severity
At the top of your class:
DBConnection dbc = new DBConnection();

Connection conn = dbc.getConnection();


Your BankingOperations class directly creates a DBConnection.

This is called tight coupling.

Your class depends on a specific way of creating a database connection.

Why it's a code smell:
- Difficult to replace the connection implementation.
- Difficult to test the class without a real database.
- The class controls both its operations and its connection setup.
A better approach would be dependency injection:
public class BankingOperations {

    private final Connection conn;

    public BankingOperations(Connection conn) {
        this.conn = conn;
    }
}


Now, another class can provide the connection.

For example:
Connection conn = dbc.getConnection();

BankingOperations operations = new BankingOperations(conn);


This reduces coupling and makes testing easier.
5. Poor Naming Conventions
Low severity
You have this method:
private Customer CustomerMapRow(ResultSet result)


Java convention dictates that method names should use camelCase, starting with a lowercase letter.

Correct:
private Customer customerMapRow(ResultSet result)


Or even better:
private Customer mapRowToCustomer(ResultSet result)


You also have:
private Account accountMapRow(ResultSet result)


The two mapping methods have inconsistent naming styles.

Other examples:
DBConnection dbc


dbc is not very descriptive.

Better:
DBConnection dbConnection


And:
Connection conn


Could be:
Connection connection


This is a minor code smell, but consistent naming improves readability.
6. Primitive Type Mismatch / Data Loss
High severity
Look at your account mapping:
account.setAccountNumber(result.getInt("account_number"));

account.setBalance(result.getInt("balance"));


But your database insertion uses:
ps.setLong(3, account.getAccountNumber());

ps.setDouble(4, account.getBalance());


Notice the difference.
Database field	Insert uses	Retrieval uses
account_number	long	int
balance	double	int

This is dangerous.

For example, if your account balance is:
1250.75


Using getInt() would result in:
1250


You lose the decimal portion.

For account numbers, a BIGINT value exceeding the int range could also be truncated or overflow.

Correct these according to the database column types and Java model:
account.setAccountNumber(result.getLong("account_number"));

account.setBalance(result.getDouble("balance"));


For financial applications, using BigDecimal for balances is preferable to double because it provides decimal precision.
7. Magic Strings / Hardcoded SQL
Medium severity
You repeatedly hardcode SQL statements:
String sql = "INSERT INTO customers(customer_name, email, phone, customer_id) VALUES (?, ?, ?, ?)";


And:
String sql = "SELECT customer_id, customer_name, email, phone FROM customers";


Hardcoded SQL itself isn't necessarily a bad practice in JDBC. However, the repeated SQL strings and column names can become difficult to maintain as the application grows.

This is a mild code smell, not something I'd prioritize over resource management.
8. Exception Handling Smell
Medium severity
Every method catches SQL exceptions and does:
catch (SQLException e) {
    e.printStackTrace();
}


Why it's a code smell:

Your caller has no way of knowing that the database operation failed.

Imagine calling:
operations.sendToDatabase(customer);


If the insertion fails, the caller doesn't receive an indication of failure. The method simply returns.

This is especially problematic for a banking application.

One possible solution:
public void sendToDatabase(Customer customer) throws SQLException {
    // Database operation
}


Now the calling method can decide how to handle the failure.

Alternatively, you can return a success indicator or use a custom exception.
9. Dead Code
Low severity
You have a large block of commented-out methods:
/*
public void updateUserId(long currentId, long newId) {
    ...
}

public void updateFirstName(long id, String firstName) {
    ...
}
*/


This is considered dead code or code clutter.

Why it's a code smell:
- Makes the class longer than necessary.
- Makes it harder to identify what functionality is actually active.
- Creates unnecessary visual noise.
Since you're using Git, you can safely remove the commented-out code. If you need it later, Git history preserves it.
10. Weak Encapsulation
Low severity
These fields:
DBConnection dbc = new DBConnection();

Connection conn = dbc.getConnection();


Have no access modifiers.

That means they have package-private visibility.

A better implementation:
private final DBConnection dbc = new DBConnection();

private final Connection conn = dbc.getConnection();


This restricts access to the fields from other classes.

Although, if you use the dependency injection approach from earlier, you may not need dbc at all.

Summary: Code Smells Identified
Code smell	Severity	Main issue
God Class / Large Class	High	Too many responsibilities
Duplicate Code	Medium	Repeated JDBC logic
Poor Resource Management	High	Statements and result sets aren't closed
Tight Coupling	High	Class creates its own connection
Poor Naming Conventions	Low	Inconsistent method and variable names
Primitive Type Mismatch	High	Potential data loss
Hardcoded SQL	Low-Medium	Maintenance difficulty
Exception Handling Smell	Medium	Failures are swallowed
Dead Code	Low	Commented-out methods clutter the class
Weak Encapsulation	Low	Fields aren't private

What I would refactor first
For your current JDBC banking project, I'd prioritize these four:
1. Resource management — use try-with-resources.
2. Type mismatches — fix getInt() versus getLong() and getDouble().
3. Tight coupling — pass the connection through a constructor.
4. God Class — eventually separate customer and account database operations.
One important distinction: not everything in this table is necessarily a code smell in isolation. For example, hardcoded SQL is common in JDBC, and duplicated query structures may be acceptable in a small project.

The strongest smells in your current implementation are the resource leaks, tight coupling, and the growing number of responsibilities in BankingOperations.