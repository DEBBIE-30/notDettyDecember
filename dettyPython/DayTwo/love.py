def love(numberOne,numberTwo):
    if numberOne %2 ==0 and numberTwo %2 !=0:
        return True
    elif numberOne %2 !=0 and numberTwo %2 ==0:
        return True
    else:
        return False
numberOne =int(input("Timmy how many petals are in your flower o?? "))
numberTwo =int(input("Sarah how many petals are in your flower ?? "))
result =love(numberOne,numberTwo)
print(result)
