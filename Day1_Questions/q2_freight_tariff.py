"""
Freight Cargo Multi-Zone Distance and Hazard Tariff

Zone rates per kg: N=12, S=15, E=18, W=14.
Base = weight x zone rate.
If weight > 50 kg, add 10% of base (heavy fee).
If hazardous, add flat Rs 500 escort fee.
If priority overnight, multiply combined total by 1.25.

Sample Input:
Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes

Sample Output:
Zone Base Charge  : Rs 1080.00
Heavy Fee (10%)   : Rs 108.00
Hazard Escort Fee : Rs 500.00
Priority Total    : Rs 2110.00
"""



ZONE_RATES = {"N":12 ,  "S": 15 , "E": 18 , "W": 14}
HEAVY_LIMIT = 50
HEAVY_FEE_RATES = 0.10
ESCORT_FEE = 500
PRIORITY_MULTIPLIER = 1.25

def calculator_tariff(zone , weight , hazardous, priority):
    base = weight * ZONE_RATES[zone]

    heavy_fee = 0
    if weight > HEAVY_LIMIT:
        heavy_fee = base * HEAVY_FEE_RATES

    hazard_escort_fee = 0
    if hazardous:
        hazard_escort_fee = ESCORT_FEE

    total = base +heavy_fee + hazard_escort_fee

    if priority:
        total = total * PRIORITY_MULTIPLIER

    return base , heavy_fee , hazard_escort_fee , total

def main():
    zone = input("Enter Zone (N/S/E/W): ").strip().upper()
    if zone not in ZONE_RATES:
        print("Invalid zone!")
        return

    weight = float(input("Enter Weight (kg): "))
    if weight <= 0:
        print("Invalid weight!")
        return

    hazardous = input("Hazardous (Yes/No): ").strip().lower() == "yes"
    priority = input("Priority Overnight (Yes/No): ").strip().lower() == "yes"

    base, heavy_fee, escort_fee, total = calculator_tariff(zone, weight, hazardous, priority)

    print(f"Zone Base Charge  : Rs {base:.2f}")
    print(f"Heavy Fee (10%)   : Rs {heavy_fee:.2f}")
    print(f"Hazard Escort Fee : Rs {escort_fee:.2f}")
    print(f"Priority Total    : Rs {total:.2f}")


main()
