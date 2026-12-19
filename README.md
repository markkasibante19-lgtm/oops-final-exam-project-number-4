# Student Records Manager — COM211/DCS213 OOP with Java

**Candidate: KASIBANTE MARK
**Student ID: 263-553  
**Course:** COM211/DCS213 Object Oriented Programming with Java  
**Exam:** End of Semester Examination — Saturday, 19th December 2026  
**Question answered:** Section B, Qn.4 (30 marks)

---

## Project Overview

This project is a complete Java application built on OOP principles that demonstrates
structured execution flow through decision-making and looping constructs. It manages a
collection of student records using a custom class, an ArrayList, iterative traversal,
lookup logic, and an interactive menu-driven loop.

---

## How This Maps to Qn.4

| Part | Marks | File | What it demonstrates |
|------|-------|------|----------------------|
| **Q4(a)** | 7 | `src/StudentRecord.java` | Custom class with instance attributes and `evaluateGrade()` method using `if … else if` conditional branching |
| **Q4(b)** | 8 | `src/AllRecordsAndLoop.java` | Instantiation of 5 objects into an `ArrayList<StudentRecord>`, traversal with indexed `for` loop and enhanced `for-each` loop |
| **Q4(c)** | 7 | `src/LookupDemo.java` | Lookup capability using conditional logic; prints matching record or a not-found message |
| **Q4(d)** | 8 | `src/MenuLoopApp.java` | Interactive `while(running)` processing loop with switch-case menu; terminates on option 3 (`running = false`) |

---

## File Descriptions

### `src/StudentRecord.java` — Q4(a)
- **Attributes:** `id` (int), `name` (String), `marks` (double)
- **Constructor:** parameterised constructor initialises all attributes
- **Getters:** `getId()`, `getName()`, `getMarks()`
- **Key method:** `evaluateGrade()` — uses an `if … else if` ladder to return the grade:
  - `marks >= 80` → "A (Distinction)"
  - `marks >= 70` → "B (Credit)"
  - `marks >= 60` → "C (Pass)"
  - `marks >= 50` → "D (Marginal Pass)"
  - else → "F (Fail)"
- **`display()`** — prints formatted record details

### `src/AllRecordsAndLoop.java` — Q4(b)
- Creates 5 `StudentRecord` objects in an `ArrayList`
- **Loop 1:** indexed `for` loop using `students.get(i).display()`
- **Loop 2:** enhanced `for-each` loop using `for (StudentRecord s : students)`
- Prints total record count

### `src/LookupDemo.java` — Q4(c)
- `findById(ArrayList<StudentRecord>, int)` — linear search with `if` condition and early `break`
- Tests two cases:
  - **ID 103 (exists)** → prints "MATCH FOUND" and the record
  - **ID 999 (does not exist)** → prints "not found" message

### `src/MenuLoopApp.java` — Q4(d)
- `while (running)` loop — condition-driven, repeats until `running = false`
- **Menu options:**
  1. Display all records
  2. Lookup by ID
  3. Exit — sets `running = false` (termination condition)
  - `default` → "Invalid choice. Please try again."
- Uses `Scanner` for user input and `switch-case` for menu handling

---

## How to Compile and Run

```bash
cd src
javac StudentRecord.java AllRecordsAndLoop.java LookupDemo.java MenuLoopApp.java

# Run each part:
java AllRecordsAndLoop    # Q4(a) + Q4(b)
java LookupDemo           # Q4(c)
java MenuLoopApp          # Q4(d) — interactive