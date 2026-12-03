def count_negatives(array):
    count = 0
    for number in array:
        if number < 0:
            count += 1
    return count

print(count_negatives([3, -1, -5, 8, -2]))
