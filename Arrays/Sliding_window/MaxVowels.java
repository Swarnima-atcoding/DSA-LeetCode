package Arrays.Sliding_window;

public class MaxVowels {
    public int maxVowels(String s, int k) {
        int vowels = 0;
        s = s.toLowerCase();

        for(int i = 0; i < k; i++){
            if(s.charAt(i) == 'a' || s.charAt(i) == 'e' ||s.charAt(i) == 'i' ||s.charAt(i) == 'o' ||s.charAt(i) == 'u'){
                vowels++;
            }
        }

        int maxVowels = vowels;

        for(int i = k; i < s.length(); i++){
            char outgoing = s.charAt(i-k);  
               if(outgoing == 'a' || outgoing == 'e' || outgoing == 'i' || outgoing == 'o' || outgoing == 'u'){
                vowels--;
               }
            char incoming = s.charAt(i);
            if(incoming == 'a' || incoming == 'e' || incoming == 'i' || incoming == 'o' || incoming == 'u'){
                vowels++;
            }
            maxVowels = Math.max(maxVowels, vowels);

        }
    return maxVowels; 
    }
    public class Main{
        public static void main(String[] args) {
            MaxVowels maxVowels = new MaxVowels();
            String s = "abciiidef";
            int k = 3;
            int result = maxVowels.maxVowels(s, k);
            System.out.println("Maximum Vowels: " + result);
        }
    }
} 