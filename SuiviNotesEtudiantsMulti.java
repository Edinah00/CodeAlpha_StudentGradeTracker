import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;


public class SuiviNotesEtudiantsMulti extends JFrame {
    private JTextField txtNom, txtNote;
    private JTextArea txtResultat;
    private ArrayList<Etudiant> etudiants = new ArrayList<>();

    public SuiviNotesEtudiantsMulti() {
        setTitle("Suivi des Notes (Plusieurs Notes par Élève)");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel saisiePanel = new JPanel(new GridLayout(3, 2, 5, 5));
        saisiePanel.add(new JLabel("Nom de l'étudiant :"));
        txtNom = new JTextField();
        saisiePanel.add(txtNom);

        saisiePanel.add(new JLabel("Note :"));
        txtNote = new JTextField();
        saisiePanel.add(txtNote);

        JButton btnAjouter = new JButton("Ajouter Note");
        JButton btnAfficher = new JButton("Afficher Rapport");
        saisiePanel.add(btnAjouter);
        saisiePanel.add(btnAfficher);

        panel.add(saisiePanel, BorderLayout.NORTH);

        txtResultat = new JTextArea();
        txtResultat.setEditable(false);
        panel.add(new JScrollPane(txtResultat), BorderLayout.CENTER);

        add(panel);

        // Ajouter note
        btnAjouter.addActionListener(e -> {
            try {
                String nom = txtNom.getText().trim();
                double note = Double.parseDouble(txtNote.getText().trim());

                if (nom.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Veuillez entrer un nom.");
                    return;
                }

                Etudiant etu = trouverEtudiant(nom);
                if (etu == null) {
                    etu = new Etudiant(nom);
                    etudiants.add(etu);
                }
                etu.ajouterNote(note);

                txtNom.setText("");
                txtNote.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Veuillez entrer une note valide.");
            }
        });

        // Afficher rapport
        btnAfficher.addActionListener(e -> {
            if (etudiants.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Aucune donnée disponible.");
                return;
            }

            StringBuilder rapport = new StringBuilder();
            rapport.append("=== Rapport des Étudiants ===\n");

            double sommeGlobale = 0;
            int nombreNotes = 0;
            double maxGlobal = Double.MIN_VALUE;
            String nomMax = "";
            double minGlobal = Double.MAX_VALUE;
            String nomMin = "";

            for (Etudiant etu : etudiants) {
                rapport.append("\n").append(etu.nom).append(" : ").append(etu.notes).append("\n");
                rapport.append("Moyenne : ").append(String.format("%.2f", etu.moyenne())).append("\n");
                rapport.append("Max : ").append(etu.noteMax()).append(" | Min : ").append(etu.noteMin()).append("\n");

                // Calcul global
                for (double n : etu.notes) {
                    sommeGlobale += n;
                    nombreNotes++;
                    if (n > maxGlobal) {
                        maxGlobal = n;
                        nomMax = etu.nom;
                    }
                    if (n < minGlobal) {
                        minGlobal = n;
                        nomMin = etu.nom;
                    }
                }
            }

            double moyenneGlobale = sommeGlobale / nombreNotes;
            rapport.append("\n=== Statistiques Globales ===\n");
            rapport.append("Moyenne générale : ").append(String.format("%.2f", moyenneGlobale)).append("\n");
            rapport.append("Note la plus élevée : ").append(maxGlobal).append(" (").append(nomMax).append(")\n");
            rapport.append("Note la plus basse : ").append(minGlobal).append(" (").append(nomMin).append(")");

            txtResultat.setText(rapport.toString());
        });
    }

    private Etudiant trouverEtudiant(String nom) {
        for (Etudiant e : etudiants) {
            if (e.nom.equalsIgnoreCase(nom)) {
                return e;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SuiviNotesEtudiantsMulti().setVisible(true));
    }
}
