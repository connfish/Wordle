import javax.swing.*; 
import java.awt.*;
public class Main
{

public static void main(String[] args) 
	{
		JFrame frame = new JFrame();
		frame.setTitle("Wordle");
		frame.setSize(500, 500);
		frame.setLocation(300, 200);
		
		JPanel backPanel = new JPanel ();
		backPanel.setBackground(Color.YELLOW);
		frame.add(backPanel);
		JPanel borderPanelS = new JPanel();
		borderPanelS.setBackground(Color.GREEN);
		frame.add(borderPanelS, BorderLayout.SOUTH);	
		JLabel wordleTitle = new JLabel("WORDLE");
		JPanel borderPanelN = new JPanel();
		borderPanelN.setBackground(Color.GREEN);
		frame.add(borderPanelN, BorderLayout.NORTH);
		borderPanelN.add(wordleTitle,BorderLayout.CENTER);
		JButton play = new JButton ("PLAY AGAIN");
		play.setOpaque(true);
		frame.add(play,BorderLayout.SOUTH );
		JPanel topPanel = new MyJPanel(play);
		frame.add(topPanel);
		
		
		
		
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}



}