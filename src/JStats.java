import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class JStats
{
	private JWord jword;
	private JStatsWindow statsWindow;
	
	// Statistics data
	private int gamesPlayed;
	private int wins;
	private int streak;
	private double winPercentage;
	private int[] guessesIn;
	private double averageGuesses;
	
	/**
	 * Constructor
	 * @param jword The JWord frame associated with this stats object
	 * @param showStats true to show stats window on construction, false otherwise
	 */
	public JStats (JWord jword, boolean showStats)
	{
		this.jword = jword;
		statsWindow = null; // Start with no stats window
		
		try
		{
			Scanner file = new Scanner(new File("JStats.txt"));
			// First four lines are for games played, wins, streak and win %
			gamesPlayed = Integer.parseInt(file.nextLine().split(": ")[1]);
			wins = Integer.parseInt(file.nextLine().split(": ")[1]);
			streak = Integer.parseInt(file.nextLine().split(": ")[1]);
			winPercentage = Double.parseDouble(file.nextLine().split(": ")[1]);
			
			// Remaining lines are for guesses in each number, e.g. words guessed in 1 attempt, 2 attempts, 3, etc.
			guessesIn = new int[6];
			int in = 0;
			String line;
			while (file.hasNextLine())
			{
				line = file.nextLine();
				guessesIn[in] = Integer.parseInt(line.split(": ")[1]);
				in ++;
			}
			
			// Calculate average
			if (gamesPlayed != 0)
			{
				double totalGuesses = 0; // Using double so that average can be a double (keep division in floating-point context)
				for (int i = 0; i < 6; i++)
				{
					totalGuesses += (i + 1);
				}
				averageGuesses = totalGuesses / gamesPlayed;
			}
		}
		catch (FileNotFoundException | NumberFormatException e)
		{
			e.printStackTrace();
			gamesPlayed = 0;
			wins = 0;
			streak = 0;
			winPercentage = 0;
			guessesIn = new int[] {0, 0, 0, 0, 0, 0};
			averageGuesses = 0;
		}
		
		if (showStats) statsWindow = new JStatsWindow(this);
	}
	
	/**
	 * Update the contents of the data in this object
	 * @param win true if the word was guessed successfully, false otherwise
	 * @param guesses The number of guesses that were made before successfully guessing the word
	 */
	public void updateStats (boolean win, int guesses)
	{
		gamesPlayed ++;
		if (win)
		{
			wins++;
			streak ++;
			guessesIn[guesses - 1] ++;
			
			double totalGuesses = 0; // Using double so that average can be a double (keep division in floating-point context)
			for (int i = 0; i < 6; i++)
			{
				totalGuesses += (i + 1);
			}
			averageGuesses = totalGuesses / gamesPlayed;
		}
		winPercentage = wins / (double) gamesPlayed * 100;
		writeStatsToFile();
	}
	
	/**
	 * Write the new stats back to JStats.txt
	 */
	public void writeStatsToFile ()
	{
		try
		{
			FileWriter fw = new FileWriter("JStats.txt");
			fw.write("Games Played: " + gamesPlayed);
			fw.write("\n");
			fw.write("Wins: " + wins);
			fw.write("\n");
			fw.write("Streak: " + streak);
			fw.write("\n");
			fw.write("Win %: " + winPercentage);
			fw.write("\n");
			fw.write("1 Guess: " + guessesIn[0]);
			fw.write("\n");
			fw.write("2 Guesses: " + guessesIn[1]);
			fw.write("\n");
			fw.write("3 Guesses: " + guessesIn[2]);
			fw.write("\n");
			fw.write("4 Guesses: " + guessesIn[3]);
			fw.write("\n");
			fw.write("5 Guesses: " + guessesIn[4]);
			fw.write("\n");
			fw.write("6 Guesses: " + guessesIn[5]);
			fw.close();
		}
		catch (IOException ignored)
		{}
		
		// Update the stats window
		if (statsWindow != null)
		{
			statsWindow.dispose();
			statsWindow = new JStatsWindow(this);
		}
	}
	
	/**
	 * If a stats window is open, close it; otherwise open a stats window
	 */
	public void toggleStatsWindow ()
	{
		if (statsWindow == null)
		{
			statsWindow = new JStatsWindow(this);
			jword.getStatsToggleButton().setText("Close Stats Window");
		}
		else // If a statsWindow exists already
		{
			statsWindow.dispose();
			statsWindow = null;
			jword.getStatsToggleButton().setText("Open Stats Window");
		}
	}
	
	// Getter methods
	public int getGamesPlayed () {return gamesPlayed;}
	public int getWins () {return wins;}
	public int getStreak () {return streak;}
	public double getWinPercentage () {return winPercentage;}
	public double getAverageGuesses () {return averageGuesses;}
	public int[] getGuessesIn () {return guessesIn;}
	public boolean getStatsState () {return statsWindow != null;}
	public JStatsWindow getStatsWindow () {return statsWindow;}
}