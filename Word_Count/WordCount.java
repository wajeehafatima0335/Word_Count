package Word_Count;

import java.util.HashMap;
import java.util.Scanner;

public class WordCount {
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter words separated by spaces ");
        String input = scanner.nextLine();

        String[] words = input.split("\\s+");
        HashMap<String, Integer> wordCount = new HashMap<>();

        for(String word : words){
            if(wordCount.containsKey(word)) {
                wordCount.put(word, wordCount.get(word) + 1);
            }
            else {
                wordCount.put(word,1);
            }
        }
        System.out.println("Words Count:");
        for(String word : wordCount.keySet()){
            System.out.println(word + "; " + wordCount.get(word));
        }
        scanner.close();
    }


}
