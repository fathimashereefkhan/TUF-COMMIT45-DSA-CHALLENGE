//BRUTE FORCE => Iterating through array + Counting  : TC = O(N^2)
class Solution {
    public int majorityElement(int[] nums) {
        int size = nums.length;
        for (int i=0; i<size; i++){
            int count = 0;
            for(int j=0; j<size; j++){
                if(nums[j] == nums[i]){
                    count++;
                }
            }

            if(count > size/2){
                return nums[i];
            }
        }
        return -1;
    }
}

//BETTER SOLUTION => Hshing -> HashMap  : TC = O(NlogN) + O(N)
class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        int size = nums.length/2;

        for(int num : nums){
            int frequency = map.getOrDefault(num,0)+1;
            map.put(num, frequency);

            if(frequency > size){
                return num;
            }
        }
        
        return -1;
    }
}



//OPTIMAL SOLUTION => Moore's Voting Algorithm  : TC = O(N) + O(N)-> Only if there is NO majority element
class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int el = nums[0];

        for(int i=0; i<nums.length; i++){
            if (count == 0){
                count = 1;
                el = nums[i];
            }

            else if(nums[i] == el){
                count++;
            }
            else{
                count--;
            }
  
        }
        
        int count1 = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] == el){
                count1 ++;
            }

            if(count1 > nums.length/2){
                return el;
            }
        }
        
        return -1;
    }
}
