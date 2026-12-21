\# Warehouse Four-Corner Overlap Rectangle Checker



\## About

A Java-based program that checks whether two axis-aligned rectangular zones overlap and calculates their overlapping area.



\## Problem Description

The program takes the coordinates of two rectangular zones and determines whether they overlap.



\## Logic

\- Calculate overlap width using:

&#x20; `min(x2, x4) - max(x1, x3)`

\- Calculate overlap height using:

&#x20; `min(y2, y4) - max(y1, y3)`

\- Overlap exists if both width and height are greater than zero.

\- Overlap Area = Width × Height.



\## Sample Input

Zone 1: (0,0) to (5,5)

Zone 2: (3,3) to (8,8)



\## Sample Output

Zones Overlap: Yes | Overlap Area: 4 sq.m



\## Technologies Used

\- Java

\- Math.min()

\- Math.max()

\- Conditional Statements



\## How to Run



Compile:

`javac Main.java`



Run:

`java Main`



\## Author

Kartik Rajput

