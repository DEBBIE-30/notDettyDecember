
let text = "I love programming";
let words = text.split(" ");

let count = 0;
for (int index = 0; index < words.length; index++) {
    if (words[index].length() > 5) {
        count++;
    }
}
console.log("Words longer than 5 letters: " + count);
