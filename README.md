# Placement Training

A collection of Java and C++ exercises covering fundamental algorithms and matrix operations.

## Contents

- [Java Programs](#java-programs)
- [C++ Programs](#c-programs)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)

## Java Programs

| Program | Description | Run |
|:--|:--|:--|
| Bubble Sort | Sorts an array using adjacent element swaps | `javac BubbleSort.java && java BubbleSort` |
| Selection Sort | Finds and places the minimum element in each position | `javac SelectionSort.java && java SelectionSort` |
| Insertion Sort | Builds a sorted array by inserting elements in order | `javac InsertionSort.java && java InsertionSort` |
| Linear Search | Searches for a target by checking every element | `javac LinearSearch.java && java LinearSearch` |
| Binary Search | Searches a sorted array using divide-and-conquer | `javac BinarySearch.java && java BinarySearch` |
| String Recursion | Reverses a string and checks for a palindrome | `javac main.java && java main` |
| Singly Linked List | Adds, deletes, and prints nodes through a menu | `javac SLL.java && java SLL` |
| Circular Linked List | Adds, deletes, and prints circular nodes through a menu | `javac CLL.java && java CLL` |
| Doubly Linked List | Adds, deletes, and prints bidirectional nodes through a menu | `javac DLL.java && java DLL` |
| Binary Tree Traversals | Performs in-order, pre-order, and post-order traversals | `javac DSATree.java && java DSATree` |

### Sorting

- **Bubble Sort:** `BubbleSort.java`
- **Selection Sort:** `SelectionSort.java`
- **Insertion Sort:** `InsertionSort.java`

### Searching

- **Linear Search:** `LinearSearch.java`
- **Binary Search:** `BinarySearch.java`

### Recursion

- **String Reversal and Palindrome:** `main.java`

### Data Structures

- **Singly Linked List:** `SLL.java` — menu for adding, deleting, and printing nodes
- **Circular Linked List:** `CLL.java` — menu for circular insertion, deletion, and display
- **Doubly Linked List:** `DLL.java` — menu for bidirectional insertion, deletion, and display
- **Binary Tree Traversals:** `DSATree.java` — demonstrates in-order, pre-order, and post-order traversal

## C++ Programs

| Program | Description | Run |
|:--|:--|:--|
| Matrix Input and Output | Reads and prints a 3 x 2 matrix | `g++ Matrix.cpp -o Matrix && ./Matrix` |
| Matrix Printing | Prints a fixed 3 x 3 matrix | `g++ Print.cpp -o Print && ./Print` |
| Maximum Row Sum | Finds the row with the largest sum | `g++ MatrixRowSum.cpp -o MatrixRowSum && ./MatrixRowSum` |
| Maximum Column Sum | Finds the column with the largest sum | `g++ MatrixColumnSum.cpp -o MatrixColumnSum && ./MatrixColumnSum` |
| Count Ones | Counts occurrences of `1` in a matrix | `g++ Count1InMatrix.cpp -o Count1InMatrix && ./Count1InMatrix` |
| Matrix Addition | Adds two matrices by index | `g++ IndexAddMatrix.cpp -o IndexAddMatrix && ./IndexAddMatrix` |

## Project Structure

```text
Placement Training/
├── BubbleSort.java
├── SelectionSort.java
├── InsertionSort.java
├── LinearSearch.java
├── BinarySearch.java
├── main.java
├── SLL.java
├── CLL.java
├── DLL.java
├── DSATree.java
├── Matrix.cpp
├── Print.cpp
├── MatrixRowSum.cpp
├── MatrixColumnSum.cpp
├── Count1InMatrix.cpp
└── IndexAddMatrix.cpp
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) for `.java` programs
- A C++ compiler such as `g++` for `.cpp` programs

### Compile all Java programs

```bash
javac *.java
```

### Compile and run a C++ program

```bash
g++ Matrix.cpp -o Matrix
./Matrix
```
