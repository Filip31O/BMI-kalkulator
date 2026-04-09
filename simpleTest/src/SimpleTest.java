import javax.swing.*;

public class SimpleTest {
    private JPanel panel1;
    private JLabel myLabel;
    private JButton actionButton;

    public SimpleTest() {
        actionButton.addActionListener(e -> myLabel.setText("Witaj w Swing!"));
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("SimpleTest");
        frame.setContentPane(new SimpleTest().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setSize(150,150);
        frame.setLocationRelativeTo(null);
    }
}