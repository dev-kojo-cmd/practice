import java.util.*;

public class Structures {
    static void main() {

        System.out.println(firstUniqChar("leetcode"));


    }

    public static int firstUniqChar(String s) {
        // Step 1: Store frequency of each character
        Map<Character, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Find the first character with frequency 1
        for (int i = 0; i < s.length(); i++) {
            if (freqMap.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        // Step 3: If no unique character found
        return -1;
    }


}
