import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class GenerateurFacture {

    public static void genererFacture(Commande commande) {
        Path dossier = Path.of("factures");
        Path fichier = dossier.resolve("facture_" + commande.getId() + ".txt");

        try {
            Files.createDirectories(dossier);
            ecrireFacture(commande, fichier);
        } catch (IOException erreur) {
            System.err.println("Erreur : " + erreur.getMessage());
        }
    }

    private static void ecrireFacture(Commande commande, Path fichier) throws IOException {
        try (PrintWriter ecrivain = new PrintWriter(Files.newBufferedWriter(fichier, StandardCharsets.UTF_8))) {
            ecrivain.println("Facture : " + commande.getId());
            ecrivain.println("Date : " + commande.getDateVente());

            Client client = commande.getClient();
            if (client != null) {
                ecrivain.println("Client : " + client.getPrenom() + " " + client.getNom());
            }

            ecrivain.println("Médicaments :");
            if (commande.getLignesCommande() != null) {
                for (LigneCommande ligne : commande.getLignesCommande()) {
                    ecrivain.println(ligne.getMedicament().getNom()
                            + " | Quantité : " + ligne.getQuantite()
                            + " | Prix : " + ligne.getPrixUnitaire());
                }
            }

            ecrivain.println("Total : " + commande.getMontantTotal());
            if (ecrivain.checkError()) {
                throw new IOException("Impossible d'écrire la facture " + fichier);
            }
        }
    }
}
