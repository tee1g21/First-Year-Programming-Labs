package lab5part3;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Main {

  public static void main(String[] args) {
    WordGroup group1 =
        new WordGroup(
            "You can discover more about a person in an hour of play than in a year of conversation");
    WordGroup group2 = new WordGroup("When you play play hard when you work dont play at all");

    String[] wordArray1 = group1.getWordArray();
    String[] wordArray2 = group2.getWordArray();

    for (int i = 0; i < wordArray1.length; i++) {
      System.out.println(wordArray1[i]);
    }

    System.out.println("==========");

    for (int i = 0; i < wordArray2.length; i++) {
      System.out.println(wordArray2[i]);
    }

    System.out.println("=====Part 2=====");

    HashSet<String> hashSet = group1.getWordSet(group2);

    for (String word : hashSet) {
      System.out.println(word);
    }

    System.out.println("=====Part 3=====");

    HashMap<String, Integer> map1 = group1.getWordCounts();
    HashMap<String, Integer> map2 = group2.getWordCounts();

    Set<String> set1 = map1.keySet();
    Set<String> set2 = map2.keySet();

    for (String key : set1) {
      System.out.println(key + ": " + map1.get(key));
    }

    System.out.println("==========");

    for (String key : set2) {
      System.out.println(key + ": " + map2.get(key));
    }

    System.out.println("==========");

    for (String word : hashSet) {
      int repeats = 0;
      for (String key : set1) {
        if (key.equals(word)) {
          repeats += map1.get(key);
        }
      }
      for (String key : set2) {
        if (key.equals(word)) {
          repeats += map2.get(key);
        }
      }

      System.out.println(word + ": " + repeats);
    }
  }
}
