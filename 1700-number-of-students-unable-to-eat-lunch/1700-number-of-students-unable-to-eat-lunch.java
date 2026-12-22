class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Deque<Integer> q=new ArrayDeque<>();
        for(int s:students){
            q.offer(s);
        }
        int c=0;
        int top=0;
        while(!q.isEmpty() && c!=q.size()){
            int first=q.poll();
            if(first==sandwiches[top]){
                top++;
                c=0;
            }else{
                q.offer(first);
                c++;
            }
        }
        return q.size();
    }
}