
package roni;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Anu extends JFrame implements ActionListener{

	JFrame actualWindow;
	JPanel resultPanel,buttonPanel,infoPanel;
	JTextField resultTxt;
	JButton btn_digits[]=new JButton[10];
	JButton btn_plus,btn_minus,btn_mul,btn_div,btn_equal,btn_dot,btn_clear;
	char eventFrom;
	JLabel expression,settitle,apptitle;
	double oparand_1=0,operand_2=0;
	String operator="=";
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Anu roh = new Anu();
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	
	public Anu() {
		Font txtFont=new Font("SansSerif",Font.BOLD,20);
		Font titleFont=new Font("SansSerif",Font.BOLD,25);
		Font expressionFont=new Font("SansSerif",Font.BOLD,15);
		Font buttonFont=new Font("SansSerif",Font.BOLD,20);
		
		actualWindow=new JFrame("calculater");
		resultPanel=new JPanel();
		buttonPanel=new JPanel();
		infoPanel=new JPanel();
		resultPanel.setBounds(0,0,380,200);
		buttonPanel.setBounds(0,128,390,350);
		infoPanel.setBounds(0,480,380,200);
		buttonPanel.setBackground(Color.BLUE);
		resultPanel.setBackground(Color.yellow);
		infoPanel.setBackground(Color.RED);
		
		actualWindow.setLayout(new GridLayout(3,1));
		buttonPanel.setLayout(new GridLayout(4,4));
		infoPanel.setLayout(new GridLayout(3,3));
		actualWindow.setResizable(false);
		
		settitle=new JLabel("adonai calculator");
		settitle.setHorizontalAlignment(SwingConstants.CENTER);
		settitle.setFont(expressionFont);
		settitle.setForeground(Color.blue);
		apptitle=new JLabel("anu calculator");
		apptitle.setFont(titleFont);
		expression=new JLabel("expresion show here");
		expression.setFont(expressionFont);
		
		resultTxt=new JTextField(20);
		resultTxt.setBorder(null);
		resultTxt.setPreferredSize(new Dimension(15,50));
		resultTxt.setFont(txtFont);
		resultTxt.setHorizontalAlignment(SwingConstants.CENTER);
		
		for(int i=0;i<10;i++) 
		{
			btn_digits[i]=new JButton(""+i);
			btn_digits[i].setFont(buttonFont);
			btn_digits[i].addActionListener(this);
		}
		
		for(int i=0;i<10;i++)
		{
			buttonPanel.add(btn_digits[i]);
		}
		
		btn_plus=new JButton("+");
		btn_plus.addActionListener(this);
		btn_minus=new JButton("-");
		btn_minus.addActionListener(this);
		btn_div=new JButton("/");
		btn_div.addActionListener(this);
		btn_mul=new JButton("*");
		btn_mul.addActionListener(this);
		btn_dot=new JButton(".");
		btn_dot.addActionListener(this);
		btn_equal=new JButton("=");
		btn_equal.addActionListener(this);
		btn_clear=new JButton("clear");
		btn_clear.addActionListener(this);
		
		resultPanel.add(apptitle);
		resultPanel.add(resultTxt);
		resultPanel.add(expression);
		
		buttonPanel.add(btn_plus);
		btn_plus.setFont(buttonFont);
		buttonPanel.add(btn_minus);
		btn_minus.setFont(buttonFont);
		buttonPanel.add(btn_div);
		btn_div.setFont(buttonFont);
		buttonPanel.add(btn_mul);
		btn_mul.setFont(buttonFont);
		buttonPanel.add(btn_dot);
		btn_dot.setFont(buttonFont);
		buttonPanel.add(btn_equal);
		btn_equal.setFont(buttonFont);
		infoPanel.add(btn_clear);
		infoPanel.add(settitle);
		
		actualWindow.add(infoPanel);
		actualWindow.add(buttonPanel);
		actualWindow.add(resultPanel);
		actualWindow.setLayout(null);
		actualWindow.setSize(400,700);
		actualWindow.setVisible(true);

	}
	@Override
	public void actionPerformed(ActionEvent e) {
			eventFrom=e.getActionCommand().charAt(0);
			String buildNumber;                            
			if(Character.isDigit(eventFrom))
			{
				buildNumber=resultTxt.getText()+eventFrom;
				resultTxt.setText(buildNumber);
			}
			else if (e.getActionCommand()==".")
			{
				buildNumber=resultTxt.getText()+eventFrom;
				resultTxt.setText(buildNumber);
			}
			else if (eventFrom!='=')
			{
				oparand_1=Double.parseDouble(resultTxt.getText());
				operator=e.getActionCommand();
				expression.setText(oparand_1+""+operator);
				resultTxt.setText("");
			}
			else if (e.getActionCommand()=="clear") {
					resultTxt.setText("");
			}
			else
			{
				operand_2=Double.parseDouble(resultTxt.getText());
				expression.setText(expression.getText()+""+operand_2);
			
				switch (operator) 
				{
					case "+": resultTxt.setText(""+(oparand_1+operand_2));break;
					case "-": resultTxt.setText(""+(oparand_1-operand_2));break;
					case "*": resultTxt.setText(""+(oparand_1*operand_2));break;
					case "/": 
						try {
							if(operand_2==0)
								throw new ArithmeticException();
							resultTxt.setText(""+(oparand_1/operand_2));break;
							
						} catch (ArithmeticException ae) {
							JOptionPane.showMessageDialog(actualWindow,"divison cannoit zero");
						}
						
					
				}
			}
			
	}

}