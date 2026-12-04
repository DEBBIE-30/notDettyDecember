let array = [1, 2, 3, 4, 5];

let left = 0;
let right = array.length - 1;

while (left < right) {
    let temporaryArray = array[left];
    array[left] = array[right];
    array[right] = temporaryArray;
    left++;
    right--;
}

console.log(array);
