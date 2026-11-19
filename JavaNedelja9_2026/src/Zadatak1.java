import javax.swing.JOptionPane;

public class Zadatak1 {

    public static void main(String[] args) {

        String ime = JOptionPane.showInputDialog("Unesite ime:");
        String prezime = JOptionPane.showInputDialog("Unesite prezime:");
        int godina = Integer.parseInt(JOptionPane.showInputDialog("Unesite godinu rodjenja:"));

        String pregled = "Pregled podataka:\n\n"
                + "Ime: " + ime + "\n"
                + "Prezime: " + prezime + "\n"
                + "Godina rodjenja: " + godina + "\n\n"
                + "Da li su uneseni podaci tacni?";

        int odgovor = JOptionPane.showConfirmDialog(null, pregled,
                "Pregled i potvrda unosa", JOptionPane.YES_NO_OPTION);

        if (odgovor == JOptionPane.YES_OPTION) {
            String email = ime + "." + prezime + godina + "@kompanija.me";
            JOptionPane.showMessageDialog(null, "Vasa email adresa je: " + email,
                    "Email", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Otkazano.");
        }
    }
}