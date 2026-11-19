import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.nio.file.*;

public class Zadatak2 extends JFrame {

    private static final long serialVersionUID = 1L;

    JTextField tfEur = new JTextField();
    JTextField tfUsd = new JTextField();
    JTextField tfGbp = new JTextField();

    double eurUsd, eurGbp, usdGbp;

    public Zadatak2() throws Exception {

        String json = Files.readString(Path.of("rates.json"));
        json = json.replace("{", "").replace("}", "").replace("\"", "");

        String[] parovi = json.split(",");
        for (String par : parovi) {
            String[] dio = par.split(":");
            String kljuc = dio[0].trim();
            double broj = Double.parseDouble(dio[1].trim());

            if (kljuc.equals("EUR_USD")) eurUsd = broj;
            if (kljuc.equals("EUR_GBP")) eurGbp = broj;
            if (kljuc.equals("USD_GBP")) usdGbp = broj;
        }

        setTitle("Konverter");
        setLayout(new GridLayout(3, 2));
        add(new JLabel("EUR"));
        add(tfEur);
        add(new JLabel("USD"));
        add(tfUsd);
        add(new JLabel("GBP"));
        add(tfGbp);

        ActionListener l = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (e.getSource() == tfEur) {
                        double eur = Double.parseDouble(tfEur.getText());
                        tfUsd.setText("" + eur * eurUsd);
                        tfGbp.setText("" + eur * eurGbp);
                    }
                    if (e.getSource() == tfUsd) {
                        double usd = Double.parseDouble(tfUsd.getText());
                        tfEur.setText("" + usd / eurUsd);
                        tfGbp.setText("" + usd * usdGbp);
                    }
                    if (e.getSource() == tfGbp) {
                        double gbp = Double.parseDouble(tfGbp.getText());
                        tfEur.setText("" + gbp / eurGbp);
                        tfUsd.setText("" + gbp / usdGbp);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Neispravan unos!");
                }
            }
        };

        tfEur.addActionListener(l);
        tfUsd.addActionListener(l);
        tfGbp.addActionListener(l);

        setSize(250, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) throws Exception {
        new Zadatak2();
    }
}