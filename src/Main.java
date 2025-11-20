import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.io.*;

public class Main {

    static LocalDateTime startCzasu = null;
    static final String nazwaPliku = "czasy.txt";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        while (true) {
            System.out.println("1. Rozpocznij nową sesję");
            System.out.println("2. Zakończ sesję");
            System.out.println("3. Pokaż historię sesji");
            System.out.println("4. Wyjdź\n");
            System.out.print("Wybierz opcję: ");

            try {
                String opcjaS = scanner.nextLine();
                int opcja = Integer.parseInt(opcjaS);

                switch (opcja) {
                    case 1:
                        if (startCzasu != null) {
                            throw new IllegalStateException("Sesja już trwa.");
                        }
                        startCzasu = LocalDateTime.now();
                        System.out.println("Rozpoczęto sesję o: " + formatDaty(startCzasu));
                        break;

                    case 2:
                        if (startCzasu == null) {
                            throw new IllegalStateException("Nie rozpoczęto sesji.");
                        }
                        LocalDateTime koniecCzasu = LocalDateTime.now();
                        long minuty = Duration.between(startCzasu, koniecCzasu).toMinutes();

                        String wpis = "[" + formatDaty(startCzasu) + "] Sesja trwała: " + minuty + " minutę/t/y";

                        FileWriter zapis = new FileWriter(nazwaPliku, true);
                        zapis.write(wpis + "\n");
                        zapis.close();

                        System.out.println("Sesja zakończona. Zapisano.");
                        startCzasu = null;
                        break;

                    case 3:
                        File plik = new File(nazwaPliku);
                        if (!plik.exists()) {
                            plik.createNewFile();
                            System.out.println("Brak zapisanych sesji.");
                        } else {
                            FileReader odczyt = new FileReader(nazwaPliku);
                            BufferedReader bufor = new BufferedReader(odczyt);
                            String linia;
                            while ((linia = bufor.readLine()) != null) {
                                System.out.println(linia);
                            }
                            bufor.close();
                        }
                        break;

                    case 4:
                        System.out.println("Koniec programu");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Wybrano złą opcję");
                }

            } catch (Exception e) {
                System.out.println("Błąd: " + e.getMessage());
            } finally {
                System.out.println("Operacja zakończona\n");
            }
        }

    }

    public static String formatDaty(LocalDateTime data) {
        DateTimeFormatter wzor = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return data.format(wzor);
    }
}