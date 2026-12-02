def upper_case(text):

lower = 'abcdefghijklmnopqrstuvwxyz'
upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
result =''

	for letter in text:
		if letter in small:
			result += upper(lower.index(letter))
		else:
			result += letter
			
	return result
text = input("Enter a word: ")
print(upper_case(text))
