class Solution {
    boolean isvowel(char ch){
        return ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u';
    }
    public int maxVowels(String s, int k) {
        int n=s.length();
        int count=0;
        int l=0;
        int max=0;
        for(int r=0;r<n;r++){
            if(isvowel(s.charAt(r)))
              count++;
            if(r-l+1==k){
                max=Math.max(max,count);
                if(isvowel(s.charAt(l)))
                  count--;
                  l++;  

            }
        }
        return max;
    }
}