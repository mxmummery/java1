import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.TreeMap;

public class WordlePanel extends JPanel
{
	private ArrayList<ArrayList<WordleBox>> rows;
	private int activeRowNum;
	private JWord jword; // Will be used to interact back with the main JFrame
	
	private GridBagConstraints c;
	
	/**
	 * Constructor
	 * @param jword The JWord frame object that this WordlePanel is part of
	 */
	public WordlePanel (JWord jword)
	{
		this.jword = jword;
		
		this.setMinimumSize(new Dimension(500, 400));
		this.setBackground(new Color(125, 240, 180));
		this.setLayout(new GridBagLayout());
		c = new GridBagConstraints();
		c.insets = new Insets(5, 5, 5, 5); // Margin for between components
		
		c.gridx = 0;
		c.gridwidth = 5;
		c.gridy = 0;
		this.add(new JLabel("Doin' me a Wordle"), c);
		
		rows = new ArrayList<>();
		rows.add(new ArrayList<>());
		activeRowNum = 0;
		
		c.gridwidth = 1;
		c.gridy = 1;
		// Create the first row - new rows will be added as wrong guesses are made
		for (int i = 0; i < 5; i++)
		{
			c.gridx = i;
			rows.get(0).add(new WordleBox());
			this.add(rows.get(0).get(i), c);
		}
	}
	
	/**
	 * Add a letter to the active row, as part of the current guess
	 * @param letter The letter to add to the active row
	 */
	public void addLetter (String letter)
	{
		jword.getMsg().setText("");
		for (WordleBox wb : rows.get(activeRowNum))
		{
			if (wb.c().equals(""))
			{
				wb.c(letter.toUpperCase());
				break;
			}
		}
	}
	
	/**
	 * Delete the last letter in the current guess
	 */
	public void backspace ()
	{
		jword.getMsg().setText(""); // Clear the msg label
		
		ArrayList<WordleBox> activeRow = rows.get(activeRowNum);
		int lastOccupied = - 1;
		for (int i = 0; i < 5; i++)
		{
			if (activeRow.get(i).c().equals("")) break;
			else lastOccupied = i;
		}
		
		if (lastOccupied != - 1)
		{
			activeRow.get(lastOccupied).c("");
		}
	}
	
	/**
	 * Submit the current guess, checking if it is the correct word, or which letters are in the right or wrong places
	 */
	public void submit ()
	{
		ArrayList<WordleBox> activeRow = rows.get(activeRowNum);
		if (activeRow.get(4).c().equals("")) // If the 5th box is empty, there is not a 5 letter word in the active row
		{
			jword.getMsg().setText("Fill the word!");
		}
		else // A 5-letter word is there, time to check it!
		{
			String word = "";
			// Iterate over the active row to form the word
			for (WordleBox wb : activeRow)
			{
				word += wb.c();
			}
			word = word.toLowerCase(); // Use lower case to compare with the word list
			
			if (! Main.dictionary.contains(word)) // If the word is not a real word, it cannot be valid
			{
				jword.getMsg().setText("Not a valid word!");
			}
			else // Valid word, time to check if it's correct!
			{
				TreeMap<String, Integer> found = new TreeMap<>();
				TreeMap<String, Integer> count = jword.getLetterCount();
				int correct = 0;
				
				for (int i = 0; i < 5; i++)
				{
					String s = String.valueOf(word.charAt(i)); // Store current letter as string - used in Map
					if (word.charAt(i) == jword.getTarget().charAt(i)) // Direct hit if same character
					{
						if (found.containsKey(s)) found.put(s, found.get(s) + 1);
						else found.put(s, 1);
						
						activeRow.get(i).setBackground(new Color(20, 169, 20));
						changeKey(activeRow.get(i), "GREEN");
						correct++;
					}
				}
				
				if (correct != 5) // If word not guessed yet - check for letters in the wrong position
				{
					for (int i = 0; i < 5; i++)
					{
						String s = String.valueOf(word.charAt(i)); // Store current letter as string - used in Map
						
						for (int j = 0; j < 5; j++)
						{
							// If i == j or space j is already green, that letter has already been checked - don't count it twice
							if (i == j || activeRow.get(i).getBackground().equals(new Color(20, 169, 20))) continue;
							if (word.charAt(i) == jword.getTarget().charAt(j))
							{
								if (found.containsKey(s)) found.put(s, found.get(s) + 1);
								else found.put(s, 1);
								
								if (found.get(s) <= count.get(s))
								{
									activeRow.get(i).setBackground(new Color(169, 169, 35));
									changeKey(activeRow.get(i), "YELLOW");
								}
								break;
							}
						}
					}
				}
				
				if (correct != 5 && activeRowNum < 5) // If the word was not guessed and FEWER THAN 6 attempts have been made - new row
				{
					// Create a new row
					greyOutOldRow();
					activeRowNum ++;
					c.gridy = activeRowNum + 1;
					ArrayList<WordleBox> newRow = new ArrayList<>();
					for (int i = 0; i < 5; i++)
					{
						c.gridx = i;
						WordleBox newBox = new WordleBox();
						newRow.add(newBox);
						this.add(newBox, c);
					}
					rows.add(newRow);
					this.revalidate(); // Update the display
				}
				else if (correct != 5) // If the word is not guessed and 6 attempts have been made - game over
				{
					greyOutOldRow();
					jword.getMsg().setText(jword.getTarget().toUpperCase());
					jword.getJStats().updateStats(false, 6);
				}
				else
				{
					jword.getMsg().setText("Well done!");
					jword.getJStats().updateStats(true, activeRowNum + 1);
				}
			}
		}
	}
	
	/**
	 * Deactivate the old row, filling any uncoloured boxes in grey to indicate wrong guesses
	 */
	public void greyOutOldRow ()
	{
		ArrayList<WordleBox> activeRow = rows.get(activeRowNum);
		activeRow.forEach(box ->
		{
			Color c = new Color(200, 200, 200);
			if (box.getBackground().equals(c))
			{
				box.setBackground(new Color(145, 145, 145));
				if (! jword.getLetterCount().containsKey(box.c().toLowerCase())) // If the letter definitely is not in the word - allows for duplicate tries
				{
					// Grey out and disable key
					changeKey(box, "GREY");
				}
			}
		});
	}
	
	/**
	 * Change the colour of a keyboard key
	 * @param box The box Component containing the letter of the key to deactivate
	 * @param colour The colour to change the key to, either "GREEN", "YELLOW", "GREY"
	 */
	public void changeKey (WordleBox box, String colour)
	{
		KeyboardKey key = jword.getKey(box.c());
		if (key != null && ! key.getBackground().equals(new Color(20, 169, 20)))
		{
			switch (colour)
			{
				case "GREEN" -> key.setBackground(new Color(20, 169, 20));
				case "YELLOW" -> key.setBackground(new Color(169, 169, 35));
				case "GREY" ->
				{
					key.setEnabled(false);
					jword.outLetter(box.c());
				}
			}
		}
	}
}