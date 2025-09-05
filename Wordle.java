import javax.swing.*; 
import java.awt.*;
public class Wordle 
{
	
	private String answer;
	
	public Wordle ()
	{
		String [] list = new String []{"YOUTH", "BEANS", "MANOR","SNOWY", "CREPT", "ADIEU",
	"YIELD", "FARCE", "GECKO", "TIPSY", "ZEBRA"};
		int num = (int) ((Math.random()*list.length));
		answer = list[num];
	}
	public boolean result (JTextField ans [])
	{
		for (int i = 0 ; i < answer.length();i++)
		{
			if (!(ans[i].getText().equals(answer.substring(i, i+1))))
			{
				return false;
			}
		}
		
		
		return true;
	}
	public boolean dups (JTextField ans [])
	{
		for (int i = 0;i < ans.length;i++)
		{
			for (int c = i+1; c < ans.length;c++)
			{
				if (ans[i].getText().equals(ans[c].getText()))
				{
					return true;
				}
			}
		}
		
		return false;
	}
	public void boxColor(JTextField ans [])
	{
		
		for (int i = 0; i < ans.length;i++)
		{
			ans[i].setBackground(Color.GRAY);
			for (int y = 0; y < answer.length();y++)
			{
				
				if (y == i && ans[i].getText().equals(answer.substring(y,y+1)))
				{
					ans[i].setBackground(Color.GREEN);
				}
				else if (ans[i].getText().equals(answer.substring(y,y+1)))
				{
					ans[i].setBackground(Color.YELLOW);
				}
				
			}
			
		}
		
		
	}
	public String getWord()
	{
		return answer;
	}
	

}
