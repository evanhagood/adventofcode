import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class day1 {

    /**
     * Question 1 TLDR:
     * take the large input, get the three most common numbers,
     * multiply them together, return the number.
     * @param args
     */
    public static void main(String[] args) throws IOException {
        if(args.length != 1) {
            System.err.println("Usage: java day1 <filePath>");
            return;
        }

        // Step 1: Load the input file
        Path filePath = Path.of(args[0]);
        List<String> list = Files.readAllLines(filePath);

        // Step 2: Organize the data, key: input number, value: # of occurances.
        HashMap<Integer, Integer> map = new HashMap<>();
        for(String line : list) {
            int i = Integer.parseInt(line.strip());
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        // Step 3: Sort the map by the number of occurances. (get the top 3 most occurances)
        List<Map.Entry<Integer, Integer>> sorted = new ArrayList<>(map.entrySet());
        sorted.sort( (first, second) -> {
            // sorting in descending order (see: top 3 LARGEST occurances)
            return Integer.compare(second.getValue(), first.getValue());
        });

        // Step 4: Get the Product of the top 3 numbers.
        int product = 1;
        for(int i = 0; i < 3; i++) {
            product *= sorted.get(i).getKey();
        }

        System.out.println("Part 1 Answer: " + product);

        // PART 2:
        // the same thing, just finding the three LEAST often occurances.
        // the list is sorted in descending order, so we need the last three elements:
        product = 1;
        int n = sorted.size();
        for(int i = n - 3; i < n; i++) {
            product *= sorted.get(i).getKey();
        }
        System.out.println("Part 2 Answer: " + product);
    }
}