
class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        // Intution 

        // Brute Force Approach 
        // Sabse pahele Hamine do numbers
        // Find kane hai jinka sum target k equal ho 

        // Tho ham har element ko baaki elements k 
        // sath check karge.
        

        // Algorithm 

        // 1. Array k har element ko traverse karo.
        // 2. Ek nested loop chalao using j = i+1.
        // 3. Calculate karo sum = num[i] + num[j]
        // 4. Agar sum target k equal hai tho return {i,j}
        // 5. Agar koi pair nahi milta hai ,tho empty return karo
        

        

         int n = nums.length;

         for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++) {

                int sum = nums[i] + nums[j];

                if(sum == target) {
                    return new int[]{i,j};
                }
            }
         } 


         return  new int[]{};




    }
}
