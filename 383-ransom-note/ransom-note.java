class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
       int n=ransomNote.length();
        int m=magazine.length();

        int[] freq=new int[26];

        for(char c:magazine.toCharArray()){
            freq[c-'a']++;
        }
        for(char c:ransomNote.toCharArray()){
            if(freq[c-'a']==0){
                return false;
            }
            freq[c-'a']--;
        }
        return true;
    }
}