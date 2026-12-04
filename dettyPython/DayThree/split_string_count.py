sentence = "I love programming"
new_array = sentence.split(" ")
for word in new_array:
	for letters in word:
	    if len(word)>5:
            count +=1
print("Words longer than 5 letters:", count)
