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