import java.util.Objects;

public class Client extends Utilisateur {
    private String telephone;

    public Client() {
    }

    public Client(int id, String nom, String prenom, String telephone) {
        super(id, nom, prenom);
        this.telephone = telephone;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Client client = (Client) o;
        return Objects.equals(telephone, client.telephone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), telephone);
    }

    @Override
    public String toString() {
        return "Client{" +
                super.toString() +
                ", telephone='" + telephone + '\'' +
                '}';
    }
}
