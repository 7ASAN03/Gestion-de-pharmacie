import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Medicament m1 = new Medicament(1, "Doliprane",new BigDecimal("25.00"), 50,LocalDate.of(2027, 5, 10), 10, null);
        Medicament m2 = new Medicament(2, "Amoxicilline",new BigDecimal("45.00"), 5,LocalDate.of(2027, 8, 15), 10, null);
        Medicament m3 = new Medicament(3, "Ibuprofene",new BigDecimal("30.00"), 20,LocalDate.of(2028, 2, 20), 5, null);
        Medicament m4 = new Medicament(4, "Vitamine C",new BigDecimal("15.00"), 0,LocalDate.of(2027, 12, 1), 5, null);
        Medicament m5 = new Medicament(5, "Aspirine",new BigDecimal("20.00"), 15,LocalDate.of(2028, 6, 10), 5, null);

        List<Medicament> medicaments = Arrays.asList(m1, m2, m3, m4, m5, m1);

        List<Medicament> resultat = medicaments.stream()
                .filter(m -> m.getQuantiteStock() <= m.getSeuilAlerte())
                .distinct()
                .sorted(Comparator.comparingInt(Medicament::getQuantiteStock))
                .toList();

        System.out.println("\nRésultat :");
        for (Medicament m : resultat) {
            System.out.println(m.getId() + " - " + m.getNom()
                    + " | Prix : " + m.getPrixVente()
                    + " | Stock : " + m.getQuantiteStock());
        }

        Depot<Medicament> depotMedicaments = new Depot<>();
        depotMedicaments.ajouter(m1);
        depotMedicaments.ajouter(m2);
        depotMedicaments.supprimer(m1);

        Depot<Client> depotClients = new Depot<>();
        Client c1 = new Client(1, "Alami", "Sara", "0600000001");
        depotClients.ajouter(c1);

        Depot<Commande> depotCommandes = new Depot<>();
        LigneCommande ligne = new LigneCommande(1, m2.getPrixVente(), m2);
        Commande cmd1 = new Commande(1, LocalDateTime.now(), m2.getPrixVente(),
                "EN_COURS", null, c1, List.of(ligne));
        depotCommandes.ajouter(cmd1);

        System.out.println("\nDépôt médicaments :");
        for (Medicament m : depotMedicaments.obtenirTout()) {
            System.out.println(m.getId() + " - " + m.getNom()
                    + " | Prix : " + m.getPrixVente()
                    + " | Stock : " + m.getQuantiteStock());
        }

        System.out.println("\nRecherche médicaments en stock faible :");
        for (Medicament m : depotMedicaments.rechercher(
                med -> med.getQuantiteStock() <= med.getSeuilAlerte())) {
            System.out.println(m.getNom() + " | Stock : " + m.getQuantiteStock());
        }

        System.out.println("\nDépôt clients :");
        for (Client c : depotClients.obtenirTout()) {
            System.out.println(c.getId() + " - " + c.getNom() + " " + c.getPrenom()
                    + " | Téléphone : " + c.getTelephone());
        }

        System.out.println("\nDépôt commandes :");
        for (Commande c : depotCommandes.obtenirTout()) {
            System.out.println("Commande #" + c.getId()
                    + " | Client : " + c.getClient().getNom() + " " + c.getClient().getPrenom()
                    + " | Total : " + c.getMontantTotal()
                    + " | Statut : " + c.getStatut());
        }

        Thread threadStock = new Thread(() -> {
            for (Medicament medicament : resultat) {
                System.out.println("Stock faible : " + medicament.getNom());
            }
        }, "alertes-stock");

        Thread threadFacture = new Thread(() -> GenerateurFacture.genererFacture(cmd1), "facture");

        threadStock.start();
        threadFacture.start();

        threadStock.join();
        threadFacture.join();
    }
}
