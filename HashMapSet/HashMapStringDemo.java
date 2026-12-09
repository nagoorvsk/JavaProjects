package HashMapSet;

import java.util.HashMap;
import java.util.Map;

public class HashMapStringDemo {

    public static void main(String[] args) {

        String str = "I am the best. I can do anything";
        Map<Character, Integer> freqMap = new HashMap<>();

        // Let's create a HashMap with frequence of each letter from the above string.
        // First convert String to Char Array.
        char[] charArray = str.toCharArray();

        // We have Character array. Let's traverse through array...
        // If it is already there update the frequency. Otherwise just add it...

        for (char ch : charArray) {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }
        
        System.out.println(freqMap);
    }
}
