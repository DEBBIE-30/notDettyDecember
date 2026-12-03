
balance = 1000;
option = 0;


while option !=4:
	print("""
	...................Welcome to Q-Banks.........................
	1.Deposit
	2.Withdraw
	3.Check balance
	4.Exit
	..............................................................
	""")

	option =int(input("Select one option: "))
        switch option:
		    case 1:
			    deposit =int(input("How much are you depositing today? ")); 
                balance = balance + deposit;
            break;
            case 2:
                withdrawal =int(input("How much are you withdrawing today? "));
                if (withdrawal < balance)
                    balance = balance - withdrawal;
                else:
                    print("Insufficient funds");
            break;
            case 3:
                print("Your balance is " + balance);
            break;
