package net.yoedtos.lotto.view.element;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SuppressWarnings("serial")
public class MenuBar extends JMenuBar {
	private static final Logger LOGGER = LoggerFactory.getLogger(MenuBar.class);
	
	public MenuBar() {
        var fileMenu = new JMenu("File");
        var aboutJitem = new JMenuItem("About");
        var exitJitem = new JMenuItem("Exit");

        aboutJitem.addActionListener(event -> {
        	LOGGER.debug("About button clicked");
        	JOptionPane.showMessageDialog(null, "Lucky Lotto - Made to offer fun!", "About", JOptionPane.INFORMATION_MESSAGE);
        });
        
        exitJitem.addActionListener(event -> {
        	 LOGGER.debug("Exit button clicked");
        	System.exit(0);
        });
        
        fileMenu.add(aboutJitem);
        fileMenu.addSeparator();
        fileMenu.add(exitJitem);
        
        add(fileMenu);
        
        LOGGER.debug("MenuBar constructed");
	}	
}
