class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        return method1(strs);
    }

    public List<List<String>> method1(String[] strs){
        List<List<String>> answer = new ArrayList<>();
        Map<String, List<String>> lookUp = new HashMap<>();
        
        for(int i =0; i<strs.length; i++){
            String key = sortString(strs[i]);
            lookUp.computeIfAbsent(key, k -> new ArrayList<>()).add(strs[i]);
        }

        for(List<String> insideArray: lookUp.values()){
            answer.add(insideArray);
        }
        return answer;
    }
    private String sortString(String str){ //O(klogk)
        char[] charArray = str.toCharArray();
        Arrays.sort(charArray);
        return new String(charArray);
    }
}