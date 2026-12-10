class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer, Integer> frequencies = new HashMap<>();

       for (int value : nums) {

            int updatedFrequency = frequencies.getOrDefault(value, 0) + 1;
            frequencies.put(value, updatedFrequency);

            if (updatedFrequency > nums.length/2) {
                return value;
            }
        }
        
        return -1;
    }
}