class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Deque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<tickets.length;i++){
            q.offer(i);
        }
        int c=0;
        while(!q.isEmpty() && tickets[k]!=0){
            if(tickets[q.peek()]==0){
                q.poll();
            }else{
                int index=q.poll();
                tickets[index]-=1;
                q.offer(index);
                c++;
            }
        }
        return c;
    }
}