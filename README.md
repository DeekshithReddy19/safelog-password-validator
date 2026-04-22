# SafeLog - Password Validator

A Java console program that validates employee passwords
against a corporate security policy and gives specific feedback
on exactly what is wrong until a valid password is entered.

Built as part of the **Virtusa Pre-Training Mini Project**.

---

## Features

-  Checks minimum length (8 characters)
-  Checks for at least one uppercase letter
-  Checks for at least one digit (0–9)
-  Tells the user exactly what is missing (not just "invalid")
-  Keeps asking until a valid password is entered

---

## Project Structure

```
safelog/
│
└── PasswordValidator.java    # Single file — everything in one place
```

---

## How to Run

```bash
# Compile
javac PasswordValidator.java

# Run
java PasswordValidator
```

### Sample Output


   SafeLog - Employee Portal Login

Password Rules:
  - At least 8 characters long
  - At least one UPPERCASE letter
  - At least one digit (0-9)


Enter your password: hello
 Password rejected:
   Too short. Password must be at least 8 characters.
Please try again.

Enter your password: hellothere
 Password rejected:
   Missing an uppercase letter and a digit.
Please try again.

Enter your password: Hellothere
 Password rejected:
   Missing a digit (e.g. 1, 2, 3).
Please try again.

Enter your password: Hellothere1
 Password accepted! Welcome to the portal.
```

---

##  Java Concepts Used

| Concept | Where Used |
|---|---|
| `while` loop | Keeps asking until password is valid |
| `for` loop | Iterates through each character of password |
| `Character.isUpperCase()` | Checks for uppercase letter |
| `Character.isDigit()` | Checks for digit |
| `String.length()` | Checks password length |
| `String.charAt(i)` | Gets character at each position |
| Method (static) | `checkPassword()` — separate, reusable logic |
| `Scanner` | Takes user input from console |

---

##  What I Learned

- How to loop through a String character by character using charAt()
- Using Character class methods to check letter types
- Writing a method that returns specific feedback instead of just true/false
- Using a while loop as a retry mechanism until a condition is met
