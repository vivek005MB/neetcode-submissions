class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // return method1(strs);
        return method2(strs);
    }

    public List<List<String>> method1(String[] strs){ //o(nklog(k))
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
    public List<List<String>> method2(String[] strs){ //o(nk)
        List<List<String>> answer = new ArrayList<>();
        Map<String, List<String>> lookUp = new HashMap<>();
        
        for(int i =0; i<strs.length; i++){
            String key = altSort(strs[i]);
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

    private String altSort(String str){
        int[] fixedCharArray = new int[26];
        for(char ch: str.toCharArray()){
            fixedCharArray[ch - 'a']++;
        }
        return Arrays.toString(fixedCharArray);
    }
}