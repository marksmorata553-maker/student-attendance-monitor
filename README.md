# Student Attendance Monitor

A console-based Java program for recording and reviewing student attendance for a single class session.

## Features

- Enter a session date and register up to 100 students (ID and name)
- Mark each student Present (P) or Absent (A), with input validation
- View the attendance list in a table
- Correct a student’s status by searching their ID
- See a session summary: total, present, absent, and attendance percentage

## Requirements

- Java Development Kit (JDK) 8 or later

## Usage

1. Enter the session date (MM/DD/YYYY).
2. Enter the number of students, then each student’s ID and name.
3. Mark each student as `P` or `A`.
4. Choose from the main menu:

| Choice | Action |
|--------|--------|
| 1 | View Attendance |
| 2 | Correct Attendance |
| 3 | Session Summary |
| 4 | Exit |

## Sample Output

```
           SESSION SUMMARY
Session Date:  12/17/2026
Total Students:  3
Present:  2
Absent:  1
Attendance Percentage:  66.67%
======================================
```


