class Solution {
    public int maxProduct(int n) {
        
        int max1=0;
        int max2=0;

        while(n > 0)
        {
            int unit = n % 10;
            n = n / 10;
            if(unit > max1)
            {
                max2 = max1;
                max1 = unit;
            }
            else if( unit > max2 && unit <= max1)
            max2 = unit;
        }

        return max1*max2;
    }
}