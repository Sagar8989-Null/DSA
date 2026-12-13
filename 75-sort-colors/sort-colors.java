class Solution {
    public void sortColors(int[] nums) {
        
        int zero = 0; 
        int one = 0; 
        int two = 0; 

        for(int i = 0; i < nums.length; i++ ){
            if(nums[i] == 0){
                zero += 1;
            }
            if(nums[i] == 1){
                one += 1;
             }
            if(nums[i] == 2){
                two += 1;
            }
        }

        int index = 0; 

        for( int i = 0 ; i < zero; i++){
            nums[index] = 0;
            index++;
        }

        for( int i = 0 ; i < one; i++){
            nums[index] = 1;
            index++; 
        }

        for( int i = 0  ; i < two; i++){
            nums[index] = 2;
            index++;
        }
        
    }
}