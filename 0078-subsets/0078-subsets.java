class Solution {
    List<List<Integer>>result = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        // Algorithm 

        // 1. Start from index 0 
        // 2. At each index:
        //    -> Include the element
        //    -> Exclude the element 
        // 3. When index reaches n:
        //    -> Store the current subset
        // 4. Backtrack after inclusion 


       



        // Psuedo Code 
        
        // function backtrack(index,currentSubset):
        //     if index == n:
        //        add copy of currentSubset to answer
        //        return 
        //     //  include element
        //     currentSubset.add(nums[index])
        //     backtrack(index + 1, currentSubset)

        //     // backtrack
        //     currentSubset.removeLast()

        //     // exclude element
        //     backtrack(index + 1, currentSubset)


             backtrack(0,nums,new ArrayList<>());
             return result;


    }

    private void backtrack(int index, int[] nums, List<Integer>temp) {
        if(index == nums.length) {
            result.add(new ArrayList<>(temp));
            return;
        }

        // include
        temp.add(nums[index]);
        backtrack(index + 1, nums, temp);

        // backtrack
        temp.remove(temp.size() - 1);

        // exclude
        backtrack(index + 1, nums, temp);
    }



}