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



