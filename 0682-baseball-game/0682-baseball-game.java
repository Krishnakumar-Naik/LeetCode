class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();
        for(String op:operations){
            if(op.equals("C")){
                st.pop();
            }
            else if(op.equals("D")){
                int a=st.pop();
                st.push(a);
                st.push(a*2);
            }
            else if(op.equals("+")){
                int t1=st.pop();
                int t2=st.pop();
                int sum=t2+t1;
                st.push(t2);
                st.push(t1);
                st.push(sum);
            }else{
                st.push(Integer.parseInt(op));
            }
        }
        int s=0;
        for(int i:st){
            s+=i;
        }
        return s;
    }
}