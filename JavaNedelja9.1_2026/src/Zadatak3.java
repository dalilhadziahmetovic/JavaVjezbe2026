import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;

public class Zadatak3 extends JFrame {

    private static final long serialVersionUID = 1L;

    JTextField tfPojam = new JTextField(10);
    JTextField tfDefinicija = new JTextField(20);
    JButton btnDodaj = new JButton("Dodaj");

    JRadioButton rbPodr = new JRadioButton("Podrazumijevani", true);
    JRadioButton rbEng = new JRadioButton("Engleski");
    JRadioButton rbSpa = new JRadioButton("Španski");
    JCheckBox cbIgnorisi = new JCheckBox("Ignoriši velika i mala slova");

    JTextField tfTrazi = new JTextField(15);
    JButton btnPronadji = new JButton("Pronađi");
    JLabel lblRezultat = new JLabel(" ");

    public Zadatak3() {

        ButtonGroup grupa = new ButtonGroup();
        grupa.add(rbPodr);
        grupa.add(rbEng);
        grupa.add(rbSpa);

        JPanel p1 = new JPanel();
        p1.add(new JLabel("Pojam:"));
        p1.add(tfPojam);
        p1.add(new JLabel("Definicija:"));
        p1.add(tfDefinicija);
        p1.add(btnDodaj);

        JPanel p2 = new JPanel();
        p2.add(new JLabel("Jezik:"));
        p2.add(rbPodr);
        p2.add(rbEng);
        p2.add(rbSpa);
        p2.add(cbIgnorisi);

        JPanel p3 = new JPanel();
        p3.add(new JLabel("Traženi pojam:"));
        p3.add(tfTrazi);
        p3.add(btnPronadji);

        JPanel p4 = new JPanel();
        p4.add(lblRezultat);

        setTitle("Rječnik pojmova");
        setLayout(new GridLayout(4, 1));
        add(p1);
        add(p2);
        add(p3);
        add(p4);

        ActionListener l = new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String jezik = "Podrazumijevani";
                if (rbEng.isSelected()) jezik = "Engleski";
                if (rbSpa.isSelected()) jezik = "Španski";

                if (e.getSource() == btnDodaj) {
                    String pojam = tfPojam.getText().trim();
                    String definicija = tfDefinicija.getText().trim();

                    if (pojam.isEmpty() || definicija.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Unesite pojam i definiciju!");
                        return;
                    }

                    try {
                        FileWriter fw = new FileWriter("pojmovi.txt", true);
                        fw.write(jezik + ";" + pojam + ";" + definicija + "\n");
                        fw.close();
                        JOptionPane.showMessageDialog(null, "Pojam je dodat.");
                        tfPojam.setText("");
                        tfDefinicija.setText("");
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(null, "Greška pri upisu u fajl!");
                    }
                }

                if (e.getSource() == btnPronadji) {
                    String trazeni = tfTrazi.getText().trim();

                    if (trazeni.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Unesite pojam za pretragu!");
                        return;
                    }

                    try {
                        Scanner sc = new Scanner(new File("pojmovi.txt"));
                        boolean nadjen = false;

                        while (sc.hasNextLine()) {
                            String[] d = sc.nextLine().split(";");
                            if (d.length < 3) continue;   

                            boolean isti;
                            if (cbIgnorisi.isSelected()) {
                                isti = d[1].equalsIgnoreCase(trazeni);
                            } else {
                                isti = d[1].equals(trazeni);
                            }

                            if (d[0].equals(jezik) && isti) {
                                lblRezultat.setText(d[1] + ": " + d[2]);
                                nadjen = true;
                                break;
                            }
                        }
                        sc.close();

                        if (!nadjen) {
                            lblRezultat.setText("Pojam nije pronađen.");
                        }
                    } catch (FileNotFoundException ex) {
                        JOptionPane.showMessageDialog(null, "Fajl pojmovi.txt ne postoji!");
                    }
                }
            }
        };

        btnDodaj.addActionListener(l);
        btnPronadji.addActionListener(l);

        setSize(650, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Zadatak3();
    }
}