import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularzWeryfikacji extends JFrame {
    private JTextField poleWieku;
    private JCheckBox akceptacja;
    private JButton zatwierdź;
    public FormularzWeryfikacji() {

        super("Formularz Weryfikacji");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setSize(200, 138);

        JLabel etykietaWieku = new JLabel("Podaj wiek:");
        poleWieku = new JTextField(3);
        akceptacja = new JCheckBox("Akceptuję regulamin");
        zatwierdź = new JButton("Zatwierdź");
        zatwierdź.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String tekstWiek = poleWieku.getText();
                boolean zaakceptowano = akceptacja.isSelected();
                int wiek = 0;

                try {
                    wiek = Integer.parseInt(tekstWiek);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                            "Wprowadź poprawny wiek (liczbę całkowitą)!",
                            "Błąd",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (wiek >= 18 && zaakceptowano) {
                    JOptionPane.showMessageDialog(null,
                            "Rejestracja pomyślna!",
                            "Sukces",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Wymagany wiek: 18+ i akceptacja regulaminu!",
                            "Błąd weryfikacji",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        this.add(etykietaWieku);
        this.add(poleWieku);
        this.add(akceptacja);
        this.add(zatwierdź);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(FormularzWeryfikacji::new);
    }
}
