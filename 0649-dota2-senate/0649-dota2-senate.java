class Solution {
    public String predictPartyVictory(String senate) {
        Deque<Integer> rd=new ArrayDeque<>();
        Deque<Integer> dr=new ArrayDeque<>();
        int n=senate.length();

        for(int i=0;i<n;i++){
            if(senate.charAt(i)=='R'){
                rd.offer(i);
            }else{
                dr.offer(i);
            }
        }

        while(!rd.isEmpty() && !dr.isEmpty()){
            int r=rd.poll();
            int d=dr.poll();
            if(r<d){
                rd.offer(r+n);
            }else{
                dr.offer(d+n);
            }
        }
        if(!rd.isEmpty()){
            return "Radiant";
        }
        return "Dire";
        
    }
}