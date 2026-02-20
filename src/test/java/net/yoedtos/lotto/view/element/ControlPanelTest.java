package net.yoedtos.lotto.view.element;

import static net.yoedtos.lotto.view.View.Constants.SEPARATOR_WIDTH;
import static net.yoedtos.lotto.view.View.Constants.SEPARATOR_HEIGHT;
import static net.yoedtos.lotto.view.View.Constants.BUTTON_WIDTH;
import static net.yoedtos.lotto.view.View.Constants.BUTTON_HEIGHT;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;

import org.assertj.swing.edt.GuiActionRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ControlPanelTest {
    private ControlPanel controlPanel;
    private ActionListener actionListener;
    
    @BeforeEach
    void setUp() {
    	actionListener = mock(ActionListener.class);
        controlPanel = GuiActionRunner.execute(() -> new ControlPanel(actionListener));
    }
	
    @Test
    void shouldControlPanelHaveCorrectFormat() {
    	assertThat(controlPanel.getLayout()).isExactlyInstanceOf(FlowLayout.class);
    	var layout = (FlowLayout) controlPanel.getLayout();
    	assertThat(layout.getAlignment()).isEqualTo(FlowLayout.CENTER);
    	
		assertThat(controlPanel.getBorder()).isInstanceOf(BevelBorder.class);
		var border = (BevelBorder) controlPanel.getBorder();
		assertThat(border.getBevelType()).isEqualTo(BevelBorder.RAISED);		
    }
    
	@Test
	void shouldControlPanelHaveThreeComponents() {
		var components = controlPanel.getComponents();
		assertThat(components).hasSize(3);
	}
	
	@Test
	void shouldHaveSelectPanelObject() {
		var component = controlPanel.getComponents()[0];
		var selectPanel = (SelectPanel) component;

		assertThat(selectPanel).isNotNull();
		assertThat(selectPanel.isVisible()).isTrue();
	}
	
	@Test
	void shouldHaveSeparatorComponent() {
		var component = controlPanel.getComponents()[1];
		var separator = (JSeparator) component;
		
		assertThat(separator).isNotNull();		
		assertThat(separator.isVisible()).isTrue();
		assertThat(separator.getOrientation()).isEqualTo(SwingConstants.VERTICAL);
		assertThat(separator.getPreferredSize())
						.isEqualTo(new Dimension(SEPARATOR_WIDTH, SEPARATOR_HEIGHT));
	}
	
	@Test
	void shouldHavePlayButtonComponent() {
		var component = controlPanel.getComponents()[2];
		var button = (JButton) component;
		
		assertThat(button).isNotNull();
		assertThat(button.getText()).isEqualTo("Play!");
		assertThat(button.isVisible()).isTrue();
		assertThat(button.isEnabled()).isTrue();
		assertThat(button.getPreferredSize())
						.isEqualTo(new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT));
	}
	
	@Test
	void whenClickPlayButtonShouldCallActionPerformed() {
		var component = controlPanel.getComponents()[2];
		var button = (JButton) component;
		button.doClick();
		
		verify(actionListener, times(1)).actionPerformed(any());		
	}
}
