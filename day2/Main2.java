import java.io.*;
import java.util.*;

public class Main2 {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(new File ("input.txt"));
        String input = "";
        try {
            input = scanner.nextLine();
        } catch (Exception e) {
            e.printStackTrace();
        }
        HashMap<Character, Integer> colorMap = new HashMap<>();
        for (int j = 0; j < input.length(); j++) {
            char c = input.charAt(j);
            if (!colorMap.containsKey(c)) {
                colorMap.put(c, 1);
            } else {
                colorMap.put(c, colorMap.get(c) + 1);
            }
        }
        String newS = "";
        for (int red = 0; red < colorMap.getOrDefault('r', 0); red++) {
            newS += "r";
        }
        for (int violet = 0; violet < colorMap.getOrDefault('v', 0); violet++) {
            newS += "v";
        }
        for (int blue = 0; blue < colorMap.getOrDefault('b', 0); blue++) {
            newS += "b";
        }
        for (int green = 0; green < colorMap.getOrDefault('g', 0); green++) {
            newS += "g";
        }
        for (int yellow = 0; yellow < colorMap.getOrDefault('y', 0); yellow++) {
            newS += "y";
        }
        for (int orange = 0; orange < colorMap.getOrDefault('o', 0); orange++) {
            newS += "o";
        }
        int sum = 0;
        int curr = 1;
        for (int i = 0; i < newS.length(); i++) {
            char c = newS.charAt(i);
            int var = 0;
            if (c == 'r') {
                var = 1;
            }
            if (c == 'o') {
                var = 2;
            }
            if (c == 'y') {
                var = 3;
            }
            if (c == 'g') {
                var = 4;
            }
            if (c == 'b') {
                var = 5;
            }
            if (c == 'v') {
                var = 6;
            }
            int diff = (var - curr);
            if (diff <= 0) {
                diff += 6;
            }
            sum += diff;
            curr = var;
        }
        System.out.println(sum);
    }
}