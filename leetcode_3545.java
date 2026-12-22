class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int freq[] = new int[26];
        // ab ham bas string me traverse karenge and pata lagayenge ki kitne new characters hai and unki frequencies kya kya hai. 
        for(int i =0;i<n;i++){
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }
        // ab hamne map ko bhar diya hai and now we have to find how many distinct characters we have. 
        List<Integer> list = new ArrayList<>();
        for(int f : freq){
            if(f>0){
                list.add(f);
            }
        }
        int distinct = list.size();
        if(distinct <= k) return 0;

        Collections.sort(list);
        int ans = 0;
        for(int i = 0; i< distinct-k;i++){
            ans = ans + list.get(i);
        }
        return ans;
    }
}