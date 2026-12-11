class Solution {
    public int mirrorDistance(int n) {
        int digit=0;
        long rev=0;
        int n1=n;
        while(n!=0){
            digit=n%10;
            rev=rev*10+digit;
            n/=10;
        }
        return (int) Math.abs(n1-rev);
    }
}