import java.io.*;
import java.util.HashMap;

public class FileIOAssignment {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        try {
            BufferedReader br = new BufferedReader(
                new FileReader("input.txt"));

            String line;

            while ((line = br.readLine()) != null) {
                String[] words = line.toLowerCase().split("\\W+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        map.put(word, map.getOrDefault(word, 0) + 1);
                    }
                }
            }

            br.close();

            BufferedWriter bw = new BufferedWriter(
                new FileWriter("output.txt"));

            for (String word : map.keySet()) {
                bw.write(word + " : " + map.get(word));
                bw.newLine();
            }

            bw.close();

            System.out.println("Word frequency counted successfully.");
            System.out.println("Check output.txt");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}