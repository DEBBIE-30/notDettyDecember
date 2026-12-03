function secondLargest(array) {
    let largest = array[0];
    for (let index = 1; index < array.length; index++) {
        if (array[index] > largest) {
            largest = array[index];
        }
    }

    let second = -Infinity;
    for (let indexx = 0; indexx < array.length; indexx++) {
        if (array[indexx] !== largest && array[indexx] > second) {
            second = array[indexx];
        }
    }
    return second;
}

console.log(secondLargest([4, 9, 2, 7])); 
