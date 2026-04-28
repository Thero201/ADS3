# Sorting and Searching Algorithm Analysis

## Project Overview

This project focuses on implementing and analyzing the performance of different sorting and searching algorithms.
The selected algorithms are **Bubble Sort (basic)**, **Quick Sort (advanced)**, and **Binary Search**.

The goal of this project is to compare their efficiency using different input sizes and data types, and evaluate how well the practical results match theoretical Big-O complexity.

---

## ️ Algorithms Description

### 1. Bubble Sort

Bubble Sort is a simple comparison-based algorithm that repeatedly swaps adjacent elements if they are in the wrong order.

**Time Complexity:**

* Best Case: O(n)
* Average Case: O(n²)
* Worst Case: O(n²)

---

### 2. Quick Sort

Quick Sort is a divide-and-conquer algorithm that selects a pivot element and partitions the array into two smaller subarrays.

**Time Complexity:**

* Best Case: O(n log n)
* Average Case: O(n log n)
* Worst Case: O(n²)

---

### 3. Binary Search

Binary Search works by repeatedly dividing a **sorted array** in half and checking the middle element.

**Time Complexity:**

* Best Case: O(1)
* Average Case: O(log n)
* Worst Case: O(log n)

**Important:** Binary Search requires a sorted array.

---

##  Experimental Results

| Algorithm | Input Type | Size | Time (ns) |
| --------- | ---------- | ---- | --------- |
| Bubble    | Random     | 10   | 4800      |
| Bubble    | Random     | 100  | 190600    |
| Bubble    | Random     | 1000 | 3911500   |
| Bubble    | Sorted     | 10   | 1900      |
| Bubble    | Sorted     | 100  | 12200     |
| Bubble    | Sorted     | 1000 | 646100    |
| Quick     | Random     | 10   | 11300     |
| Quick     | Random     | 100  | 26100     |
| Quick     | Random     | 1000 | 276100    |
| Quick     | Sorted     | 10   | 18000     |
| Quick     | Sorted     | 100  | 23600     |
| Quick     | Sorted     | 1000 | 1370800   |
| Binary    | Sorted     | 10   | 2700      |
| Binary    | Sorted     | 100  | 1000      |
| Binary    | Sorted     | 1000 | 900       |

---

## Analysis

* **Quick Sort performed faster** than Bubble Sort, especially on larger datasets.
* **Bubble Sort becomes very slow** as the size of the array increases due to its O(n²) complexity.
* **Binary Search is extremely efficient**, as its complexity is O(log n).

###  Effect of Input Size

As the array size increases, execution time grows significantly, especially for Bubble Sort.

###  Sorted vs Random Data

* Bubble Sort works faster on sorted arrays due to fewer swaps.
* Quick Sort performance can vary depending on pivot selection.

###  Big-O Comparison

The experimental results match the theoretical expectations:

* Bubble Sort - slow growth (quadratic)
* Quick Sort - fast growth (logarithmic behavior)
* Binary Search - very efficient

---

##  Reflection

This project helped me understand how algorithm efficiency changes with input size and data structure.
I learned that theoretical complexity directly impacts real-world performance.

The most interesting part was comparing Bubble Sort and Quick Sort, where the difference becomes very noticeable on large datasets.
The main challenge was correctly implementing Quick Sort and ensuring fair performance measurement.


