class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(s);
        Arrays.sort(g);
        int c=0;int k=0;
        int i=0;
        while(k<g.length && i<s.length){
            if(s[i]>=g[k]){
                c++;
                k++;
            }
            i++;
        }
        return c;
    }
}