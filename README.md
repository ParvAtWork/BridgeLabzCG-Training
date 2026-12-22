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

### 11. University Ending Score & Honors Standing Converter

**Scenario**
At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts the percentage to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' (only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.

Evaluate subject marks 92, 88 and 90 and display percentage, 10-point score and ending standing.

**Rules:**
1. Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
2. Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.

**Problem Requirement**
Convert 3 subject marks to percentage, 10-point score and academic standing, obeying subject floors.

**Sample Input**
```
Marks: 92, 88, 90
```
**Sample Output**
```
Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
```

File: `Q11UniversityHonorsConverter.java`

### 12. Water Supply Meter Tiered Commercial Bill

**Scenario**
CityWater bills shops in kiloliters: 0-20 kL @ Rs 15, 21-50 kL @ Rs 28, above 50 kL @ Rs 42. Shops using under 15 kL earn a Rs 100 conservation rebate; shops exceeding 60 kL pay a 12% water-stress levy on the usage charge.

Calculate the bill for a restaurant consuming 65 kL for the current month.

**Rules:**
1. Progressive Slabs: First 20 @ Rs 15, next 30 @ Rs 28, remainder @ Rs 42.
2. Rebate / Levy: Under 15 kL deducts Rs 100; above 60 kL adds 12% levy on usage charge.

**Problem Requirement**
Compute a commercial water bill across three progressive slabs plus rebate or high-usage levy.

**Sample Input**
```
Usage: 65 kL
```
**Sample Output**
```
Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40
```

File: `Q12WaterBillCalculator.java`

### 13. Exact Change Coin & Note Minimum Breakdown

**Scenario**
At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2 and 1.

Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.

**Rules:**
1. Change Owed: Paid amount minus ticket fare.
2. Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.

**Problem Requirement**
Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.

**Sample Input**
```
Paid: Rs 2000 | Ticket Fare: Rs 637
```
**Sample Output**
```
Change Owed: Rs 1363
500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1
```

File: `Q13ExactChangeBreakdown.java`

### 14. Train Arrival 24-Hour Time Addition With Day Wrap

**Scenario**
Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.

Starting at 22:45 with a 195-minute journey, compute the exact arrival day offset and HH:MM.

**Rules:**
1. Convert to Total Minutes: (hour * 60 + minute) + duration.
2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.

**Problem Requirement**
Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.

**Sample Input**
```
Departure: 22:45 | Travel Duration: 195 minutes
```
**Sample Output**
```
Arrival Time: 02:00 (+1 day)
```

File: `Q14TrainArrivalCalculator.java`

### 15. Parcel Delivery Priority Lane Score Assigner

**Scenario**
Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds +40 points, perishable adds +50 points, express adds +30 points, and distance over 200 km adds +20 points. Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and < 40 label 'Tier-3 Standard'.

Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.

**Rules:**
1. Additive Points: Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
2. Tiers: >= 80 Urgent, >= 40 Fast, < 40 Standard.

**Problem Requirement**
Sum conditional priority points for a shipment and assign its urgency tier.

**Sample Input**
```
Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
```
**Sample Output**
```
Priority Score: 90 | Tier: Tier-1 Urgent
```

File: `Q15ParcelPriorityAssigner.java`

---

## Day 4 Questions

All Day 4 solutions are inside the `Day4_Questions` folder.

### 16. Spiral Clockwise 3x3 Warehouse Shelf Walk

**Scenario**
Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral: top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell. Track top, bottom, left and right boundaries narrowing inward until every cell has been visited once.

**Rules:**
1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
2. Output: Print all 9 visited bin numbers in spiral order.

**Problem Requirement**
Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.

**Sample Input**
```
3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
```
**Sample Output**
```
Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

File: `Q16SpiralShelfWalk.java`

### 17. Grid 90-Degree Clockwise Floor Plan Rotator

**Scenario**
Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead. Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.

**Rules:**
1. Two-Step Rotation: First flip across the main diagonal, then reverse each row left to right.
2. Print: Display all 3 rotated rows.

**Problem Requirement**
Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.

**Sample Input**
```
Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
```
**Sample Output**
```
Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3]
```

File: `Q17GridRotator.java`

### 18. Terrain Map Saddle-Point Lookout Spotter

**Scenario**
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout: a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column. Check each row's minimum value and verify whether that exact cell is also the maximum in its column.

**Rules:**
1. Dual Condition: Cell must be the minimum in its row and the maximum in its column.
2. Output: Print the value and 1-based row/column position.

**Problem Requirement**
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.

**Sample Input**
```
Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
```
**Sample Output**
```
Saddle Point: 15 at (Row 3, Col 1)
```

File: `Q18SaddlePointFinder.java`
