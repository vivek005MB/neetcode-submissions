class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        // return method1(s,t);
        return method2(s,t);
        // return method3(s,t);

    }

    public boolean method1(String s,String t){
        char[] chrArray1 = s.toCharArray();
        Arrays.sort(chrArray1);
        char[] chrArray2 = t.toCharArray();
        Arrays.sort(chrArray2);
        return Arrays.equals(chrArray1, chrArray2);
    }

    public boolean method2(String s,String t){
        Map<String, Integer> freqMap1 = new HashMap<>();
        Map<String, Integer> freqMap2 = new HashMap<>();
        for(int i = 0; i<s.length(); i++){
            String currChar1 = String.valueOf(s.charAt(i));
            String currChar2 = String.valueOf(t.charAt(i));
            int currFreq1 = freqMap1.getOrDefault(currChar1, 0);
            freqMap1.put(currChar1, currFreq1 + 1);

            int currFreq2 = freqMap2.getOrDefault(currChar2, 0);
            freqMap2.put(currChar2, currFreq2 + 1);
        }

        for(Map.Entry<String, Integer> entry: freqMap1.entrySet()){
            if(!Objects.equals(freqMap2.get(entry.getKey()), entry.getValue()))return false;
        }
        return true;
    };

}