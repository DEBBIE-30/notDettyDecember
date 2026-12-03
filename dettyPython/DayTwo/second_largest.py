def second_largest(array):
    largest = array[0]
    for number in array:
        if number > largest:
            largest = number

    second = 0
    for num in arr:
        if num != largest:
            if  num > second:
                second = num
    return second

print(second_largest([4, 9, 2, 7]))    
