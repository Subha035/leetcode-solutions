class Solution {
    public int majorityElement(int[] nums) {
     int candidate = 0;
     int balance = 0;

     for(int values : nums){
        if(balance == 0){
            candidate = values;
        }

        if(candidate == values){
            balance++;
        } else {
            balance--;
        }
     } 
     return candidate; 
    }
}