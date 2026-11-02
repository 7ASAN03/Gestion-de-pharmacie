import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Medicament m1 = new Medicament(1, "Doliprane",new BigDecimal("25.00"), 50,LocalDate.of(2027, 5, 10), 10, null);
        Medicament m2 = new Medicament(2, "Amoxicilline",new BigDecimal("45.00"), 5,LocalDate.of(2027, 8, 15), 10, null);
        Medicament m3 = new Medicament(3, "Ibuprofene",new BigDecimal("30.00"), 20,LocalDate.of(2028, 2, 20), 5, null);
        Medicament m4 = new Medicament(4, "Vitamine C",new BigDecimal("15.00"), 0,LocalDate.of(2027, 12, 1), 5, null);
        Medicament m5 = new Medicament(5, "Aspirine",new BigDecimal("20.00"), 15,LocalDate.of(2028, 6, 10), 5, null);

        List<Medicament> medicaments = Arrays.asList(m1, m2, m3, m4, m5, m1);


        List<Medicament> resultat = medicaments.stream()
                                                .filter(m -> m.getQuantiteStock() <= m.getSeuilAlerte())
                                                .sorted(Comparator.comparingInt(Medicament::getQuantiteStock))
                                                .distinct()
                                                .skip(0)
                                                .peek(m -> System.out.println("Stock faible : " + m.getNom()))
                                                .limit(10)
                                                .toList();

        System.out.println("\nRésultat :");
        System.out.println(resultat);
    }
}