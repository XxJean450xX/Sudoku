package Vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class Tablero extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Color ColorCasilla = Color.white;
	
	private JButton[][] tablero;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tablero frame = new Tablero(9);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Tablero(int dimension) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 514, 452);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		this.tablero = new JButton[dimension][dimension];
		
		inicializarVistaTablero(dimension);

	}
	
	public void inicializarVistaTablero(int dimension) {
		removeAll();
		
		for (int i = 0; i < dimension; i++) {
			for (int j = 0; j < dimension; j++) {
				JButton casilla = new JButton();
				casilla.setBackground(ColorCasilla);
                casilla.setName(i + "," + j);
                casilla.setBorder(new LineBorder(Color.BLACK, 1));
                tablero[i][j] = casilla;
                add(casilla);
			}
		}
		revalidate(); 
        repaint();
	}

}
