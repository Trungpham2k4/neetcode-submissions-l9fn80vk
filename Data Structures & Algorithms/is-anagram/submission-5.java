class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        HashMap<Character,Integer> mapS = new HashMap<>();
        HashMap<Character,Integer> mapT = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            if(mapS.containsKey(s.charAt(i))){
                mapS.put(s.charAt(i), mapS.get(s.charAt(i)) + 1);
            }else{
                mapS.put(s.charAt(i), 1);
            }
            if(mapT.containsKey(t.charAt(i))){
                mapT.put(t.charAt(i), mapT.get(t.charAt(i)) + 1);
            }else{
                mapT.put(t.charAt(i), 1);
            }
        }

        if (mapS.size() != mapT.size()) return false;

        for(Map.Entry<Character,Integer> entry : mapS.entrySet()){
            if(!mapT.containsKey(entry.getKey())){
                return false;
            }
            if(!entry.getValue().equals(mapT.get(entry.getKey()))){
                System.out.println(entry.getValue() + " " + mapT.get(entry.getKey()));
                return false;
            }
        }
        return true;
    }
}
