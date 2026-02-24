import java.io.*;
import java.util.*;

public class IC {
    static int LC = 0;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("input.asm"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("IC.txt"));

        String line;
        boolean startFound = false;

        while ((line = br.readLine()) != null) {
            String tokens[] = line.trim().split("\\s+");

            if (tokens[0].equalsIgnoreCase("START")) {
                LC = Integer.parseInt(tokens[1]);
                startFound = true;
                bw.write("(AD,01) (C," + LC + ")\n"); // START directive
                continue;
            }

            if (!startFound) continue;
            if (tokens[0].equalsIgnoreCase("END")) {
                bw.write("(AD,02)\n");
                break;
            }

            bw.write(LC + " : " + line + "\n");

            // Increment LC
            if (tokens.length > 1 && tokens[1].equalsIgnoreCase("DS")) {
                LC += Integer.parseInt(tokens[2]);
            } else if (tokens.length > 1 && tokens[1].equalsIgnoreCase("DC")) {
                LC++;
            } else {
                LC++;
            }
        }

        br.close();
        bw.close();
        System.out.println("Intermediate Code written to IC.txt");
    }
}
