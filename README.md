# STIWK3014 Real-Time Programming Individual Assignment. 
### Student Info :
Name: LEE ZI LING <br>
Matric Number:  303885
# University Course Registration System Using Concurrent Collections and Parallel Streams

## Project Overview

This project is developed as part of the **STIWK3014 Real-Time Programming Individual Assignment**. It demonstrates the use of Java Concurrent Collections and Parallel Streams through a University Course Registration System.

The system simulates common university registration activities, such as managing student course registrations, maintaining a list of available courses, processing registration requests, and analysing course registration data.

The implementation focuses on using thread-safe data structures to support concurrent operations and parallel processing to analyse registration records efficiently.

## Technologies Used

- **Programming Language:** Java
- **IDE:** IntelliJ IDEA
- **Java Libraries:**
  - `CopyOnWriteArrayList`
  - `ConcurrentHashMap`
  - `ConcurrentLinkedQueue`
  - `ConcurrentHashMap.newKeySet()`
  - Java Stream API and Parallel Streams

## Tasks Implemented

| Task | Implementation | Description |
|---|---|---|
| Task 1 | Concurrent List | Uses `CopyOnWriteArrayList` to store and manage at least 50 student course registration records. Demonstrates adding records, checking the total number of records, searching for a specific registration, and retrieving a record by index. |
| Task 2 | Concurrent Set | Uses a concurrent Set created through `ConcurrentHashMap.newKeySet()` to store unique course codes. Demonstrates adding courses, preventing duplicate entries, checking whether a course exists, and removing a course. |
| Task 3 | Concurrent Map | Uses `ConcurrentHashMap` to manage student IDs and their registered course codes. Demonstrates inserting, retrieving, updating, checking, and removing student registration records. |
| Task 4 | Concurrent Queue | Uses `ConcurrentLinkedQueue` to manage registration requests. Demonstrates adding requests, viewing the first request, and processing requests in First-In, First-Out (FIFO) order until the queue is empty. |
| Task 5 | Parallel Stream Analysis | Uses `parallelStream()` to analyse student registration records. Counts the number of students registered for each course, identifies the most popular course, and displays the thread names involved in parallel processing. |

## Output
### Task 1
<p align="center">
<img width="400" alt="image" src="https://github.com/user-attachments/assets/adf39314-07d6-460f-8810-035bcc48c275" />
<img width="400"  alt="image" src="https://github.com/user-attachments/assets/b8f002cd-d29b-4d01-bab9-e06d27488c76" />
</p>

### Task 2
<p align="center">
<img width="400" alt="image" src="https://github.com/user-attachments/assets/1b21bc60-cfd5-4d0f-be50-29053324895d" />
</p>

### Task 3
<p align="center">
<img width="400"  alt="image" src="https://github.com/user-attachments/assets/7fd7c92a-d951-48f6-9c68-306fb50dccde" />
<img width="300"  alt="image" src="https://github.com/user-attachments/assets/f4d10405-cf4f-47c3-81f1-ad559ecf2da1" />
</p>

### Task 4
<p align="center">
<img width="400"  alt="image" src="https://github.com/user-attachments/assets/8ac2578b-1eb4-4ca1-aa28-98950819a0d8" />
</p>

### Task 5
<p align="center">
<img width="400"  alt="image" src="https://github.com/user-attachments/assets/d1ae83b1-9aae-482e-9f83-db11d07c43b9" />
<img width="400"  alt="image" src="https://github.com/user-attachments/assets/64bb297b-85da-443b-9d90-4085cf97d905" />
</p>

## Project Structure

```text
CourseRegistrationSystem/
│
├── src/
│   └── CourseRegistrationSystem.java
│
└── README.md
```

*Note: The project structure may vary depending on how the project is configured in IntelliJ IDEA.*

## How to Run

Follow these steps to run the project:

### 1. Clone the Repository

Open your terminal and execute:

```bash
git clone https://github.com/ZiLing03/CourseRegistrationSystem.git
```

### 2. Open the Project in IntelliJ IDEA

1. Launch IntelliJ IDEA.
2. Select **Open**.
3. Locate and select the cloned project folder.
4. Wait for IntelliJ IDEA to load and configure the project.

### 3. Open the Java File

1. In IntelliJ IDEA, locate the `main` folder in your project.
2. Find and open `CourseRegistrationSystem.java`.

### 4. Run the Program

1. Open `CourseRegistrationSystem.java`.
2. Click the green **Run** icon displayed at the top-right corner of the editor.
3. Select **Run 'CourseRegistrationSystem.java'**.

### 5. View the Output

The program execution results will appear in the IntelliJ IDEA Run console.

The output is organised into five sections corresponding to the five assignment tasks.


## Repository

GitHub: https://github.com/ZiLing03/CourseRegistrationSystem.git

