import java.util.Objects;

public class Employe {
    private int id;
    private String nom;
    private String prenom;
    private String login;
    private String motDePasseHash;
    private String role;

    public Employe() {
    }

    public Employe(int id, String nom, String prenom, String login, String motDePasseHash, String role) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.motDePasseHash = motDePasseHash;
        this.role = role;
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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasseHash() {
        return motDePasseHash;
    }

    public void setMotDePasseHash(String motDePasseHash) {
        this.motDePasseHash = motDePasseHash;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employe employe = (Employe) o;
        return id == employe.id &&
                Objects.equals(nom, employe.nom) &&
                Objects.equals(prenom, employe.prenom) &&
                Objects.equals(login, employe.login) &&
                Objects.equals(motDePasseHash, employe.motDePasseHash) &&
                Objects.equals(role, employe.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nom, prenom, login, motDePasseHash, role);
    }

    @Override
    public String toString() {
        return "Employe{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", login='" + login + '\'' +
                ", motDePasseHash='" + motDePasseHash + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}

