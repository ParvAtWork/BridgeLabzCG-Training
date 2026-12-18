# Capgemini Training - Practice Questions

Python solutions for the practice questions given in CG GLA Training 2027
(Java Full Stack Program with GenAI).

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