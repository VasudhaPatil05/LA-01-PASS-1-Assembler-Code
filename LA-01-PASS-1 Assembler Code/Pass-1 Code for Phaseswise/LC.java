import java.io.*;
import java.util.*;

public class LC {
    static int LC = 0;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("input.asm"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("LC.txt"));

        String line;
        boolean startFound = false;

        while ((line = br.readLine()) != null) {
            String tokens[] = line.trim().split("\\s+");

            if (tokens[0].equalsIgnoreCase("START")) {
                LC = Integer.parseInt(tokens[1]);
                bw.write("LC initialized to: " + LC + "\n");
                startFound = true;
                continue;
            }

            if (!startFound) continue;

            bw.write(String.format("%-25s -> LC=%d\n", line, LC));

            // Update LC based on directives
            if (tokens[0].equalsIgnoreCase("DS")) {
                LC += Integer.parseInt(tokens[1]);
            } else if (tokens[0].equalsIgnoreCase("DC")) {
                LC += 1;
            } else if (tokens[0].equalsIgnoreCase("END")) {
                break;
            } else {
                LC++;
            }
        }

        br.close();
        bw.close();
        System.out.println("LC values written to LC.txt");
    }
}
