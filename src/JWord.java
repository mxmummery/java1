import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.TreeMap;

public class JWord extends JFrame implements ActionListener, KeyListener
{
	private WordlePanel wordlePanel;
	private KeyboardPanel keyboard;
	private JLabel msg;
	
	private String target;
	private TreeMap<String, Integer> lettercount;
	
	private JButton statsToggleButton;
	
	private JStats jstats;
	private String outLetters; // Letters that are not in the word - tried before and found wrong
	
	/**
	 * Constructor
	 * @param target The word to store, for the user to guess
	 * @param HowTo true if the how-to window should be displayed, false otherwise
	 * @param showStats true if the stats window should be displayed, false otherwise
	 */
	public JWord (String target, boolean HowTo, boolean showStats)
	{
		this.target = target;
		lettercount = new TreeMap<>();
		jstats = new JStats(this, showStats);
		
		outLetters = "";
		
		for (String s : target.split(""))
		{
			if (lettercount.containsKey(s)) lettercount.put(s, lettercount.get(s) + 1);
			else lettercount.put(s, 1);
		}
		
		this.setTitle("JWord");
		this.setMinimumSize(new Dimension(500, 680));
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null); // Start window in center of screen
		this.setVisible(true);
		this.setFocusable(true);
		this.setIconImage(new ImageIcon("JWord.png").getImage());
		
		
		this.setLayout(new GridBagLayout());
		GridBagConstraints c = new GridBagConstraints();
		
		c.gridy = 0;
		wordlePanel = new WordlePanel(this);
		this.add(wordlePanel, c);
		
		msg = new JLabel();
		c.gridy = 1;
		this.add(msg, c);
		
		c.gridy = 2;
		keyboard = new KeyboardPanel(this);
		this.add(keyboard, c);
		
		c.gridy = 3;
		JButton restartButton = new JButton("Restart");
		restartButton.setActionCommand("RESTART");
		restartButton.addActionListener(this);
		this.add(restartButton, c);
		
		c.gridy = 4;
		statsToggleButton = new JButton((showStats ? "Close" : "Open") + " Stats Window");
		statsToggleButton.setActionCommand("STATS");
		statsToggleButton.addActionListener(this);
		this.add(statsToggleButton, c);
		
		this.addKeyListener(this);
		
		if (HowTo) new HowToJWord();
	}
	
	/**
	 * Find a key in the keyboard panel
	 * @param letter The letter to search for in the keyboard
	 * @return The keyboard key with the letter given
	 */
	public KeyboardKey getKey (String letter)
	{
		JPanel jp;
		for (Component c : keyboard.getComponents())
		{
			jp = (JPanel) c;
			if (jp.getComponents().length > 2)
			{
				KeyboardKey key;
				for (Component c1 : jp.getComponents())
				{
					key = (KeyboardKey) c1;
					if (key.c().equalsIgnoreCase(letter)) return key;
				}
			}
		}
		return null;
	}
	
	/**
	 * Block a letter from being used again from the keyboard input
	 * @param l The letter to block
	 */
	public void outLetter (String l)
	{
		if (! outLetters.contains(l)) outLetters += l;
	}
	
	public void actionPerformed (ActionEvent ae)
	{
		switch (ae.getActionCommand())
		{
			case "RESTART" ->
			{
				// If there is a stats window open, close it
				if (jstats.getStatsState()) jstats.getStatsWindow().dispose();
				// Close this JWord but open a new one with a new target
				SwingUtilities.invokeLater(() -> new JWord(Main.getTarget(), false, jstats.getStatsState()));
				dispose();
			}
			case "DELETE" -> wordlePanel.backspace();
			case "ENTER" -> wordlePanel.submit();
			case "STATS" -> jstats.toggleStatsWindow();
			default -> wordlePanel.addLetter(ae.getActionCommand());
		}
		this.requestFocus(); // Keep the focus on this JWord so that the keyboard interaction still works
	}
	
	public void keyTyped (KeyEvent ke)
	{
		// Do nothing - empty KeyListener method
	}
	public void keyPressed (KeyEvent ke)
	{
		// Do nothing - empty KeyListener method
	}
	public void keyReleased (KeyEvent ke)
	{
		// If a letter is pressed
		if (ke.getKeyCode() >= 65 && ke.getKeyCode() <= 90)
		{
			if (! outLetters.contains(String.valueOf(ke.getKeyChar()).toUpperCase()))
			{
				wordlePanel.addLetter(String.valueOf(ke.getKeyChar()));
			}
		}
		else if (ke.getKeyCode() == 10) // If enter pressed
		{
			wordlePanel.submit();
		}
		else if (ke.getKeyCode() == 8) // If backspace pressed
		{
			wordlePanel.backspace();
		}
		this.requestFocus(); // Make this JWord the focused on thing again
	}
	
	// Getter methods
	public JLabel getMsg () {return msg;}
	public String getTarget () {return target;}
	public TreeMap<String, Integer> getLetterCount () {return lettercount;}
	public JButton getStatsToggleButton () {return statsToggleButton;}
	public JStats getJStats () {return jstats;}
}