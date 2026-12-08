import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class GenerateurFacture {

    public static void genererFacture(Commande commande) {
        File dossier = new File("factures");
        if (!dossier.exists()) {
            dossier.mkdirs();
        }

        File fichier = new File(dossier, "facture_" + commande.getId() + ".txt");

        try (PrintWriter ecrivain = new PrintWriter(new FileWriter(fichier))) {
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
        } catch (IOException erreur) {
            System.out.println("Erreur : " + erreur.getMessage());
        }
    }
}
