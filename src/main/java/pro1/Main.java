package pro1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;

class Participant {
    private String name;
    private int birthYear;

    public Participant(String line) {
        String[] parts = line.split(",");
        this.name = parts[0].trim();
        this.birthYear = Integer.parseInt(parts[1].trim());
    }

    public int getAge(int currentYear) {
        return currentYear - birthYear;
    }

    public String getName() {
        return name;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("dobr der!");

        Path cesta = Paths.get("participants.txt");
        try {
            List<String> lines = Files.readAllLines(cesta);
            List<Participant> participants = new ArrayList<>();

            for (String line : lines) {
                participants.add(new Participant(line));
            }

            Collections.reverse(participants);

            int currentYear = 2026;
            int displayIndex = participants.size();

            for (Participant p : participants) {
                System.out.println(displayIndex + ". " + p.getName() + " - Věk: " + p.getAge(currentYear));
                displayIndex--;
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}