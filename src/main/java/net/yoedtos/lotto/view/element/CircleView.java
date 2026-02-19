package net.yoedtos.lotto.view.element;

import static net.yoedtos.lotto.view.View.Constants.CELL_SIZE;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;

import javax.swing.JPanel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SuppressWarnings("serial")
public class CircleView extends JPanel {
	private static final Logger LOGGER = LoggerFactory.getLogger(CircleView.class);
	
	private int value;
	private Font numberFont;

	public CircleView(int value, Font numberFont) {
		this.value = value;
		setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
		setBackground(Color.WHITE);
		this.numberFont = numberFont;
		LOGGER.debug("CircleView constructed");
	}

	@Override
	protected void paintComponent(Graphics graphics) {
		super.paintComponent(graphics);
		var graphics2D = (Graphics2D) graphics;
		graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		int width = this.getWidth();
		int height = this.getHeight();
		int diameter = Math.min(width, height) - 20;
		int x = (width - diameter) / 2;
		int y = (height - diameter) / 2;
		
		LOGGER.debug("Circle - x: {}, y: {}, ⌀: {}", x, y, diameter);
		graphics2D.setColor(new Color(100, 150, 255));
		graphics2D.fill(new Ellipse2D.Double(x, y, diameter, diameter));
		
		graphics2D.setColor(Color.LIGHT_GRAY);
		graphics2D.setStroke(new BasicStroke(2));
		graphics2D.draw(new Ellipse2D.Double(x, y, diameter, diameter));

		graphics2D.setColor(Color.WHITE);
		graphics2D.setFont(numberFont);
		var valueStr = String.valueOf(value);
		var fontMetrics = graphics2D.getFontMetrics();
		int xStr = (width - fontMetrics.stringWidth(valueStr)) / 2;
		int yStr = (height + fontMetrics.getAscent() - fontMetrics.getDescent()) / 2;
		graphics2D.drawString(valueStr, xStr, yStr);
		
		LOGGER.debug("Number - x: {}, y: {}", xStr, yStr);		
		LOGGER.debug("CicleView painted");
	}
}
