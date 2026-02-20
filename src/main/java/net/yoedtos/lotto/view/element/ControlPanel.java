package net.yoedtos.lotto.view.element;

import static net.yoedtos.lotto.view.View.Constants.BUTTON_HEIGHT;
import static net.yoedtos.lotto.view.View.Constants.BUTTON_WIDTH;
import static net.yoedtos.lotto.view.View.Constants.SEPARATOR_HEIGHT;
import static net.yoedtos.lotto.view.View.Constants.SEPARATOR_WIDTH;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SuppressWarnings("serial")
public class ControlPanel extends JPanel {
	private static final Logger LOGGER = LoggerFactory.getLogger(ControlPanel.class);
	
	public ControlPanel(ActionListener actionListener) {
		setLayout(new FlowLayout(FlowLayout.CENTER));
		setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED));
		
		var actionButton = new JButton("Play!");
        actionButton.setPreferredSize(new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT));
        actionButton.addActionListener(actionListener);
		
        var separator = new JSeparator(SwingConstants.VERTICAL);
        separator.setPreferredSize(new Dimension(SEPARATOR_WIDTH, SEPARATOR_HEIGHT));
        
        add(new SelectPanel());
        add(separator);
        add(actionButton);
        
        LOGGER.debug("ControlPanel constructed");
	}
}
