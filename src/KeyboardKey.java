import javax.swing.*;

public class KeyboardKey extends JButton
{
	private String c;
	
	/**
	 * Constructor
	 * @param c The letter for this key to store and type
	 */
	public KeyboardKey (String c)
	{
		this.c = c;
		this.setText(this.c);
		this.setActionCommand(this.c);
	}
	
	// Getter method
	public String c () {return c;}
}