package lab5part3;

import java.util.HashMap;
import java.util.HashSet;

public class WordGroup {

  protected String words;

  public WordGroup(String words) {
    this.words = words.toLowerCase();
  }

  public String[] getWordArray() {
    return words.split(" ");
  }

  public HashSet<String> getWordSet(WordGroup wordGroup){
    HashSet<String> wordSet = new HashSet<String>();

    String[] classWords = this.getWordArray();
    String[] argsWords = wordGroup.getWordArray();

    for (int i = 0; i < classWords.length; i++){
      wordSet.add(classWords[i]);
    }

    for (int i = 0; i < argsWords.length; i++){
      wordSet.add(argsWords[i]);
    }

    return wordSet;
  }

  public HashMap<String, Integer> getWordCounts(){
    HashMap<String, Integer> map = new HashMap<String, Integer>();
    String[] words = getWordArray();

    for (int i = 0; i < words.length; i++){

      if (map.containsKey(words[i])){
        map.put(words[i], map.get(words[i]) + 1);
      }else{
        map.put(words[i], 1);
      }
    }

    return map;
  }


}
