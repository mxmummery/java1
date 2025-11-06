import javax.swing.*;
import java.awt.*;

class JStatsWindow extends JFrame
{
	/**
	 * Constructor
	 * @param data The JStats that this window presents the data for
	 */
	public JStatsWindow (JStats data)
	{
		JPanel statsPanel = new JPanel();
		statsPanel.setPreferredSize(new Dimension(300, 90));
		statsPanel.setLayout(new GridLayout(0, 1));
		
		this.setMinimumSize(new Dimension(300, 350));
		this.getContentPane().setBackground(new Color(140, 105, 235));
		this.setTitle("Why are you reading this?");
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout(new FlowLayout());
		this.setLocation(200, 200);
		this.setVisible(true);
		
		// JLabel elements for main stats
		JLabel gamesPlayedLabel = new JLabel("      Games Played: " + data.getGamesPlayed());
		//		this.add(gamesPlayedLabel);
		statsPanel.add(gamesPlayedLabel);
		JLabel winsLabel = new JLabel("      Wins: " + data.getWins());
		//		this.add(winsLabel);
		statsPanel.add(winsLabel);
		JLabel streakLabel = new JLabel("      Streak: " + data.getStreak());
		//		this.add(streakLabel);
		statsPanel.add(streakLabel);
		JLabel winPercentageLabel = new JLabel("      Wins %: " + data.getWinPercentage());
		//		this.add(winPercentageLabel);
		statsPanel.add(winPercentageLabel);
		JLabel averageGuessesLabel = new JLabel("      Average Guesses : " + data.getAverageGuesses());
		//		this.add(averageGuessesLabel);
		statsPanel.add(averageGuessesLabel);
		
		this.add(statsPanel);
		
		JStatsGraph graphPanel = new JStatsGraph(data);
		this.add(graphPanel);
	}
}