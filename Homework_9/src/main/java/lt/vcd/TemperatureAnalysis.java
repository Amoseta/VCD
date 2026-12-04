package lt.vcd;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class TemperatureAnalysis {
    static void main(String[] args) {
        // Reikalavimas: naudojamas objektų sąrašas (List<Double>)
        List<Double> temperatures = new ArrayList<>();
        File file = new File("list.txt");

        // 1. Nuskaitome duomenis iš failo į sąrašą
        try (Scanner scanner = new Scanner(file)) {
            // Locale.US užtikrina, kad skaičiai su tašku (pvz., 21.5) būtų nuskaityti teisingai
            scanner.useLocale(Locale.US);

            while (scanner.hasNext()) {
                if (scanner.hasNextDouble()) {
                    temperatures.add(scanner.nextDouble());
                } else {
                    scanner.next(); // Praleidžiame, jei faile yra ne skaičius
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Klaida: Failas '" + file.getName() + "' nerastas.");
            return;
        }

        // Patikriname, ar sąrašas nėra tuščias
        if (temperatures.isEmpty()) {
            System.out.println("Faile nėra temperatūros duomenų.");
            return;
        }

        // 2. Randame maksimalią ir minimalią reikšmes
        double maxTemp = Collections.max(temperatures);
        double minTemp = Collections.min(temperatures);

        // 3. Apskaičiuojame vidurkį
        double sum = 0;
        for (double temp : temperatures) {
            sum += temp;
        }
        double averageTemp = sum / temperatures.size();

        // Rezultatų išvedimas
        System.out.println("Nuskaitytos temperatūros: " + temperatures);
        System.out.println("Maksimali temperatūra: " + maxTemp);
        System.out.println("Minimali temperatūra: " + minTemp);
        System.out.printf("Vidutinė temperatūra: %.2f%n", averageTemp);
    }
}

