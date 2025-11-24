import java.util.HashMap;
import java.util.Map;

public class LongestSubstring {
// Given a string s, find the length of the longest substring without duplicate characters.
    public static int longestSubArray (String s) {
        int best = 0;
        int left = 0;

        Map<Character, Integer>seen = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            if (seen.containsKey(c)) {
                left = Math.max(left, seen.get(c)) + 1;
            }
            seen.put(c, right);
        }
}

// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//         int left = 0; substring starts
//         int best = 0; best so far

//         Map<Character, Integer> seen = new HashMap(); Stores the last index where each character was seen.

//         for (int right = 0; right < s.length(); right++) { expands window on char at a time
//             char c = s.charAt(right); The current character we are examining.

//             if (seen.containsKey(c)) { If we’ve seen this character before, that means a duplicate exists.
//                 left = Math.max(left, seen.get(c)) + 1; we need the substring to start one position AFTER the old index
//so the duplicate is removed.
//             }
//             seen.put(c, right);
//             best = Math.max(best, right - left + 1); Compare it to the best seen so far and keep the maximum.
//         }
//         return best;
//     }

// }