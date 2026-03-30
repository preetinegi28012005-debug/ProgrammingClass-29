import java.util.HashSet;
import java.util.Set;

class LongestUniqueSubstring {

    public static void main(String[] args) {

        String s = "Programming world";
        int max = 0;
        String maxword =  "";

        for(int i = 0; i < s.length(); i++) {
            String word = "";
            Set<Character> set = new HashSet<>();

            for(int j = i; j < s.length(); j++) {

                char c = s.charAt(j);
                if(set.contains(c)) {
                    break;
                }

                set.add(c);
                word = word + c;

                
            }
            
            if(word.length()>max){
                max=word.length();
                maxword=word;
            }
            
        }
        System.out.println(max); 
        System.out.println(maxword);
        
    }
}