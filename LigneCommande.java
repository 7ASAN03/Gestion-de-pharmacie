import java.math.BigDecimal;
import java.util.Objects;

public class LigneCommande {
    private int quantite;
    private BigDecimal prixUnitaire;
    private Medicament medicament;

    public LigneCommande() {
    }

    public LigneCommande(int quantite, BigDecimal prixUnitaire, Medicament medicament) {
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
        this.medicament = medicament;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(BigDecimal prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public Medicament getMedicament() {
        return medicament;
    }

    public void setMedicament(Medicament medicament) {
        this.medicament = medicament;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LigneCommande that = (LigneCommande) o;
        return quantite == that.quantite &&
                Objects.equals(prixUnitaire, that.prixUnitaire) &&
                Objects.equals(medicament, that.medicament);
    }

    @Override
    public int hashCode() {
        return Objects.hash(quantite, prixUnitaire, medicament);
    }

    @Override
    public String toString() {
        return "LigneCommande{" +
                "quantite=" + quantite +
                ", prixUnitaire=" + prixUnitaire +
                ", medicament=" + medicament +
                '}';
    }
}

