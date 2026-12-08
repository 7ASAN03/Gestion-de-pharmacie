import java.util.Objects;

public class Employe extends Utilisateur {
    private String login;
    private String motDePasseHash;
    private String role;

    public Employe() {
    }

    public Employe(int id, String nom, String prenom, String login, String motDePasseHash, String role) {
        super(id, nom, prenom);
        this.login = login;
        this.motDePasseHash = motDePasseHash;
        this.role = role;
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
        if (!super.equals(o)) return false;
        Employe employe = (Employe) o;
        return Objects.equals(login, employe.login) &&
                Objects.equals(motDePasseHash, employe.motDePasseHash) &&
                Objects.equals(role, employe.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), login, motDePasseHash, role);
    }

    @Override
    public String toString() {
        return "Employe{" +
                super.toString() +
                ", login='" + login + '\'' +
                ", motDePasseHash='" + motDePasseHash + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
