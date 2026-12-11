class Solution:
    def heightChecker(self, heights: list[int]) -> int:

        expected = sorted(heights)

        count = 0

        for i in range(len(heights)):

            if heights[i] != expected[i]:
                count += 1
        
        return count

        # Algorithm 

        # 1. expected = sorted(heights)
        #      -> Original array ki sorted copy banayege.
        #      -> Original array change nahi hoga.

        # 2. count = 0
        #      -> Wrong position count karne k liye

        # 3. for i in range(len(heights))
        #      -> Har index par iterate karega.
        
        # 4. if height[i] != expected[i] 
        #      -> Actual aur expected position calculate karege..
        
        # 5. count += 1
        #    -> Agar dono different hai tho increase.

        # 6. return count
        #    -> Total misplaced students return.
    



        
        