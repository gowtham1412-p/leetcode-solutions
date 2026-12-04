class Solution {
    boolean isvowel(char ch){
        return ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U';
    }
    public String reverseVowels(String s) {
        int n=s.length();
        int left=0;
        int right=n-1;
        char ch[]=s.toCharArray();
        while(left<right){
            while(left<right&& !isvowel(ch[left])){
                left++;
            }
            while(left<right&& !isvowel(ch[right])){
             right--;
            }
            char temp=ch[left];
            ch[left]=ch[right];
            ch[right]=temp;
            left++;
            right--;
        }
        return new String(ch);
    }
}