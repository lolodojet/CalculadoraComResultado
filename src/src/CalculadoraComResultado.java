package src;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;

public class CalculadoraComResultado {

	private JFrame JanelaPrincipal;
	private JTextField txtFNumero1;
	private JTextField txtFNumero2;
	private JTextField txtFResultado;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CalculadoraComResultado window = new CalculadoraComResultado();
					window.JanelaPrincipal.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public CalculadoraComResultado() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		JanelaPrincipal = new JFrame();
		JanelaPrincipal.setResizable(false);
		JanelaPrincipal.setBounds(100, 100, 450, 300);
		JanelaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JanelaPrincipal.getContentPane().setLayout(null);
		
		JLabel lblNumero1 = new JLabel("Número 1:");
		lblNumero1.setBounds(20, 11, 75, 14);
		JanelaPrincipal.getContentPane().add(lblNumero1);
		
		JLabel lblNumero2 = new JLabel("Número 2:");
		lblNumero2.setBounds(20, 51, 63, 14);
		JanelaPrincipal.getContentPane().add(lblNumero2);
		
		JLabel lblResultado = new JLabel("Resultado da Soma");
		lblResultado.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblResultado.setBounds(20, 136, 170, 14);
		JanelaPrincipal.getContentPane().add(lblResultado);
		
		txtFNumero1 = new JTextField();
		txtFNumero1.setBounds(93, 8, 112, 20);
		JanelaPrincipal.getContentPane().add(txtFNumero1);
		txtFNumero1.setColumns(10);
		
		txtFNumero2 = new JTextField();
		txtFNumero2.setColumns(10);
		txtFNumero2.setBounds(93, 48, 112, 20);
		JanelaPrincipal.getContentPane().add(txtFNumero2);
		
		txtFResultado = new JTextField();
		txtFResultado.setFont(new Font("Tahoma", Font.BOLD, 17));
		txtFResultado.setForeground(new Color(255, 0, 0));
		txtFResultado.setColumns(10);
		txtFResultado.setBounds(84, 164, 124, 55);
		JanelaPrincipal.getContentPane().add(txtFResultado);
		
		JButton btnSoma = new JButton("SOMA");
		btnSoma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				float num1 = Float.parseFloat(txtFNumero1.getText());
				float num2 = Float.parseFloat(txtFNumero2.getText());
				float soma = num1 + num2;
				String resultado = String.valueOf(soma);
				
				lblResultado.setText("Resultado da Soma");
				txtFResultado.setText(resultado);
			}
		});
		btnSoma.setBounds(298, 7, 108, 23);
		JanelaPrincipal.getContentPane().add(btnSoma);
		
		JButton btnSubtrai = new JButton("SUBTRAI");
		btnSubtrai.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				float num1 = Float.parseFloat(txtFNumero1.getText());
				float num2 = Float.parseFloat(txtFNumero2.getText());
				float subtrai = num1 - num2;
				String resultado = String.valueOf(subtrai);
				
				lblResultado.setText("Resultado da Subtração");
				txtFResultado.setText(resultado);
			}
		});
		btnSubtrai.setBounds(298, 35, 108, 23);
		JanelaPrincipal.getContentPane().add(btnSubtrai);
		
		JButton btnMultiplica = new JButton("MULTIPLICA");
		btnMultiplica.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				float num1 = Float.parseFloat(txtFNumero1.getText());
				float num2 = Float.parseFloat(txtFNumero2.getText());
				float multiplica = num1 * num2;
				String resultado = String.valueOf(multiplica);
				
				lblResultado.setText("Resultado da Multiplicação");
				txtFResultado.setText(resultado);
			}
		});
		btnMultiplica.setBounds(298, 72, 108, 23);
		JanelaPrincipal.getContentPane().add(btnMultiplica);
		
		JButton btnDivide = new JButton("DIVIDE");
		btnDivide.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				float num1 = Float.parseFloat(txtFNumero1.getText());
				float num2 = Float.parseFloat(txtFNumero2.getText());
				float divide = num1 / num2;
				String resultado = String.valueOf(divide);
				
				lblResultado.setText("Resultado da Divisão");
				txtFResultado.setText(resultado);
			}
		});
		btnDivide.setBounds(298, 104, 108, 23);
		JanelaPrincipal.getContentPane().add(btnDivide);
		
		JButton btnLimpa = new JButton("LIMPA");
		btnLimpa.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		
				lblResultado.setText("LIMPO");
				txtFNumero2.setText(null);
				txtFNumero1.setText(null);
				txtFResultado.setText(null);
			}
		});
		btnLimpa.setBounds(298, 133, 108, 23);
		JanelaPrincipal.getContentPane().add(btnLimpa);
		
		JButton btnSair = new JButton("SAIR");
		btnSair.setForeground(new Color(0, 0, 0));
		btnSair.setFont(new Font("Serif", Font.ITALIC, 16));
		btnSair.setBackground(new Color(240, 128, 128));
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				System.exit(0);
			}
		});
		btnSair.setBounds(298, 175, 108, 38);
		JanelaPrincipal.getContentPane().add(btnSair);
	}

}
