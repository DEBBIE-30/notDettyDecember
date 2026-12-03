def equivalent(array):
    new_collection = []
    for items in array:
        if items % 2 ==0:
            new_collection.append(True)
        else:
            new_collection.append(False)
    return new_collection

numbers = [1,2,3,4,5]
print(equivalent(numbers))
