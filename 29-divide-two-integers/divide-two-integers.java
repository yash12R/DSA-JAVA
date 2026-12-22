class Solution {
    public int divide(int dividend, int divisor) {
        
        if(dividend==divisor)
        return 1;

        boolean sign=true;

        if(dividend>=0 && divisor<0)
        sign=false;

        else if(dividend<0 && divisor>0)
        sign= false;

         // Convert to long to avoid overflow
            long n=Math.abs((long) dividend);
            long d=Math.abs((long) divisor);

            long quotient=0;

            while(n >= d){
                int cnt=0;


                 // Find the largest possible power of 2
                 while(n >=(d << (cnt+1))){
                    cnt++;
                 }

                 quotient += (1L << cnt);
                 n -= (d <<cnt);
            }
             // Handle integer overflow
             if(quotient==(1L << 31) && sign)
             return Integer.MAX_VALUE;

               if(quotient==(1L << 31) && !sign)
             return Integer.MIN_VALUE;


             return (int) (sign ? quotient : -quotient);

    }
    // Time Complexity: O(log² N), where N is the absolute value of the dividend.
    // Space Complexity: O(1), as no extra data structure is used.
}