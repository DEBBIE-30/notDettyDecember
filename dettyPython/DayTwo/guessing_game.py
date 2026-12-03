
number =30
guessedNumber =0

while guessedNumber !=30:
    guessedNumber =int(input("Guess the number I picked: "));

    if guessedNumber <30:
        print("Too low! try again. ")
    elif guessedNumber >30:
        print("Too high! try again. ")
    else:
        print("Hehe...you got it. ")
