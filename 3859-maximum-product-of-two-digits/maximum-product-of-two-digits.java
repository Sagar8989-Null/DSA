class Solution {
    public int maxProduct(int n) {
        
        String s = Integer.toString(n);
        char array[] = s.toCharArray();

        int Product = 1;

        Arrays.sort(array);

        Product = Character.getNumericValue(array[array.length-2]) * Character.getNumericValue(array[array.length-1]);

        return Product;

    }
}