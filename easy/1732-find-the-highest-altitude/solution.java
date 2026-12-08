class Solution {
    public int largestAltitude(int[] gain) {
        int n=gain.length;
        int currsum=0;
        int maxx=0;
        for(int i=0;i<n;i++){
            currsum+=gain[i];
            maxx=Math.max(maxx,currsum);
        }
        return maxx;

    }
}