class Pair implements Comparable<Pair>{
    char ch;
    int val;
    public Pair(char ch, int val){
        this.ch = ch;
        this.val = val;
    }
    public int compareTo(Pair p){
        return p.val - this.val;
    }
}
class Solution {
    public String frequencySort(String s) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        HashMap<Character, Integer> map = new HashMap<>();
        int n = s.length();
        for(int i =0; i<n; i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
        }
        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            char ch = entry.getKey();
            int v = entry.getValue();
            pq.add(new Pair(ch, v));
        }
        String ans = "";
        while(pq.size()>0){
            Pair p = pq.remove();
            for(int i =0; i<p.val; i++){
                ans+=p.ch;
            }
        }
        return ans;
    }
}