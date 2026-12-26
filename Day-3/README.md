\# Day 3 - Smart Thermostat Seasonal Energy Mode Selector



\## Problem Statement

Select the thermostat operating mode based on the season and indoor room temperature.



\## Conditions



\### Summer (S)

\- Above 28°C → High Cool

\- 23°C to 28°C → Eco Cool

\- Below 23°C → Fan Only



\### Winter (W)

\- Below 16°C → High Heat

\- 16°C to 22°C → Eco Heat

\- Above 22°C → Fan Only



\## Sample Input

Season: S  

Room Temperature: 26°C



\## Sample Output

Season: Summer | Temp: 26 C -> Mode: Eco Cool



\## Technology Used

\- Java

\- Conditional Statements (if-else)



\## File

`SmartThermostat.java`




---

# Question 10 - Combined Access Rights Checker

## Problem Statement
Decode numeric permission flags using bitwise AND operations.

## Permission Flags
- 1 = View
- 2 = Edit
- 4 = Delete

## Sample Input
Permission Code: 5

## Sample Output
Code 5 -> View: Yes | Edit: No | Delete: Yes

## Java File
AccessRightsChecker.java


---

# Question 11 - University Ending Score & Honors Standing Converter

## Problem Statement
Calculate percentage, convert it to a 10-point score, and determine academic standing.

## Sample Input
Marks: 92, 88, 90

## Sample Output
Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction

## Java File
UniversityScore.java

---

# Question 12 - Water Supply Meter Tiered Commercial Bill

## Problem Statement
Calculate commercial water bills using progressive consumption slabs, conservation rebates, and high-usage levy.

## Rate Structure
- 0-20 kL: Rs 15/kL
- 21-50 kL: Rs 28/kL
- Above 50 kL: Rs 42/kL
- Under 15 kL: Rs 100 rebate
- Above 60 kL: 12% levy

## Sample Input
Usage: 65 kL

## Sample Output
Total Bill: Rs 1982.40

## Java File
WaterBill.java

