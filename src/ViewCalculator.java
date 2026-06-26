import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ViewCalculator extends JFrame {

	public ViewCalculator() {
		setTitle("Basic Calculator");
		
		setSize(450,300);
		
		setLocationRelativeTo(null);
		
		add(new CalculatorPanel());
		
		setVisible(true);
	}
	
}

class CalculatorPanel extends JPanel{
	
	public CalculatorPanel() {
		
		setLayout(new BorderLayout());
		
		this.generateScreen();
		
		numbersPanel = new JPanel();
		
		numbersPanel.setLayout(new GridLayout(4,4));
		
		putButton("7");
		putButton("8");
		putButton("9");
		putButton("x");
		
		putButton("4");
		putButton("5");
		putButton("6");
		putButton("-");

		putButton("1");
		putButton("2");
		putButton("3");
		putButton("+");

		putButton("0");
		putButton(",");
		putButton("=");
		putButton("");

		
		add(numbersPanel, BorderLayout.CENTER);
		

	}
	
	
	private void generateScreen() {
		
		resultField = new JTextField("0");
				
		resultField.setFont(new Font("Arial", Font.BOLD, 25));
		
		resultField.setHorizontalAlignment(JTextField.RIGHT);
		
		resultField.setEditable(false);

		resultField.setFocusable(false);
		
		this.add(resultField, BorderLayout.NORTH);
	}
	
	private void putButton(String textoBoton){
		
		JButton boton = new JButton(textoBoton);
		
		numbersPanel.add(boton);
		
		
	}
	
	private JTextField resultField;
	private JPanel numbersPanel;
	
}
