package lab5part2;

import java.util.HashSet;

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

    for (int i = 0; i < wordArray2.length; i++) {
      System.out.println(wordArray2[i]);
    }

    HashSet<String> hashSet = group1.getWordSet(group2);

    for (String word : hashSet) {
        System.out.println(word);
    }

  }
}
