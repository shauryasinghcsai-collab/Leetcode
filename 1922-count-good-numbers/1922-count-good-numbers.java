class Solution {
    private static final long MOD=1_000_000_007L;
    public int countGoodNumbers(long n) {
        long evenposition=(n+1)/2;
        long oddposition=n/2;
        
        long evenways=power(5,evenposition);
        long oddways=power(4,oddposition);

        return (int) (evenways*oddways%MOD);
    }
        private long power(long base, long exponent){
            long result=1;
            base%=MOD;
            while(exponent>0){
                if((exponent&1)==1){
                    result=result*base%MOD;
                }
                base=base*base%MOD;
                exponent>>=1;
            }
            return result;
        }
    
}