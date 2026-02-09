package pro1;

import java.util.Collections;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("dobr der!");

        Path cesta = Paths.get("participants.txt");
        try {
            List<String> lines = Files.readAllLines(cesta);
            int pocetRadku = 0;
            for (String line : lines){
                pocetRadku++;
            }
            Collections.reverse(lines);
            for (String line : lines) {
                String jmeno = line.substring(0, line.indexOf(","));
                String rokNarozeni = line.substring(line.indexOf(",") + 1 );
                int rokNarozeniInt = Integer.parseInt(rokNarozeni);
                System.out.println(pocetRadku + ". " + jmeno + " - Věk: " + (2026-rokNarozeniInt));
                pocetRadku--;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}