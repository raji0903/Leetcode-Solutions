class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer>result  = new ArrayList<>();
        if(s.length()<p.length()){
            return result;
        }
        int[] freq = new int [26];
            for(int i =0;i<p.length();i++){
                freq[p.charAt(i)- 'a']++;

            }
            int left =0;
            for(int right=0;right<s.length();right++){
                freq[s.charAt(right)- 'a']--;
                if(right - left + 1 >p.length()){
                    freq[s.charAt(left)- 'a']++;
                    left++;
                }
                if(right - left + 1 == p.length()){
                    boolean valid = true;
                    for(int i=0;i<26;i++){
                        if(freq[i] != 0){
                            valid = false;
                            break;
                        }
                    }
                    if(valid)result.add(left);

                }
           

        }
         return result;
        
    }
}