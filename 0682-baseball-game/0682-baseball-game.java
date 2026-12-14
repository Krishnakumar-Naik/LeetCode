class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> st=new ArrayDeque<>();
        for(String op:operations){
            if(op.equals("C")){
                st.pop();
            }
            else if(op.equals("D")){
                int a=st.peek()*2;
                st.push(a);
            }
            else if(op.equals("+")){
                int t1=st.pop();
                int sum=st.peek()+t1;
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