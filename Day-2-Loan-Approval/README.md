\# Day 2 - Three-Factor Loan Approval Risk Tier Screener



\## Scenario

ApexCredit Bank classifies loan applications using:

\- Credit Score

\- Annual Income

\- Debt Ratio



\## Approval Rules

\- Score below 600: Rejected

\- Score >= 750 and Debt <= 40%: Prime (9.0%)

\- Score 600-749, Debt <= 35%, Income >= Rs 400000: Standard (11.5%)

\- All other cases: Manual Review



\## Sample Input

Credit Score: 780

Annual Income: Rs 900000

Debt Ratio: 32%



\## Sample Output

Loan Decision: Approved (Prime 9.0%)



\## Language

Java

