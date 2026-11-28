class Solution {
    public boolean canAliceWin(int n) {
       int remove=10;
       boolean aliceturn=true;
       while(n>=remove){
        n=n-remove;
        remove--;
        aliceturn = !aliceturn;
       }
       return !aliceturn;
    
    }
}