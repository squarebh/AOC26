import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws IOException {
        try {
            Scanner scanner = new Scanner(new File("input.txt"));
            int nextInt = 0;
            HashMap<Integer, Integer> map = new HashMap<>();
            while (scanner.hasNextLine()) {
                nextInt = scanner.nextInt();
                map.put(nextInt, map.getOrDefault(nextInt, 0) + 1);
            }
            ArrayList<Integer> sortedValues = map.values().stream().sorted().collect(Collectors.toCollection(ArrayList::new));
            int max1 = 0;
            int max2 = 0;
            int max3 = 0;
            int count = 1;
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (count == 1) {
                    if (entry.getValue() == sortedValues.get(sortedValues.size() - count)) {
                        max1 = entry.getKey();
                        count++;
                    }
                } 
            }
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (count == 2) {
                    if (entry.getValue() == sortedValues.get(sortedValues.size() - count) && max1 != entry.getKey()) {
                        max2 = entry.getKey();
                        count++;
                    }
                } 
            }
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (count == 3) {
                    if (entry.getValue() == sortedValues.get(sortedValues.size() - count) && max1 != entry.getKey() && max2 != entry.getKey()) {
                        max3 = entry.getKey();
                    }
                }
            }
            System.out.println(max1 * max2 * max3);
            scanner.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}