class Solution {
    public int majorityElement(int[] nums) {

        Set<Integer> sack = new HashSet<>();

        for(int num : nums){
            sack.add(num);
        } 

        for (int item : sack){
            int count = 0;

            for (int num : nums){
                if (item == num){
                    count++;
                }
            }
            if( count > nums.length/2){
                return item;
            }
        }
        
        return -1;
    }
}