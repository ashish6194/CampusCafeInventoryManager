# Campus Cafe Inventory Manager

A console-based inventory management application developed using Java as part of the Airtribe Java Backend Engineering learning journey.

The application helps campus cafe staff manage products, track inventory, calculate stock value, restock products and duplicate existing products.

## Features

- Add new products with input validation.
- Display all available products.
- Calculate total inventory stock value.
- Calculate average product price.
- Display average price rounded down using explicit type casting.
- Restock existing products.
- Duplicate products using a copy constructor.
- Track the total number of Product objects using a static variable.
- Support a maximum of 10 products.

## Technologies Used

- Java 21
- IntelliJ IDEA
- Git and GitHub
- Java Scanner

No external libraries or dependencies are required.

## Java Concepts Covered

| Concept | Implementation |
|---|---|
| Classes and Objects | Product class and product objects |
| Instance Variables | name, price and quantity |
| Static Variables | totalProducts |
| No-argument Constructor | Initialize default product values |
| Parameterized Constructor | Initialize products with supplied values |
| Copy Constructor | Duplicate existing products |
| Constructor Overloading | Multiple constructors with different parameters |
| Type Casting | Implicit widening and explicit narrowing |
| Arrays | Store Product objects |
| Conditional Statements | Input and capacity validation |
| Switch Statement | Menu-driven operations |
| Do-while Loop | Continuous menu execution |
| For Loop | Traverse inventory |
| Methods | Product operations and calculations |
| Scanner | Read console input |
| Arithmetic Operators | Stock value and average price calculations |

## Project Structure

```text
CampusCafeInventoryManager/
├── src/
│   ├── Main.java
│   ├── Product.java
│   └── Warmup.java
├── output.txt
├── README.md
└── .gitignore
```

## How to Run

### Prerequisites

- Java JDK 21 (development environment)
- Git

### Clone the repository

```bash
git clone https://github.com/ashish6194/CampusCafeInventoryManager.git
cd CampusCafeInventoryManager
```

### Compile the application

```bash
javac -d out src/*.java
```

### Run the application

```bash
java -cp out Main
```

### Run the warm-up exercise

```bash
java -cp out Warmup
```

## Application Menu

```text
--- Campus Cafe Inventory ---
1. Add product
2. Display all products
3. Total stock value
4. Average price
5. Restock a product
6. Duplicate a product
0. Exit
```

## Sample Execution

```text
Choose: 1
Name: Tea
Price: 10
Quantity: 200

Choose: 5
Product number: 1
Quantity to add: 10

Choose: 6
Product number: 1

Choose: 2
1 : Tea | Rs. 10.0 | qty 210
2 : Tea (copy) | Rs. 10.0 | qty 210

Choose: 1
Name: Coffee
Price: 200
Quantity: 10

Choose: 4
Average price: 73.33333333333333
Rounded down: 73

Choose: 0
Goodbye!
Products created in total: 3
```

The complete test execution is available in `output.txt`.

## Assignment Questions and Answers

### 1. What did you predict for Warmup.java, and what did it actually print? Explain the lines that surprised you.

**Predicted output (replace with your original prediction):**

```text
7 5.0 130
Two
```

**Actual output:**

```text
7 5.0 -126
Two
Three
```

Casting 7.9 to an integer removes the decimal part, while assigning an integer to a double automatically widens it to 5.0. Casting 130 to a byte produces -126 because the byte range is -128 to 127. The switch statement prints both Two and Three because there is no break statement after case 2, resulting in fall-through.

### 2. What is the difference between the static variable totalProducts and the instance variable name?

The static variable `totalProducts` belongs to the Product class and is shared among all Product objects, allowing the application to track how many objects have been created. The instance variable `name` belongs to an individual Product object, meaning each product can have its own independent name.

### 3. What does the copy constructor do, and why does changing p2.name not change p1.name?

The copy constructor creates a new Product object by copying the name, price and quantity from an existing object and incrementing the static object counter. Since p1 and p2 refer to different Product objects, assigning a different name to p2 does not change the name stored in p1.

### 4. Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?

Java requires explicit casting when converting a double to an int because it is a narrowing conversion that may result in information loss. The decimal part is truncated toward zero rather than mathematically rounded; for example, casting 73.333333 to an integer produces 73.

## Time and Space Complexity

Let n represent the number of products stored in the inventory.

| Operation | Time Complexity | Auxiliary Space |
|---|---|---|
| Add product | O(1) | O(1) |
| Display products | O(n) | O(1) |
| Calculate stock value | O(n) | O(1) |
| Calculate average price | O(n) | O(1) |
| Restock product | O(1) | O(1) |
| Duplicate product | O(1) | O(1) |

The complexity analysis assumes bounded product-name lengths. The current implementation uses an array with a fixed capacity of 10 products.

## Testing

| Scenario | Status |
|---|---|
| Add valid products | Passed |
| Display all products | Passed |
| Calculate total stock value | Passed |
| Calculate average price | Passed |
| Explicit type casting | Passed |
| Restock an existing product | Passed |
| Restock empty inventory | Passed |
| Duplicate an existing product | Passed |
| Track total objects created | Passed |
| Exit application | Passed |

Additional boundary and invalid-input test cases are pending.

## Future Improvements

- Implement encapsulation using private fields.
- Replace the fixed-size array with ArrayList.
- Improve input validation and exception handling.
- Introduce JUnit unit tests.
- Separate inventory business logic from the main class.
- Implement product searching, updating and deletion.
- Introduce persistent storage.

## Learning Outcomes

Through this project, I practised Java fundamentals, object creation, constructor overloading, object references, static and instance variables, control flow, arrays and type casting.

This project also helped me understand how Java programming concepts can be applied to a practical business problem.

## Author

**Ashish Kumar Sharma**

Developed as part of the Airtribe Java learning journey.

GitHub: https://github.com/ashish6194
