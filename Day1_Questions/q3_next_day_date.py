"""
Calendar Next-Day Date Rollover Calculator

Given day, month and year, print tomorrow's date.
Handle 30/31-day months, leap-year February (29 vs 28 days),
and Dec 31 -> 01-01 of next year.

Sample Input:
Current Date: 28-02-2024

Sample Output:
Next Date: 29-02-2024
"""


def is_leap_year(year):

    return (year % 4 == 0 and year % 100 != 0) or (year % 400 == 0)


def days_in_month(month, year):

    if month == 2:
        if is_leap_year(year):
            return 29
        return 28

    if month in (4, 6, 9, 11):
        return 30

    return 31


def next_date(day, month, year):

    day = day + 1


    if day > days_in_month(month, year):
        day = 1
        month = month + 1


        if month > 12:
            month = 1
            year = year + 1

    return day, month, year


def main():
    text = input("Enter Current Date (DD-MM-YYYY): ").strip()

    try:
        day, month, year = text.split("-")
        day = int(day)
        month = int(month)
        year = int(year)
    except ValueError:
        print("Invalid format! Use DD-MM-YYYY, example 28-02-2024")
        return

    if month < 1 or month > 12:
        print("Invalid month!")
        return

    if day < 1 or day > days_in_month(month, year):
        print("Invalid day for this month!")
        return

    new_day, new_month, new_year = next_date(day, month, year)

    print(f"Next Date: {new_day:02d}-{new_month:02d}-{new_year}")


main()