# Capgemini Training - Practice Questions

Solutions for the practice questions given in CG GLA Training 2027 (Java Full Stack Program with GenAI). Day 1 is solved in Python, Day 2 onwards in Java.

## Day 1 Questions

All Day 1 solutions are inside the `Day1_Questions` folder.

### 1. Annual Personal Income Tax Progressive Slab Calculator
Calculates progressive income tax across four slabs (0-3L @ 0%, 3L-7L @ 5%,
7L-12L @ 10%, above 12L @ 15%), adds 4% cess on the base tax, and prints
base tax, cess, total tax and net take-home income.

File: `q1_income_tax_calculator.py`

### 2. Freight Cargo Multi-Zone Distance and Hazard Tariff
Calculates the freight charge using zone rates per kg (N=12, S=15, E=18, W=14).
Adds a 10% heavy fee above 50 kg, a Rs 500 escort fee for hazardous cargo,
and multiplies the total by 1.25 for priority overnight delivery.

File: `q2_freight_tariff.py`

### 3. Calendar Next-Day Date Rollover Calculator
Takes a date (DD-MM-YYYY) and prints the next day's date. Handles 30/31-day
months, leap-year February and the Dec 31 to Jan 1 year change.

File: `q3_next_day_date.py`

### 4. Clock Angle Between Hour and Minute Hands
Takes a time (H:MM) and prints the smaller angle between the hour hand and
the minute hand.

File: `q4_clock_angle.py`

## How to run

Open a terminal in the project folder and run:

```
python Day1_Questions\q1_income_tax_calculator.py
python Day1_Questions\q2_freight_tariff.py
python Day1_Questions\q3_next_day_date.py
python Day1_Questions\q4_clock_angle.py
```

## Sample Inputs

| Question | Sample Input | Sample Output |
|---|---|---|
| Q1 | 1400000 | Net Take-Home : Rs 1296000.00 |
| Q2 | E, 60, Yes, Yes | Priority Total : Rs 2110.00 |
| Q3 | 28-02-2024 | Next Date: 29-02-2024 |
| Q4 | 3:30 | Smaller Hand Angle at 3:30 -> 75.0 degrees |

## Tech

- Language: Python 3.13
- IDE: PyCharm


---

## Day 2 Questions

All Day 2 solutions are inside the `Day2_Questions` folder.

File: `Q5LoanApprovalScreener.java`
File: `Q6QuadraticRoots.java`
File: `Q7HotelTariff.java`
File: `Q8RectangleOverlap.java`
File: `Q9ThermostatMode.java`

### 5. Three-Factor Loan Approval Risk Tier Screener
Classifies a loan application into Prime, Standard, Manual Review or Rejected using credit score, annual income and debt-to-income ratio.

**Rules (checked in this order):**
- Score < 600: **Rejected**
- Score >= 750 and debt <= 40%: **Approved (Prime 9.0%)**
- Score 600-749, debt <= 35% and income >= Rs 400000: **Approved (Standard 11.5%)**
- Everything else: **Manual Review**

**Sample Input**
```
Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
```
**Sample Output**
```
Loan Decision: Approved (Prime 9.0%)
```

### 6. Quadratic Equation Roots Nature and Value Finder
Finds the discriminant of ax^2 + bx + c = 0, tells the nature of the roots and prints the real roots to two decimal places.

**Rules:**
- Discriminant D = b*b - 4*a*c (a must not be 0)
- D > 0: two real roots
- D == 0: one repeated real root
- D < 0: Complex (No Real Roots)

**Sample Input**
```
Coefficients: a = 1, b = -5, c = 6
```
**Sample Output**
```
Discriminant: 1.00 | Nature: Two Real Roots
Root 1: 3.00 | Root 2: 2.00
```

### 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
Calculates the total bill for a multi-night stay using room type, season uplift, weekend fee and breakfast add-on.

**Rules:**
- Base nightly rate: S = Rs 2500, D = Rs 4000, U = Rs 7000
- Peak season: add 25% on the base rate
- Weekend: add Rs 500 per night
- Breakfast: add Rs 350 per night
- Total = nightly rate x number of nights

**Sample Input**
```
Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
```
**Sample Output**
```
Nightly Rate : Rs 5850.00
3-Night Total: Rs 17550.00
```

### 8. Warehouse Four-Corner Overlap Rectangle Checker
Checks whether two axis-aligned rectangular floor zones overlap and calculates the overlap area.

**Rules:**
- Overlap width = min(x2, x4) - max(x1, x3)
- Overlap height = min(y2, y4) - max(y1, y3)
- Zones overlap only when width > 0 AND height > 0
- Overlap area = width x height (0 if there is no overlap)

**Sample Input**
```
Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
```
**Sample Output**
```
Zones Overlap: Yes | Overlap Area: 4 sq.m
```

### 9. Smart Thermostat Seasonal Energy Mode Selector
Selects the air-conditioning mode from the season and the current room temperature.

**Rules:**
- Summer ('S'): above 28 C = High Cool, 23 to 28 C = Eco Cool, below 23 C = Fan Only
- Winter ('W'): below 16 C = High Heat, 16 to 22 C = Eco Heat, above 22 C = Fan Only

**Sample Input**
```
Season: 'S' (Summer) | Room Temp: 26 C
```
**Sample Output**
```
Season: Summer | Temp: 26 C -> Mode: Eco Cool
```

---

## Day 3 Questions

All Day 3 solutions are inside the `Day3_Questions` folder.

### 10. Combined Access Rights Checker (View, Edit, Delete)

**Scenario**
At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).

Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.

**Rules:**
1. Flag Weights: View = 1, Edit = 2, Delete = 4.
2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.

**Problem Requirement**
Decode numeric permission flags (1 = View, 2 = Edit, 4 = Delete) using paired number-flag checks.

**Sample Input**
```
Permission Code: 5
```
**Sample Output**
```
Code 5 -> View: Yes | Edit: No | Delete: Yes
```

File: `Q10AccessRightsChecker.java`
