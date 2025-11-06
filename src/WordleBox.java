import javax.swing.*;
import java.awt.*;

public class WordleBox extends JPanel
{
	private String c;
	private JLabel label;
	
	/**
	 * Constructor
	 */
	public WordleBox ()
	{
		c = "";
		label = new JLabel();
		this.setPreferredSize(new Dimension(50, 50));
		//		this.setBackground(new Color(145, 145, 145));
		this.setBackground(new Color(200, 200, 200));
		
		this.add(label);
		label.setText(c);
	}
	
	// Getter and setter for c
	public String c () {return c;}
	
	public void c (String c)
	{
		this.c = c;
		label.setText(this.c);
	}
}