import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HowToJWord extends JFrame implements ActionListener
{
	/**
	 * Constructor
	 */
	public HowToJWord ()
	{
		this.setTitle("How To JWord");
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setSize(new Dimension(475, 250));
		this.setLocationRelativeTo(null);
		this.setLayout(new GridLayout(0,1));
		this.setVisible(true);
		
		String[] instructions = {
				"            How to JWord:",
				"- Guess a five letter word and press ENTER",
				"- Letters that turn green are in the right place!",
				"- Letters that turn yellow are in the word but in the wrong place",
				"- Letters that turn grey are not in the word, and you cannot use those again",
				"- Guess the word in six attempts or less!"
		};
		
		for (String inst : instructions)
		{
			String labeltxt = "    " + inst;
			this.add(new JLabel(labeltxt));
		}
		
		JButton start = new JButton("Let's Play");
		start.addActionListener(this);
		add(start);
	}
	
	// actionPerformed will just close this How-To window
	public void actionPerformed (ActionEvent ae)
	{
		dispose();
	}
}