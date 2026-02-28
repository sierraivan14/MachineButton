
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class MachineButton {

    private JFrame ventana;
    private JButton boton;
    private JLabel fondo;
    private JLabel coca;
    private JLabel jugo;
    private JLabel galletas;
    private JLabel chicle;

    public static void main(String[] args) {
        new MachineButton();
    }

    public MachineButton() {
        ventana = new JFrame();
        boton = new JButton();
        fondo = new JLabel();
        coca = new JLabel();
        jugo = new JLabel();
        galletas = new JLabel();
        chicle = new JLabel();
        initComponents();
    }

    private void initComponents() {
        configure();
        assemble();
        deploy();
    }

    private void configure() {
        ventana.setSize(500, 500);
        ventana.setTitle("Vending Machine");
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.getContentPane().setLayout(null);

        fondo.setIcon(new ImageIcon(getClass().getResource("/images/maquina.jpg")));
        fondo.setBounds(0, 0, 500, 500);

        coca.setIcon(new ImageIcon(getClass().getResource("/images/coca.png")));
        coca.setBounds(10, 10, 50, 115);
        coca.setVisible(false);

        jugo.setIcon(new ImageIcon(getClass().getResource("/images/jugo.png")));
        jugo.setBounds(10, 140, 63, 120);
        jugo.setVisible(false);

        galletas.setIcon(new ImageIcon(getClass().getResource("/images/galletas.png")));
        galletas.setBounds(10, 270, 70, 69);
        galletas.setVisible(false);

        chicle.setIcon(new ImageIcon(getClass().getResource("/images/chicle.png")));
        chicle.setBounds(10, 360, 70, 70);
        chicle.setVisible(false);

        boton.setIcon(new ImageIcon(getClass().getResource("/images/palanca.png")));
        boton.setBounds(220, 380, 50, 50);
        boton.setOpaque(false);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusable(false);

    }

    private void assemble() {
        ventana.getContentPane().add(boton);
        ventana.getContentPane().add(coca);
        ventana.getContentPane().add(jugo);
        ventana.getContentPane().add(galletas);
        ventana.getContentPane().add(chicle);
        ventana.getContentPane().add(fondo);

        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                coca.setVisible(coca.isVisible() ? false : true);
                coca.setToolTipText("$25");
                galletas.setVisible(galletas.isVisible() ? false : true);
                galletas.setToolTipText("$22");
                jugo.setVisible(jugo.isVisible() ? false : true);
                jugo.setToolTipText("$17");
                chicle.setVisible(chicle.isVisible() ? false : true);
                chicle.setToolTipText("$5");
            }
        });

    }

    public void deploy() {
        ventana.setVisible(true);

    }
}
