number_array = []
number = 0
counter = 0
while number != 22:
    number = int(input('Enter a number: '))
    if number >1 and number <=15:
        number_array += [number]
        counter +=1
    elif number !=22 :
        Print('invalid input')
        
for index in range(1,counter+1):
    for star in range(number_array[index]):
        print("*", end=" ")
    print()
        
