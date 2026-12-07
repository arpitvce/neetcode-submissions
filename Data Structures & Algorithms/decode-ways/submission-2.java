class Solution {
   public int possible(String s, int i, String sb,HashSet<String> mpp,HashMap<String,Integer> map) {
    if (i == s.length()) {
        return sb.isEmpty() ? 1 : 0;
    }
    if(map.containsKey(sb+'#'+i)){
        return map.get(sb+'#'+i);
    }
    int ans = 0;
    String next = sb + s.charAt(i);
    if (mpp.contains(next)) {
        ans += possible(s, i + 1, next, mpp,map);
        ans += possible(s, i + 1, "", mpp,map);
    }
    map.put(sb+'#'+i,ans);
    return ans;
}
    public int numDecodings(String s) {
        HashSet<String> mpp=new HashSet<>();
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<26;i++){
            mpp.add(String.valueOf(i+1));
        }
        return possible(s,0,"",mpp,map);
    }
}
