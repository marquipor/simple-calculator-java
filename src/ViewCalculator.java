import java.awt.BorderLayout;

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.*;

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
	
	private JTextField resultField;
	
	private JPanel numbersPanel;
	
	private boolean comienzo; 
	
	public CalculatorPanel() {
		
		comienzo = true;
		
		setLayout(new BorderLayout());
		
		this.generateScreen();
		
		numbersPanel = new JPanel();
		
		numbersPanel.setLayout(new GridLayout(4,4));
		
		AddNumber addNumberToScreen = new AddNumber();
		
		AddOperation operationAction = new AddOperation();
		
		putButton("7", addNumberToScreen);
		putButton("8", addNumberToScreen);
		putButton("9", addNumberToScreen);
		putButton("x", operationAction);
		
		putButton("4", addNumberToScreen);
		putButton("5", addNumberToScreen);
		putButton("6", addNumberToScreen);
		putButton("-", operationAction);

		putButton("1", addNumberToScreen);
		putButton("2", addNumberToScreen);
		putButton("3", addNumberToScreen);
		putButton("+", operationAction);

		putButton("0", addNumberToScreen);
		putButton(",", addNumberToScreen);
		putButton("=", addNumberToScreen);
		putButton("", operationAction);

		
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
	
	private void putButton(String textoBoton, ActionListener action){
		
		JButton boton = new JButton(textoBoton);
		
		boton.addActionListener(action);
		
		numbersPanel.add(boton);
		
		
	}
	
	
	private class AddNumber implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {

			String entrada = e.getActionCommand();
		
			if(comienzo) {
				resultField.setText(entrada);
				comienzo=false;
			} else {
				resultField.setText(resultField.getText()+entrada);
			}
			
		}
	}
	
	private class AddOperation implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			
		}}
}

