const array = [1,6,7,3,4,8];
let givenValue = 5;
let found = false;

for(let index =0; index <array.length; index++){
	if(array[index] ==givenValue){
	console.log("Your given value was at index %d ",index);
	found = true;
	}
}
if(!found){
console.log("-1");
}
