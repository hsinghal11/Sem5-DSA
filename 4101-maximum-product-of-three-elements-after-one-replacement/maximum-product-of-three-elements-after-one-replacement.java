class Solution {
    static final long mul = 1_000_00; 
    public long maxProduct(int[] nums) {
        int a = 0, b = 0, c = 0;
        for(int i: nums){
            i = Math.abs(i);
            if(i > a){
                c = b;
                b = a;
                a = Math.abs(i);
            }else if(i > b){
                c = b;
                b = Math.abs(i);
            }else{
                c = Math.abs(i);
            }
        }
        if ( a + b  == 0 || b + c == 0 || c +a == 0) return 0;
        return mul*a*b;
    }
}