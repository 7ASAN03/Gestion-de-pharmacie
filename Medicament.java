import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Medicament {
    private int id;
    private String nom;
    private BigDecimal prixVente;
    private int quantiteStock;
    private LocalDate dateExpiration;
    private int seuilAlerte;
    private Fournisseur fournisseur;

    public Medicament() {
    }

    public Medicament(int id, String nom, BigDecimal prixVente, int quantiteStock, LocalDate dateExpiration, int seuilAlerte, Fournisseur fournisseur) {
        this.id = id;
        this.nom = nom;
        this.prixVente = prixVente;
        this.quantiteStock = quantiteStock;
        this.dateExpiration = dateExpiration;
        this.seuilAlerte = seuilAlerte;
        this.fournisseur = fournisseur;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public BigDecimal getPrixVente() {
        return prixVente;
    }

    public void setPrixVente(BigDecimal prixVente) {
        this.prixVente = prixVente;
    }

    public int getQuantiteStock() {
        return quantiteStock;
    }

    public void setQuantiteStock(int quantiteStock) {
        this.quantiteStock = quantiteStock;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public int getSeuilAlerte() {
        return seuilAlerte;
    }

    public void setSeuilAlerte(int seuilAlerte) {
        this.seuilAlerte = seuilAlerte;
    }

    public Fournisseur getFournisseur() {
        return fournisseur;
    }

    public void setFournisseur(Fournisseur fournisseur) {
        this.fournisseur = fournisseur;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Medicament that = (Medicament) o;
        return id == that.id &&
                quantiteStock == that.quantiteStock &&
                seuilAlerte == that.seuilAlerte &&
                Objects.equals(nom, that.nom) &&
                Objects.equals(prixVente, that.prixVente) &&
                Objects.equals(dateExpiration, that.dateExpiration) &&
                Objects.equals(fournisseur, that.fournisseur);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nom, prixVente, quantiteStock, dateExpiration, seuilAlerte, fournisseur);
    }

    @Override
    public String toString() {
        return "Medicament{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prixVente=" + prixVente +
                ", quantiteStock=" + quantiteStock +
                ", dateExpiration=" + dateExpiration +
                ", seuilAlerte=" + seuilAlerte +
                ", fournisseur=" + fournisseur +
                '}';
    }
}
