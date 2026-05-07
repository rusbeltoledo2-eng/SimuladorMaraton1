import javax.swing.*;

public class AthleticRaceInterface extends JFrame {

    private JTextField txtName;
    private JTextArea txtRegistered;
    private JTextArea txtResults;

    private Runner[] runners = new Runner[5];
    private int count = 0;

    public AthleticRaceInterface() {

        setTitle("Carrera Atlética");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Campo de texto
        txtName = new JTextField();
        txtName.setBounds(20, 20, 200, 30);
        add(txtName);

        // Botón registrar
        JButton btnRegister = new JButton("Registrar");
        btnRegister.setBounds(240, 20, 120, 30);
        add(btnRegister);

        // Área corredores registrados
        txtRegistered = new JTextArea();
        JScrollPane sp1 = new JScrollPane(txtRegistered);
        sp1.setBounds(20, 70, 200, 150);
        add(sp1);

        // Área resultados
        txtResults = new JTextArea();
        JScrollPane sp2 = new JScrollPane(txtResults);
        sp2.setBounds(250, 70, 200, 150);
        add(sp2);

        // Botón iniciar
        JButton btnStart = new JButton("Iniciar");
        btnStart.setBounds(20, 250, 100, 30);
        add(btnStart);

        // Botón reiniciar
        JButton btnReset = new JButton("Reiniciar");
        btnReset.setBounds(140, 250, 100, 30);
        add(btnReset);

        // Botón terminar
        JButton btnExit = new JButton("Terminar");
        btnExit.setBounds(260, 250, 100, 30);
        add(btnExit);

        // EVENTO REGISTRAR
        btnRegister.addActionListener(e -> {
            String name = txtName.getText();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nombre vacío");
                return;
            }

            if (count >= 5) {
                JOptionPane.showMessageDialog(null, "Máximo 5 corredores");
                return;
            }

            runners[count] = new Runner(name);
            txtRegistered.append(name + "\n");

            count++;
            txtName.setText("");
        });

        // EVENTO INICIAR
        btnStart.addActionListener(e -> {

            if (count < 5) {
                JOptionPane.showMessageDialog(null, "Faltan corredores");
                return;
            }

            for (int i = 0; i < 5; i++) {
                ThreadRunner t = new ThreadRunner(runners[i], txtResults);
                t.start();
            }
        });

        // EVENTO REINICIAR
        btnReset.addActionListener(e -> {
            runners = new Runner[5];
            count = 0;
            txtRegistered.setText("");
            txtResults.setText("");
        });

        // EVENTO TERMINAR
        btnExit.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        new AthleticRaceInterface().setVisible(true);
    }
}