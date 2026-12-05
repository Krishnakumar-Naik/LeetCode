class Solution {
    public char repeatedCharacter(String s) {
        char ans=s.charAt(0);
        int l=Integer.MAX_VALUE;
        for(int i=0;i<s.length();i++){
            for(int j=0;j<i;j++){
                if(s.charAt(i)==s.charAt(j)){
                    return s.charAt(j);
                }
            }
        }
        return ans;
    }
}