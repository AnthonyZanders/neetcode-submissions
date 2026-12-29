class Solution {
    public boolean isAnagram(String s, String t) {

        //If the lengths of the s & t aren't the same.
        if (s.length() != t.length()){
            return false; 
        }

        //Array with 26, exact number of letters in the alpahebt. 
        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++){
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int val: count){
            if (val != 0){
                return false;
            }
        }
        return true;

    }
}
