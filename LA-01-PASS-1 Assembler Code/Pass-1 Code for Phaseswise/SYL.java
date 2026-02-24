import java.io.*;
import java.util.*;

public class SYL {
    static int LC = 0;
    static LinkedHashMap<String, Integer> SYMTAB = new LinkedHashMap<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("input.asm"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("SYMTAB.txt"));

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

            // If first token is a symbol
            if (!tokens[0].equalsIgnoreCase("MOVER") &&
                !tokens[0].equalsIgnoreCase("MOVEM") &&
                !tokens[0].equalsIgnoreCase("ADD") &&
                !tokens[0].equalsIgnoreCase("SUB") &&
                !tokens[0].equalsIgnoreCase("MULT") &&
                !tokens[0].equalsIgnoreCase("COMP") &&
                !tokens[0].equalsIgnoreCase("BC") &&
                !tokens[0].equalsIgnoreCase("STOP") &&
                !tokens[0].equalsIgnoreCase("ORIGIN")) {
                // Symbol definition
                SYMTAB.put(tokens[0], LC);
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

        // Write symbol table
        bw.write("SYMBOL\tADDRESS\n");
        for (Map.Entry<String,Integer> e : SYMTAB.entrySet()) {
            bw.write(e.getKey() + "\t" + e.getValue() + "\n");
        }

        br.close();
        bw.close();
        System.out.println("SYMTAB generated in SYMTAB.txt");
    }
}
