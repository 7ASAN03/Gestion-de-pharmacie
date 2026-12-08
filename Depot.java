import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Depot<T> {
    private ArrayList<T> liste;

    public Depot() {
        this.liste = new ArrayList<>();
    }

    public void ajouter(T objet) {
        liste.add(objet);
    }

    public void supprimer(T objet) {
        liste.remove(objet);
    }

    public List<? extends T> obtenirTout() {
        return liste;
    }

    public List<T> rechercher(Predicate<? super T> condition) {
        List<T> resultat = new ArrayList<>();

        for (T objet : liste) {
            if (condition.test(objet)) {
                resultat.add(objet);
            }
        }

        return resultat;
    }
}