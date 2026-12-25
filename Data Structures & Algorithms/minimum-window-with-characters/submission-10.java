class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()) return "";
        HashMap<Character,Integer> tableS = new HashMap<>();
        HashMap<Character,Integer> tableT = new HashMap<>();
        for(int i = 0; i < t.length(); i++){
            if(tableT.containsKey(t.charAt(i))){
                tableT.put(t.charAt(i), tableT.get(t.charAt(i)) + 1);
            }else{
                tableT.put(t.charAt(i), 1);
            }
        }
        String res = null;
        int left = 0;
        for(int right = 0; right < s.length(); right++){
            if(tableS.containsKey(s.charAt(right))){
                tableS.put(s.charAt(right), tableS.get(s.charAt(right)) + 1);
            }else{
                tableS.put(s.charAt(right), 1);
            }
            while (cover(tableS, tableT)){
                if(res == null || res.length() > right - left + 1){
                    res = s.substring(left, right + 1);
                }
                tableS.put(s.charAt(left), tableS.get(s.charAt(left)) - 1);
                if(tableS.get(s.charAt(left)) == 0){
                    tableS.remove(s.charAt(left));
                }
                left++;
                
            }
        }
        return res == null ? "" : res;
    }

    private boolean cover(HashMap<Character,Integer> s,
        HashMap<Character,Integer> t){
        for(Map.Entry<Character,Integer> entry : t.entrySet()){
            if(s.containsKey(entry.getKey())){
                if(s.get(entry.getKey()) < entry.getValue()){
                    return false;
                }
            }else{
                return false;
            }
        }
        return true;
    }
}
