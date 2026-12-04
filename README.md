# Placement Training

A collection of Java and C++ exercises covering sorting, searching, recursion, linked lists, trees, arrays, stacks, and matrix operations.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or later
- A C++ compiler such as `g++`
- Git

### Clone the Repository

```bash
git clone https://github.com/Gaurish-10/Placement-Training.git
cd Placement-Training
```

## Java Programs

Run Java programs from the repository root:

```bash
javac "Java programs/<FileName>.java"
java -cp "Java programs" <ClassName>
```

| Program | Description |
|:--|:--|
| Bubble Sort | Sorts an array using adjacent element swaps |
| Selection Sort | Finds and places the minimum element in each position |
| Insertion Sort | Builds a sorted array by inserting elements in order |
| Linear Search | Searches for a target by checking every element |
| Binary Search | Searches a sorted array using divide-and-conquer |
| String Recursion | Reverses a string and checks for a palindrome |
| Singly Linked List | Adds, deletes, and prints nodes through a menu |
| Circular Linked List | Adds, deletes, and prints circular nodes through a menu |
| Doubly Linked List | Adds, deletes, and prints bidirectional nodes through a menu |
| Binary Tree Traversals | Performs in-order, pre-order, and post-order traversals |
| Baseball Game | Implements a stack-based baseball score calculator |
| Container With Most Water | Finds the largest area between two height values |
| Create Target Array in Given Order | Builds an array by inserting values at specified indices |
| Evaluate Reverse Polish Notation | Evaluates postfix expressions using a stack |
| Fibonacci Number | Calculates the nth Fibonacci number |
| Maximum Subarray | Finds the subarray with the largest sum |
| Peak Index in a Mountain Array | Finds the peak index in a mountain-shaped array |
| Remove Duplicates from Sorted List | Removes duplicate nodes from a sorted linked list |
| Running Sum of 1D Array | Computes the cumulative sum of an array |
| Single Number | Finds the element that occurs only once |

### Sorting

- `BubbleSort.java`
- `SelectionSort.java`
- `InsertionSort.java`

### Searching

- `LinearSearch.java`
- `BinarySearch.java`
- `PeakIndexInAMonuntainArray.java`

### Recursion

- `main.java`
- `FibonacciNumber.java`

### Data Structures

- `SLL.java` — Singly linked list
- `CLL.java` — Circular linked list
- `DLL.java` — Doubly linked list
- `DSATree.java` — Binary tree traversals
- `RemoveDuplicatesFromSortedList.java` — Linked list duplicate removal

### Arrays and Stacks

- `BaseballGame.java`
- `ContainerWithMostWater.java`
- `CreateTargetArrayInGivenOrder.java`
- `EvaluateReversePolishNotation.java`
- `MaxSubArray.java`
- `RunningSum1darray.java`
- `SingleNumber.java`

## C++ Programs

Run C++ programs from the repository root:

```bash
g++ "C++ programs/<FileName>.cpp" -o <OutputName>
./<OutputName>
```

| Program | Description |
|:--|:--|
| Matrix Input and Output | Reads and prints a 3 × 2 matrix |
| Matrix Printing | Prints a fixed 3 × 3 matrix |
| Maximum Row Sum | Finds the row with the largest sum |
| Maximum Column Sum | Finds the column with the largest sum |
| Count Ones | Counts occurrences of `1` in a matrix |
| Matrix Addition | Adds two matrices by index |

## Example Commands

### Java

```bash
javac "Java programs/BubbleSort.java"
java -cp "Java programs" BubbleSort
```

```bash
javac "Java programs/DSATree.java"
java -cp "Java programs" DSATree
```

### C++

```bash
g++ "C++ programs/Matrix.cpp" -o Matrix
./Matrix
```

```bash
g++ "C++ programs/MatrixRowSum.cpp" -o MatrixRowSum
./MatrixRowSum
```

## Project Structure

```text
Placement-Training/
├── README.md
├── Java programs/
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── LinearSearch.java
│   ├── BinarySearch.java
│   ├── main.java
│   ├── SLL.java
│   ├── CLL.java
│   ├── DLL.java
│   ├── DSATree.java
│   ├── BaseballGame.java
│   ├── ContainerWithMostWater.java
│   ├── CreateTargetArrayInGivenOrder.java
│   ├── EvaluateReversePolishNotation.java
│   ├── FibonacciNumber.java
│   ├── MaxSubArray.java
│   ├── PeakIndexInAMonuntainArray.java
│   ├── RemoveDuplicatesFromSortedList.java
│   ├── RunningSum1darray.java
│   └── SingleNumber.java
└── C++ programs/
    ├── Matrix.cpp
    ├── Print.cpp
    ├── MatrixRowSum.cpp
    ├── MatrixColumnSum.cpp
    ├── Count1InMatrix.cpp
    └── IndexAddMatrix.cpp
```

## Contributing

1. Fork the repository.
2. Create a feature branch:

```bash
git checkout -b feature/new-exercise
```

3. Make your changes and commit them:

```bash
git add .
git commit -m "Add new exercise"
```

4. Push the branch and open a pull request:

```bash
git push origin feature/new-exercise
```

## License

This project is provided for learning and practice purposes.
