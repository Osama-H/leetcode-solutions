import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class App {
  public static void main(String[] args) throws Exception {

  }

  // leetcode-solutions
  // 2273. Find Resultant Array After Removing Anagrams
  public List<String> removeAnagrams(String[] words) {

    List<String> res = new ArrayList<>();
    res.add(words[0]);

    for (int i = 1; i < words.length; i++) {

      String last = res.get(res.size() - 1);

      if (!isAnagram(last, words[i])) {
        res.add(words[i]);
      }

    }
    return res;

  }

  public static boolean isAnagram(String s1, String s2) {

    if (s1.length() != s2.length()) {
      return false;
    }

    char[] firstString = s1.toCharArray();
    char[] secondString = s2.toCharArray();

    Arrays.sort(firstString);
    Arrays.sort(secondString);

    String sortedFirstString = Arrays.toString(firstString);
    String sortedSecondString = Arrays.toString(secondString);

    return sortedFirstString.equals(sortedSecondString);

  }

}
