import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JTabbedPane;
import javax.swing.JPanel;
import javax.swing.JMenuItem;


public class VentanaEjemplo1 extends JFrame {
	
	private static final long serialVersionUID = 1L;

	public VentanaEjemplo1() {
		setTitle("Ejemplo proyecto 1");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600,500);
        setLocationRelativeTo(null);
        
        //añadir
        JMenuBar barraMenu = new JMenuBar();
        setJMenuBar(barraMenu);
        
        JMenu menuFichero = new JMenu();
        barraMenu.add(menuFichero);
        
        JMenuItem itemMostrar = new JMenuItem("MOSTRAR");
        menuFichero.add(itemMostrar);
        
        JTabbedPane panelPestanas = new JTabbedPane();
        add(panelPestanas, BorderLayout.CENTER);
        
        
        panelPestanas.addTab("Datos Personales", new JPanel());
        
        
        setVisible(true);
        //hola
 	}
	
	public static void main(String[] args) {
		VentanaEjemplo1 ventanaEjemplo1 = new VentanaEjemplo1();
		ventanaEjemplo1.setVisible(true);
		System.out.println("Hola1, hola2");
		
	}
}

