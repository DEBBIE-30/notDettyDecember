number = int(input("Enter number: "))
counter = 0

for index in range(1, number + 1):
    if number % index  == 0:
        prime_counter += 1

if counter == 2:
    print("It is a prime number")
    print("The prime numbers from 1 to ", number, " are:")
    for counterr in range(1, number + 1):
        counter = 0
        for indexx in range(1, counterr + 1):
            if counterr % indexx == 0:
                counter += 1
        if counterr == 2:
            print(counter)
else:
    print("It is not a prime number")
