# University Course Planner

## Project Overview

University Course Planner is a Java application that helps students organize university courses and their prerequisite relationships.

The application represents courses as vertices in a directed graph. A directed edge from course A to course B means that course A must be completed before course B.

The project uses graph algorithms to generate valid course orders, identify circular prerequisites, and determine which courses students are eligible to take.

## Features

- Display all available courses.
- Add and remove courses.
- Add and display prerequisite relationships.
- Generate a valid course order using Kahn's algorithm.
- Generate a valid course order using DFS topological sorting.
- Detect circular prerequisites and display the courses involved.
- Find eligible courses based on completed courses.
- Compare the performance of two graph algorithms.
- Validate course information and prerequisite relationships.

## Technologies Used

- Java
- IntelliJ IDEA
- Princeton Algorithms Library (algs4)
- Directed Graphs
- Hash Symbol Tables
- Queue-based processing

## Algorithms

### 1. Kahn's Algorithm

An independently implemented topological sorting algorithm that uses vertex in-degrees and a queue to generate a valid course order.

### 2. DFS Topological Sorting

Uses Princeton's `Topological` and depth-first search implementation to generate a valid course order.

### 3. Cycle Detection

Uses Princeton's `DirectedCycle` class to identify circular prerequisite relationships.

## Project Structure

```text
UniversityCoursePlanner/
├── src/
│   ├── Main.java
│   ├── Course.java
│   ├── CoursePlanner.java
│   ├── KahnAlgorithm.java
│   ├── CourseData.java
│   └── AlgorithmComparison.java
├── data/
│   └── courses.txt
├── tests/
│   └── TestCases.java
├── README.md
└── report.pdf
```

## How to Run

1. Install Java JDK.
2. Open the project in IntelliJ IDEA.
3. Add the Princeton `algs4.jar` library to the project.
4. Run `Main.java`.
5. Follow the menu instructions.

## Testing

The project includes tests for:

- Cycle detection.
- Kahn's algorithm with cyclic graphs.
- DFS topological sorting with cyclic graphs.
- Independent courses.
- Invalid course information.
- Duplicate courses.
- Unknown prerequisite courses.
- Self-prerequisites.

## Performance Analysis

The project compares Kahn's algorithm and DFS topological sorting using graphs of different sizes.

Both algorithms have theoretical time complexity of O(V + E), where V represents vertices and E represents edges.

Their theoretical auxiliary space complexity is O(V).

## Dataset

The project uses a sample Computer Engineering course dataset inspired by the International Balkan University programme.

The dataset contains 25 courses and 40 modeled prerequisite relationships. These prerequisite relationships are used for demonstrating graph algorithms and should not be interpreted as official university registration rules.

## Author

Irem Omeragikj
