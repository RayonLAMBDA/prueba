import javax.swing.*;
import java.awt.*;

/**
 * JFrame que contiene una calculadora básica:
 * Pantalla para mostrar resultados y botones 0-9, suma (+), resta (-), multiplicación (*), división (/), igual (=) y borrar (C).
 * Solo interfaz — sin lógica de operación.
 */
public class Calculadora extends JFrame {

    private JTextField pantalla;

    public Calculadora() {
        super("Calculadora - Solo interfaz");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Pantalla de la calculadora
        pantalla = new JTextField();
        pantalla.setFont(new Font("SansSerif", Font.BOLD, 24));
        pantalla.setHorizontalAlignment(JTextField.RIGHT);
        pantalla.setEditable(false);
        add(pantalla, BorderLayout.NORTH);

        // Panel de botones (4x4)
        JPanel panelBotones = new JPanel(new GridLayout(4, 4, 8, 8));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Fila 1: 7 8 9 /
        panelBotones.add(createButton("7"));
        panelBotones.add(createButton("8"));
        panelBotones.add(createButton("9"));
        panelBotones.add(createButton("/"));

        // Fila 2: 4 5 6 *
        panelBotones.add(createButton("4"));
        panelBotones.add(createButton("5"));
        panelBotones.add(createButton("6"));
        panelBotones.add(createButton("*"));

        // Fila 3: 1 2 3 -
        panelBotones.add(createButton("1"));
        panelBotones.add(createButton("2"));
        panelBotones.add(createButton("3"));
        panelBotones.add(createButton("-"));

        // Fila 4: 0 C = +
        panelBotones.add(createButton("0"));
        panelBotones.add(createButton("C"));
        panelBotones.add(createButton("="));
        panelBotones.add(createButton("+"));

        add(panelBotones, BorderLayout.CENTER);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 20));
        
if (text.matches("[0-9]")) {
        btn.addActionListener(e -> pantalla.setText(pantalla.getText() + text));
    }

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculadora frame = new Calculadora();
            frame.setVisible(true);
        });
    }
}
 