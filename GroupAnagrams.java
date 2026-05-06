// Solution: Group by frequency signature for a–z. Count each letter into a 26-slot array,
// use Arrays.toString(count) as the HashMap key so anagrams share the same key.
// Time ~ O(n * k), space ~ O(n * k) for n strings of max length k.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class GroupAnagrams {

  /**
   * Groups strings that are anagrams of each other. Assumes lowercase English letters
   * (typical LeetCode constraint).
   */
  public List<List<String>> groupAnagrams(String[] strs) {
    Map<String, List<String>> map = new HashMap<>();
    for (String s : strs) {
      int[] cnt = new int[26];
      for (int i = 0; i < s.length(); i++) {
        cnt[s.charAt(i) - 'a']++;
      }
      String key = Arrays.toString(cnt);
      map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
    }
    return new ArrayList<>(map.values());
  }

  public static void main(String[] args) {
    GroupAnagrams sol = new GroupAnagrams();

    String[] sample = {"eat", "tea", "tan", "ate", "nat", "bat"};
    printRun(sol, sample);

    String[] edge = {"", "a", "", "b"};
    printRun(sol, edge);

    String[] singleton = {"hello"};
    printRun(sol, singleton);
  }

  private static void printRun(GroupAnagrams sol, String[] strs) {
    System.out.println("Input:  " + Arrays.toString(strs));
    List<List<String>> groups = sol.groupAnagrams(strs);
    System.out.println("Groups: " + groups);
    System.out.println();
  }
}
