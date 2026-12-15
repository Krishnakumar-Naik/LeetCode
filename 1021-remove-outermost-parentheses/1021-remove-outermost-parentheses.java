class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder sb=new StringBuilder();
        int cp=0;
        for(char c:s.toCharArray()){
            if(c=='('){
                if(cp>0){
                    sb.append(c);
                }
                cp++;
            }else{
                cp--;
                if(cp>0){
                    sb.append(c);
                }
            }
        }
        return sb.toString();
    }
}