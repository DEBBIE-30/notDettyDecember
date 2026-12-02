def back_to_sender_logistics(number):
    basePay = 5000
    ridersWage =0
    if number <50:
        ridersWage =basePay +(160 * number)
    elif number >=50 and number <60:
        ridersWage =basePay +(200 * number)
    elif number >=60 and number <70:
        ridersWage =basePay +(250 * number)
    else:
        ridersWage =basePay +(500 * number)
    return ridersWage
number =int(input("Input your number of successful deliveries here: "))
riders_wage_for_the_day = back_to_sender_logistics(number)
print ("Your wage for today is ", riders_wage_for_the_day)
