def string_to_length(array):
    new_array = []
    for items in array:
        count = 0
        for letter in items:
            count +=1
        if count !=0:
            new_array.append(count)
        else:
            continue;
    return new_array
texts = ["apple","basket","sand"]
print(string_to_length(texts))
