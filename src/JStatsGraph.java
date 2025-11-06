import javax.swing.*;
import java.awt.*;

public class JStatsGraph extends JPanel
{
	private JStats data;
	
	/**
	 * Constructor
	 * @param data The JStats object to supply the data for the graph
	 */
	public JStatsGraph (JStats data)
	{
		this.data = data;
		
		this.setPreferredSize(new Dimension(200, 200));
		this.setBackground(new Color(180, 180, 180));
	}
	
	/**
	 * Paint the graph onto the screen
	 * @param g the <code>Graphics</code> object to protect
	 */
	protected void paintComponent (Graphics g)
	{
		super.paintComponent(g);
		
		Graphics2D g2d = (Graphics2D) g;
		
		// Start by getting the details to calculate the width of each bar
		double maxWidth = 150;
		int highestGuess = 0;
		for (int guesses : data.getGuessesIn())
		{
			if (guesses > highestGuess) highestGuess = guesses;
		}
		
		int barWidth;
		Color[] colours = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.BLUE, new Color(140, 0, 255)}; // Why is there no Color.PURPLE‽
		for (int i = 0; i < 6; i ++)
		{
			barWidth = (int) (maxWidth * (data.getGuessesIn()[i] / (double) highestGuess));
			
			g2d.setColor(Color.BLACK);
			g2d.drawString(String.valueOf(i + 1), 10, 50 + i * 20);
			
			g2d.setColor(colours[i]);
			g2d.fillRect(20, 40 + i * 20, barWidth, 10);
			
			g2d.setColor(Color.BLACK);
			g2d.drawString(String.valueOf(data.getGuessesIn()[i]), 180, 50 + i * 20);
		}
	}
}