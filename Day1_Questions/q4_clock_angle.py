"""
Clock Angle Between Hour and Minute Hands

Hour angle = (hour % 12) * 30 + minute * 0.5
Minute angle = minute * 6
Smaller angle = absolute difference, and if above 180 then 360 minus it.

Sample Input:
Time: 3:30

Sample Output:
Smaller Hand Angle at 3:30 -> 75.0 degrees
"""


def clock_angle(hour, minute):
    """Hour aur minute ki suyi ke beech ka chhota angle wapas deta hai."""
    hour_angle = (hour % 12) * 30 + minute * 0.5
    minute_angle = minute * 6

    angle = abs(hour_angle - minute_angle)

    # Chhota angle chahiye, isliye 180 se bada ho toh 360 se ghatao
    if angle > 180:
        angle = 360 - angle

    return angle


def main():
    text = input("Enter Time (H:MM): ").strip()

    try:
        hour, minute = text.split(":")
        hour = int(hour)
        minute = int(minute)
    except ValueError:
        print("Invalid format! Use H:MM, example 3:30")
        return

    if hour < 0 or hour > 23:
        print("Invalid hour! Use 0 to 23.")
        return

    if minute < 0 or minute > 59:
        print("Invalid minute! Use 0 to 59.")
        return

    angle = clock_angle(hour, minute)

    print(f"Smaller Hand Angle at {hour}:{minute:02d} -> {angle} degrees")


main()