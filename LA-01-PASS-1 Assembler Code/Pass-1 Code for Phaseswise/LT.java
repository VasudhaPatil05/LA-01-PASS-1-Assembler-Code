import java.io.*;
import java.util.*;

public class LT {
    static int LC = 0;
    static ArrayList<String> LITTAB = new ArrayList<>();
    static ArrayList<Integer> LITADDR = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("input.asm"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("LITTAB.txt"));

        String line;
        boolean startFound = false;

        while ((line = br.readLine()) != null) {
            String tokens[] = line.trim().split("\\s+");

            if (tokens[0].equalsIgnoreCase("START")) {
                LC = Integer.parseInt(tokens[1]);
                startFound = true;
                continue;
            }

            if (!startFound) continue;
            if (tokens[0].equalsIgnoreCase("END")) break;

            for (String tok : tokens) {
                if (tok.startsWith("='")) {
                    if (!LITTAB.contains(tok)) {
                        LITTAB.add(tok);
                        LITADDR.add(LC); // assign LC
                    }
                }
            }

            // Update LC
            if (tokens.length > 1 && tokens[1].equalsIgnoreCase("DS")) {
                LC += Integer.parseInt(tokens[2]);
            } else if (tokens.length > 1 && tokens[1].equalsIgnoreCase("DC")) {
                LC++;
            } else {
                LC++;
            }
        }

        // Write literal table
        bw.write("INDEX\tLITERAL\tADDRESS\n");
        for (int i = 0; i < LITTAB.size(); i++) {
            bw.write(i+1 + "\t" + LITTAB.get(i) + "\t" + LITADDR.get(i) + "\n");
        }

        br.close();
        bw.close();
        System.out.println("LITTAB generated in LITTAB.txt");
    }
}
