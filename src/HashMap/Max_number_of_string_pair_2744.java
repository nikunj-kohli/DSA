package HashMap;

import java.util.HashSet;

public class Max_number_of_string_pair_2744 {
    public int maximumNumberOfStringPairs(String[] words) {
        HashSet<String> set = new HashSet<>();
        int count = 0;
        for(int i = 0; i<words.length; i++){
            String rev = reverse(words[i]);
            if(set.contains(rev)){
                count++;
            }
            else{
                set.add(words[i]);
            }
        }
        return count;
    }

    public String reverse(String words){
        StringBuilder str = new StringBuilder(words);
        str.reverse();
        return str.toString();
    }
}
