package net.yoedtos.lotto.view.element;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Component;
import java.util.ArrayList;

import javax.swing.JMenuItem;
import javax.swing.JSeparator;

import org.assertj.swing.edt.GuiActionRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MenuBarTest {
    private MenuBar menuBar;
   
    @BeforeEach
    void setUp() {
        menuBar = GuiActionRunner.execute(MenuBar::new);
    }

    @Test
    void shouldHaveCorrectMenuVisible() {
    	assertThat(menuBar.getMenuCount()).isEqualTo(1);
    	assertThat(menuBar.getMenu(0).getText()).isEqualTo("File");    	
    }

    @Test
    void shouldHaveThreeMenuItems() {
    	var components = menuBar.getMenu(0).getMenuComponents();
    	var menuItens = new ArrayList<JMenuItem>();
    	for (Component component : components) {
    		if(component instanceof JMenuItem)
    			menuItens.add((JMenuItem)component);
		}
    	
    	assertThat(components[1]).isInstanceOf(JSeparator.class);    	
    	assertThat(menuItens)
    		.hasSize(2)
    		.extracting(JMenuItem::getText)
    		.contains("About", "Exit");
    }
}
