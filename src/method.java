class Solution {
    public int reverseBits(int n) {
        String s = Integer.toBinaryString(n);
        String m = "";
        while(s.length()<32){
                s="0"+s;
        }
        for(int i=31;i>=0;i--) {
                m+=s.charAt(i);
        }
            return Integer.parseInt(m,2);
    }
}