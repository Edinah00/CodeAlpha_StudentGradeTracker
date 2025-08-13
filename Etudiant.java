import java.util.ArrayList;

class Etudiant {
    String nom;
    ArrayList<Double> notes = new ArrayList<>();

    Etudiant(String nom) {
        this.nom = nom;
    }

    void ajouterNote(double note) {
        notes.add(note);
    }

    double moyenne() {
        double somme = 0;
        for (double n : notes) somme += n;
        return notes.isEmpty() ? 0 : somme / notes.size();
    }

    double noteMax() {
        double max = notes.get(0);
        for (double n : notes) if (n > max) max = n;
        return max;
    }

    double noteMin() {
        double min = notes.get(0);
        for (double n : notes) if (n < min) min = n;
        return min;
    }
}
