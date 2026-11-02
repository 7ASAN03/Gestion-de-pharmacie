import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Commande {
    private int id;
    private LocalDateTime dateVente;
    private BigDecimal montantTotal;
    private String statut;
    private Employe employe;
    private Client client;
    private List<LigneCommande> lignesCommande;

    public Commande() {
        this.lignesCommande = new ArrayList<>();
    }

    public Commande(int id, LocalDateTime dateVente, BigDecimal montantTotal, String statut, Employe employe, Client client, List<LigneCommande> lignesCommande) {
        this.id = id;
        this.dateVente = dateVente;
        this.montantTotal = montantTotal;
        this.statut = statut;
        this.employe = employe;
        this.client = client;
        this.lignesCommande = lignesCommande;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDateVente() {
        return dateVente;
    }

    public void setDateVente(LocalDateTime dateVente) {
        this.dateVente = dateVente;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<LigneCommande> getLignesCommande() {
        return lignesCommande;
    }

    public void setLignesCommande(List<LigneCommande> lignesCommande) {
        this.lignesCommande = lignesCommande;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Commande commande = (Commande) o;
        return id == commande.id &&
                Objects.equals(dateVente, commande.dateVente) &&
                Objects.equals(montantTotal, commande.montantTotal) &&
                Objects.equals(statut, commande.statut) &&
                Objects.equals(employe, commande.employe) &&
                Objects.equals(client, commande.client) &&
                Objects.equals(lignesCommande, commande.lignesCommande);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dateVente, montantTotal, statut, employe, client, lignesCommande);
    }

    @Override
    public String toString() {
        return "Commande{" +
                "id=" + id +
                ", dateVente=" + dateVente +
                ", montantTotal=" + montantTotal +
                ", statut='" + statut + '\'' +
                ", employe=" + employe +
                ", client=" + client +
                ", lignesCommande=" + lignesCommande +
                '}';
    }
}

