import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(new File ("input.txt"));
        String input = "";
        try {
            input = scanner.nextLine();
        } catch (Exception e) {
            e.printStackTrace();
        }
        int sum = 0;
        int curr = 1;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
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