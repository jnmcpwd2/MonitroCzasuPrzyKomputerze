import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        LocalDateTime start = null;
        boolean trwa = false;

        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Rozpocznij sesję");
            System.out.println("2. Zakończ sesję");
            System.out.println("3. Pokaż historię");
            System.out.println("4. Wyjdź");
            System.out.print("Wybór: ");

            String wybor = scanner.nextLine();

            try {
                switch (wybor) {
                    case "1":
                        if (trwa) {
                            throw new IllegalStateException("Sesja już trwa!");
                        }
                        start = LocalDateTime.now();
                        trwa = true;
                        System.out.println("Sesja rozpoczęta: " + start.format(df));
                        break;

                    case "2":
                        if (!trwa) {
                            throw new IllegalStateException("Nie rozpoczęto sesji!");
                        }

                        LocalDateTime koniec = LocalDateTime.now();
                        long minuty = Duration.between(start, koniec).toMinutes();

                        try (FileWriter fw = new FileWriter("sesje.txt", true)) {
                            fw.write("[" + koniec.format(df) + "] Sesja trwała: " + minuty + " minut\n");
                        }

                        System.out.println("Sesja zakończona (" + minuty + " minut).");
                        trwa = false;
                        break;

                    case "3":
                        File plik = new File("sesje.txt");

                        if (!plik.exists()) {
                            System.out.println("Brak zapisanych sesji.");
                            plik.createNewFile();
                            break;
                        }

                        try (BufferedReader br = new BufferedReader(new FileReader(plik))) {
                            String linia;
                            boolean puste = true;

                            while ((linia = br.readLine()) != null) {
                                System.out.println(linia);
                                puste = false;
                            }

                            if (puste) {
                                System.out.println("Brak zapisanych sesji.");
                            }
                        }
                        break;

                    case "4":
                        System.out.println("Koniec programu.");
                        return;

                    default:
                        System.out.println("Niepoprawny wybór!");
                }
            } catch (Exception e) {
                System.out.println("Błąd: " + e.getMessage());
            } finally {
                System.out.println("Operacja zakończona.");
            }
        }
    }
}
