def string_to_length(array):
    new_array = []
    text = 0
    for items in array:
        text =len(items)
        if text !=0:
            new_array.append(text)
        else:
            continue;
    return new_array
texts = ["apple","basket","sand"]
print(string_to_length(texts))
