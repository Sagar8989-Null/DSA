class Solution {

    private int CtoN(char chr){
        return chr - 'a' + 1;
    }

    private char NtoC(int num){
        return (char) ('a' + num - 1); 
    }

    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder(s);

        for (int i = 1; i < s.length(); i+=2){

            int N = CtoN(s.charAt(i-1)) + (int) s.charAt(i) - '0';
            char C = NtoC(N);
            sb.setCharAt(i,C);

        }

        s = sb.toString();

        return s;

    }

}