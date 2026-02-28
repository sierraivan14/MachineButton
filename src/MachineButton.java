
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

    public MachineButton(){
        ventana = new JFrame();
        boton = new JButton();
        fondo = new JLabel();
        coca = new JLabel();
        jugo = new JLabel();
        galletas = new JLabel();
        chicle = new JLabel();
        initComponents();
    }
    
    private void initComponents(){
        configure();
        assemble();
        deploy();
    }
    
    private void configure(){
        String ruta = "/Users/cisc1/OneDrive/Imágenes/Topicos/";
        
        ventana.setSize(500, 500);
        ventana.setTitle("Vending Machine");
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.getContentPane().setLayout(null);
        
        fondo.setIcon(new ImageIcon(ruta + "maquina.jpg"));
        fondo.setBounds(0, 0, 500, 500);
        
        coca.setIcon(new ImageIcon(ruta + "coca.png"));
        coca.setBounds(0, 0, 50, 115);
        
        jugo.setIcon(new ImageIcon(ruta + "jugo.png"));
        jugo.setBounds(0, 0, 50, 115);
        
        galletas.setIcon(new ImageIcon(ruta + "galletas.png"));
        galletas.setBounds(0, 0, 50, 115);
        
        chicle.setIcon(new ImageIcon(ruta + "chicle.png"));
        chicle.setBounds(0, 0, 50, 115);
    }
    
    private void assemble(){
       
    }
    
    public void deploy(){
        
    }
    
}