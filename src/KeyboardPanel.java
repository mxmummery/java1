import javax.swing.*;
import java.awt.*;

public class KeyboardPanel extends JPanel
{
	private JWord jword;
	
	/**
	 * Constructor
	 * @param jword The JWord frame that contains this keyboard
	 */
	public KeyboardPanel (JWord jword)
	{
		this.jword = jword;
		
		this.setMinimumSize(new Dimension(500, 175));
		this.setBackground(new Color(255, 0, 0));
		
		this.setLayout(new FlowLayout());
		
		String[] keyboardRows = {"QWERTYUIOP", "ASDFGHJKL", "ZXCVBNM"};
		JPanel keyrow;
		for (String row : keyboardRows)
		{
			keyrow = new JPanel();
			keyrow.setLayout(new FlowLayout());
			for (int i = 0; i < row.length(); i ++)
			{
				String s = String.valueOf(row.charAt(i));
				KeyboardKey key = new KeyboardKey(s);
				key.addActionListener(jword);
				keyrow.add(key);
			}
			this.add(keyrow);
		}
		
		keyrow = new JPanel(); // Separate row of keys for backspace and enter
		KeyboardKey enter = new KeyboardKey("ENTER");
		enter.addActionListener(jword);
		keyrow.add(enter);
		
		KeyboardKey back = new KeyboardKey("DELETE");
		back.addActionListener(jword);
		keyrow.add(back);
		
		this.add(keyrow);
	}
}