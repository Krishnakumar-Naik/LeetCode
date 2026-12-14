class Solution {
    public int calPoints(String[] operations) {
        ArrayList<Integer> st=new ArrayList<>();
        for(String op:operations){
            if(op.equals("C")){
                st.remove(st.get(st.size()-1));
            }else if(op.equals("D")){
                st.add((st.get(st.size()-1))*2);
            }else if(op.equals("+")){
                st.add((st.get(st.size()-1))+(st.get(st.size()-2)));
            }else{
                st.add(Integer.parseInt(op));
            }
        }
        int s=0;
        for(int i:st){
            s+=i;
        }
        return s;
    }
}