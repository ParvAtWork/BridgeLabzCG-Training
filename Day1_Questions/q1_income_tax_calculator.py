"""
Annual Personal Income Tax Progressive Slab Calculator

Scenario:
At Summit Advisory, tax consultant Priya prepares quick annual tax estimates
for salaried clients. Under a four-band progressive schedule:
- Income up to Rs 300000 is tax-free (0%).
- Income between Rs 300001 and Rs 700000 pays 5%.
- Income between Rs 700001 and Rs 1200000 pays 10%.
- Every Rupee above Rs 1200000 pays 15%.

A 4% health-and-education cess applies on top of the calculated base tax.

Compute the exact base tax, 4% cess, total annual tax, and net take-home
income for a client earning Rs 1400000.00.

Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
Cess: Add 4% cess on the computed base tax.
Report: Print base tax, cess, total tax, and net take-home income.

Problem Requirement:
Calculate progressive income tax across four slabs, add 4% cess, and report
net annual take-home pay.

Sample Input:
Annual Taxable Income: Rs 1400000.00

Sample Output:
Base Tax       : Rs 100000.00
Cess (4%)      : Rs 4000.00
Total Tax      : Rs 104000.00
Net Take-Home  : Rs 1296000.00
"""

SLAB_1_LIMIT = 300000
SLAB_2_LIMIT = 700000
SLAB_3_LIMIT = 1200000

CESS_RATE = 0.04


def calculate_base_tax(income):
    tax = 0

    if income > SLAB_3_LIMIT:
        tax = tax + (income - SLAB_3_LIMIT) * 0.15
        income = SLAB_3_LIMIT

    if income > SLAB_2_LIMIT:
        tax = tax + (income - SLAB_2_LIMIT) * 0.10
        income = SLAB_2_LIMIT

    if income > SLAB_1_LIMIT:
        tax = tax + (income - SLAB_1_LIMIT) * 0.05

    return tax

def main():
    income = float(input("Enter the Annual Taxable Income: Rs "))

    if income < 0:
        print("Invalid Income Input! ")
        return

    base_tax = calculate_base_tax(income)
    cess = base_tax * CESS_RATE
    total_tax = base_tax + cess
    net_take_home = income - total_tax

    print(f"Base Tax         : Rs {base_tax:.2f}")
    print(f"Cess  (4%)       : Rs{cess:.2f}")
    print(f"Total Tax        : Rs {total_tax:.2f}");
    print(f"Net Take-Home    : Rs {net_take_home:.2f}")


main()

