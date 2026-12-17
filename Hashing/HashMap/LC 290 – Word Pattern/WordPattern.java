
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
 * LeetCode 290 - Word Pattern
 *
 * Problem:
 * Given a pattern and a string s, determine whether s follows
 * the same pattern.
 *
 * Input:
 * pattern = "abba"
 * s = "dog cat cat dog"
 *
 * Output:
 * true
 *
 * Explanation:
 * a -> dog
 * b -> cat
 * b -> cat
 * a -> dog
 *
 * Both mappings must be one-to-one.
 *
 * Edge Cases:
 * 1. Different number of words and characters.
 * 2. Same character mapping to different words.
 * 3. Different characters mapping to the same word.
 * 4. All characters and words are unique.
 * 5. All characters and words are repeated consistently.
 */


class WordPattern {


    // =====================================================
    // APPROACH 1: BRUTE FORCE
    // =====================================================

    /*
     * ALGORITHM:
     *
     * 1. Split the sentence into words.
     * 2. Check whether pattern length equals word count.
     * 3. Compare every pair of positions (i, j).
     * 4. Check whether pattern[i] and pattern[j] are equal.
     * 5. Check whether words[i] and words[j] are equal.
     * 6. Both comparisons must give the same result.
     * 7. If they differ, return false.
     * 8. Otherwise, return true.
     *
     * PSEUDOCODE:
     *
     * words = split(s)
     *
     * if pattern.length != words.length:
     *     return false
     *
     * for i from 0 to n-1:
     *     for j from i+1 to n-1:
     *         if (pattern[i] == pattern[j]) !=
     *            (words[i] == words[j]):
     *             return false
     *
     * return true
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(n) for the word array
     */

    public boolean wordPatternBrute(String pattern, String s) {

        String[] words = s.split(" ");

        if (words.length != pattern.length()) {
            return false;
        }

        for (int i = 0; i < pattern.length(); i++) {

            for (int j = i + 1; j < pattern.length(); j++) {

                boolean sameCharacter =
                    pattern.charAt(i) == pattern.charAt(j);

                boolean sameWord =
                    words[i].equals(words[j]);

                if (sameCharacter != sameWord) {
                    return false;
                }
            }
        }

        return true;
    }


    // =====================================================
    // APPROACH 2: YOUR ORIGINAL CODE
    // =====================================================

    /*
     * YOUR ORIGINAL IMPLEMENTATION
     *
     * This checks only:
     * Character -> Word
     *
     * Missing validation:
     * Word -> Character
     *
     * Therefore, this implementation is NOT fully correct.
     *
     * Example:
     * pattern = "abba"
     * s = "dog dog dog dog"
     *
     * Your code returns true.
     * Expected output is false.
     *
     * Time Complexity: O(n + m) average
     * Space Complexity: O(m + u)
     * n = pattern length
     * m = sentence length
     * u = number of distinct pattern characters
     */

    public boolean wordPatternYourCode(String pattern, String s) {

        String[] arr = s.split(" ");

        if (arr.length != pattern.length()) {
            return false;
        }

        Map<Character, String> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            char c1 = pattern.charAt(i);
            String s1 = arr[i];

            if (!(map.containsKey(c1))) {
                map.put(c1, s1);
            }

            else if (map.containsKey(c1) && !map.get(c1).equals(s1)) {
                return false;
            }
        }

        return true;
    }


    // =====================================================
    // APPROACH 3: TWO HASHMAPS (OPTIMAL)
    // =====================================================

    /*
     * ALGORITHM:
     *
     * 1. Split the sentence into words.
     * 2. Check whether word count equals pattern length.
     * 3. Create two HashMaps.
     *      Map 1: Character -> Word
     *      Map 2: Word -> Character
     * 4. Traverse the pattern and words together.
     * 5. If the character already exists, verify its word.
     * 6. If the word already exists, verify its character.
     * 7. If either mapping is inconsistent, return false.
     * 8. Otherwise, insert both mappings.
     * 9. Return true after the loop.
     *
     * PSEUDOCODE:
     *
     * words = split(s)
     *
     * if pattern.length != words.length:
     *     return false
     *
     * create charToWord map
     * create wordToChar map
     *
     * for i from 0 to pattern.length-1:
     *
     *     character = pattern[i]
     *     word = words[i]
     *
     *     if character exists in charToWord:
     *         if mapped word != current word:
     *             return false
     *
     *     if word exists in wordToChar:
     *         if mapped character != current character:
     *             return false
     *
     *     insert character -> word
     *     insert word -> character
     *
     * return true
     *
     * Time Complexity: O(n + m) average
     * Space Complexity: O(m + u)
     */

    public boolean wordPattern(String pattern, String s) {

        String[] arr = s.split(" ");

        if (arr.length != pattern.length()) {
            return false;
        }

        Map<Character, String> map1= new HashMap<>();
        Map<String, Character> map2 = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {

            char c1 = pattern.charAt(i);
            String s1 = arr[i];

            if (map1.containsKey(c1) &&
                !map1.get(c1).equals(s1)) {
                return false;
            }

            if (map2.containsKey(s1) &&
                map2.get(s1) != c1) {
                return false;
            }

            map1.put(c1, s1);
            map2.put(s1, c1);
        }

        return true;
    }


    // =====================================================
    // APPROACH 4: ONE HASHMAP + HASHSET (not so OPTIMAL)
    // =====================================================

    /*
     * ALGORITHM:
     *
     * 1. Split the sentence into words.
     * 2. Check the number of words and pattern characters.
     * 3. Create a Character -> Word HashMap.
     * 4. Create a HashSet to track already-used words.
     * 5. Traverse each character and its corresponding word.
     * 6. If the character already has a mapping, verify it.
     * 7. If the character is new, check whether the word
     *    has already been assigned to another character.
     * 8. If it has, return false.
     * 9. Otherwise, store the mapping and add the word.
     * 10. Return true.
     *
     * Time Complexity: O(n + m) average
     * Space Complexity: O(m + u)
     */

    public boolean wordPatternOneMap(String pattern, String s) {

        String[] words = s.split(" ");

        if (words.length != pattern.length()) {
            return false;
        }

        Map<Character, String> map = new HashMap<>();
        Set<String> usedWords = new HashSet<>();

        for (int i = 0; i < pattern.length(); i++) {

            char c1 = pattern.charAt(i);
            String word = words[i];

            if (map.containsKey(c1)) {

                if (!map.get(c1).equals(word)) {
                    return false;
                }

            } else {

                if (usedWords.contains(word)) {
                    return false;
                }

                map.put(c1, word);
                usedWords.add(word);
            }
        }

        return true;
    }
}
