import javax.swing.*;

public class BMI extends JFrame {
    private JPanel mainPanel;
    private JTextField waga;
    private JTextField wzrost;
    private JButton OK;
    private JLabel wynik;

    public BMI() {
        setContentPane(mainPanel);
        setTitle("Kalkulator BMI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);
        setVisible(true);

        OK.addActionListener(e -> obliczBMI());
    }

    private void obliczBMI() {
        try {
            double w = Double.parseDouble(waga.getText());
            double h = Double.parseDouble(wzrost.getText());

            if (w <= 0 || h <= 0) {
                wynik.setText("Podaj dodatnie wartości");
                return;
            }

            double hM = h / 100.0;
            double bmi = w / (hM * hM);

            String kategoria;
            if (bmi < 18.5) {
                kategoria = "Niedowaga";
            } else if (bmi < 25) {
                kategoria = "Waga prawidłowa";
            } else if (bmi < 30) {
                kategoria = "Nadwaga";
            } else {
                kategoria = "Otyłość";
            }

            wynik.setText(String.format("BMI: %.2f (%s)", bmi, kategoria));

        } catch (NumberFormatException e) {
            wynik.setText("Błąd: wpisz liczby");
        }
    }

    public static void main(String[] args) {
        new BMI();
    }
}