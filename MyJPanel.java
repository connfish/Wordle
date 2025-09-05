import javax.swing.*; 
import java.awt.*;
import java.awt.event.*;
import java.io.*; 
import java.util.*; 
public class MyJPanel extends JPanel implements ActionListener, KeyListener
{
	private JTextField textFields [][];
	private Wordle wordle;
	
	private int row;
	private int col;
	private JButton play;
	
	public MyJPanel(JButton playGame)
	{
		setLayout(new GridLayout (6, 5));
		textFields = new JTextField [6][5];
	
		for(int r = 0; r < 6;r++)
			for(int c= 0; c < 5; c++)
			{
				add(textFields[r][c] = new JTextField());
				textFields[r][c].setHorizontalAlignment(JTextField.CENTER);
				textFields[r][c].addKeyListener(this);
			}
		row = 0;
		col = 0;
		playGame.addActionListener(this);
		wordle = new Wordle();
	}
	
	public void actionPerformed(ActionEvent e)
	{
		String text = e.getActionCommand();
		if (text.equals("PLAY AGAIN"))
		{
			wordle = new Wordle();
			for (int r = 0 ; r < textFields.length;r++)
			{
				for (int c= 0; c < textFields[0].length;c++)
				{
					textFields[r][c].setBackground(Color.WHITE);
					textFields[r][c].setText("");
					row = 0;
					col =0;
				}
			}
		}
	}
	public void keyReleased (KeyEvent e)
	{
		
	
		String input = e.getKeyText(e.getKeyCode());
		
		String compareAlph = "abcdefghijklmnopqrstuvwxyz";
		String changeAlph = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		
	
			
		if (input.equals("Enter"))// fully works
		{
			
			if(textFields[row][textFields[0].length-1].getText().equals(""))
			{
				JFrame notFin = new JFrame ();
				JOptionPane.showMessageDialog(notFin, "Finish typing the word!");
				
			}
			else if (wordle.dups(textFields[row]))
			{
				JFrame duplicate = new JFrame ();
				JOptionPane.showMessageDialog(duplicate, "NO REPEATS ALLOWED!");
				for (int i =  textFields[row].length-1; i >= 0; i--)
				{
					textFields[row][i].setText("");
					
				}
				col = 0;
				textFields[row][col].requestFocus();
			}
			else if (wordle.result(textFields[row]))
			{
				wordle.boxColor(textFields[row]);
				JFrame won = new JFrame ();
				JOptionPane.showMessageDialog(won, "YOU WON!");
			}
			else if (row == textFields.length-1 && !(wordle.result(textFields[row])))
			{
				wordle.boxColor(textFields[row]);
				JFrame loss = new JFrame ();
				JOptionPane.showMessageDialog(loss, "Game Over! The word was: "+ wordle.getWord());
			}
			else if (col == textFields[0].length-1)
			{
				wordle.boxColor(textFields[row]);
				row++;
				col = 0;
				textFields[row][col].requestFocus();
			}
			
			
		}
		else if (input.equals("Backspace"))
		{
			
			/*
			if (col >= 0)
			{
				textFields[row][col].requestFocus();
				textFields[row][col].setText("");
				col--;
			}
			if ( col < 0)
				col = 0;
			*/
			
			String word = "";
			if (col != 0)
			{
				for (int i =0;i <= col; i++)
				{
					word += textFields[row][i].getText();
				}
				word = word.substring(0,col);
				System.out.println(word+" "+ word.length());
				textFields[row][word.length()].requestFocus();
				col = word.length();
				
				textFields[row][word.length()].requestFocus();
				textFields[row][word.length()].setText("");
				
			}
			else
			{
				textFields[row][0].requestFocus();
				textFields[row][0].setText("");
				col=0;
			}
			 
		}
		else if (compareAlph.indexOf(textFields[row][col].getText()) > -1) 
		{
			String letter = textFields[row][col].getText();
			
			for (int i = 0;  i < changeAlph.length(); i++)
			{
				if (textFields[row][col].getText().equals(compareAlph.substring(i, i+1)))
					textFields[row][col].setText(changeAlph.substring(i,i+1));
			}
			if (col != textFields[0].length-1)
			{
				col++;
				textFields[row][col].requestFocus();
			}
			if (col == textFields[0].length )
			{
				System.out.println("In if");
				textFields[row][textFields[0].length-1].setText(letter);
				
			}
		
		}	
	
	}
	public void keyPressed(KeyEvent e)
	{
		
	}
	public void keyTyped(KeyEvent e) 
	{
		
	}


}

