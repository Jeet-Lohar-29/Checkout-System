# Checkout System (Java)

## Overview

This project demonstrates a simple **Checkout System** implemented in Java using the **SOLID Principles** and basic **Low-Level Design (LLD)** concepts.

The system supports:

* Multiple payment providers
* Split payments
* Fraud verification before payment
* Rollback if any payment fails
* Easy addition of new payment providers and fraud checks

The project is designed for learning object-oriented design and software engineering principles.

---

## Features

* Stripe payment support
* PayPal payment support
* Store Credit payment support
* Split payment handling
* Fraud checks before payment
* Rollback of successful payments if a later payment fails
* Dependency Injection
* Easy to extend with new providers

---

## Project Structure

```
CheckoutSystem.java
```

The project contains the following classes:

* `PaymentProvider`
* `StripeProvider`
* `PayPalProvider`
* `StoreCreditProvider`
* `FraudCheck`
* `BasicFraudCheck`
* `ThreeDSecureCheck`
* `Payment`
* `Checkout`
* `CheckoutSystem`

---

## How It Works

### Step 1

Create the required fraud checks.

```
Basic Fraud Check
↓

3D Secure Check
```

---

### Step 2

Create payment objects.

Example:

```
₹30 → Store Credit

₹70 → Stripe
```

---

### Step 3

Checkout starts.

* Runs all fraud checks.
* Processes each payment one by one.
* Stores successful payments.

---

### Step 4

If one payment fails,

* rollback is performed on every successful payment.

Otherwise,

```
Checkout Successful
```

---

## Sample Output

```
Basic Fraud Check Passed
3D Secure Verified

Store Credit Used Rs.30.0
Stripe Paid Rs.70.0

Order Placed Successfully
```

---

## SOLID Principles Used

### Single Responsibility Principle (SRP)

Each class has only one responsibility.

Examples:

* `Checkout` manages the checkout flow.
* `StripeProvider` handles Stripe payments.
* `BasicFraudCheck` performs fraud verification.

---

### Open/Closed Principle (OCP)

The system is open for extension but closed for modification.

To add another payment provider:

```java
class RazorpayProvider implements PaymentProvider
```

No changes are required in the `Checkout` class.

---

### Liskov Substitution Principle (LSP)

Every implementation of `PaymentProvider` can replace another implementation.

Examples:

* Stripe
* PayPal
* Store Credit

The checkout logic remains unchanged.

---

### Interface Segregation Principle (ISP)

Small and focused interfaces are used.

Example:

```java
interface PaymentProvider {
    boolean pay(double amount);
    void rollback(double amount);
}
```

Instead of one large interface with unnecessary methods.

---

### Dependency Inversion Principle (DIP)

`Checkout` depends on the abstraction (`PaymentProvider`) instead of concrete classes.

This makes the system flexible and easier to test.

---

## Design Patterns Used

### Strategy Pattern

Different payment providers implement the same interface.

Examples:

* Stripe
* PayPal
* Store Credit

Fraud checks also follow the same approach.

---

### Dependency Injection

The required fraud checks are passed into the `Checkout` class through its constructor.

This reduces coupling between classes.

---

### Composition

`Checkout` contains a list of:

* Fraud checks
* Payments

Instead of inheriting functionality, it composes objects together.

---

## Advantages

* Easy to maintain
* Easy to test
* Easy to extend
* Supports multiple payment providers
* Supports split payments
* Demonstrates SOLID principles
* Suitable for learning Low-Level Design concepts

---

## Future Improvements

The project can be extended with:

* SQL database integration
* Payment retry mechanism
* Idempotency keys
* Refund management
* Partial payment capture
* Order history
* Logging framework
* Unit testing using JUnit and Mockito
* Spring Boot integration
* REST APIs

---

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* SOLID Principles
* Low-Level Design (LLD)

---

## Author

**Jeet Lohar**

B.Tech Computer Science and Engineering

Lovely Professional University
