function CountNegatives(array) {
    let count = 0;
    for (let index = 0; index < array.length; index++) {
        if (array[index] < 0) {
            count++;
        }
    }
    return count;
}

console.log(CountNegatives([3, -1, -5, 8, -2]));
