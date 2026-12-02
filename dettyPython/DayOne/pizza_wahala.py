people = int(input("Enter number of people: "))
pizza_type = input("Enter pizza type: ")

slices = 0
price = 0

if pizza_type == "Sapa":
    slices = 4
    price = 2500

elif pizza_type == "Small":
    slices = 6
    price = 2900

elif pizza_type == "Big":
    slices = 8
    price = 4000

elif pizza_type == "Odogwu":
    slices = 12
    price = 5200
else:
    print("Invalid pizza type!")
if slices > 0:
    boxes = people // slices
    leftover = (boxes * slices) - people
    total_price = boxes * price

    print("Number of boxes to buy =", boxes)
    print("Leftover slices =", leftover)
    print("Total price =", total_price)
