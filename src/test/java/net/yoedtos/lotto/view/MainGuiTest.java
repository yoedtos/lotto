package net.yoedtos.lotto.view;

import static net.yoedtos.lotto.view.View.Constants.MAIN_HGAP;
import static net.yoedtos.lotto.view.View.Constants.MAIN_VGAP;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.fail;
import static org.mockito.Mockito.mock;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JFrame;

import org.assertj.swing.edt.GuiActionRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.yoedtos.lotto.core.Lottery;
import net.yoedtos.lotto.view.element.ControlPanel;

class MainGuiTest {
	private static final Logger LOGGER = LoggerFactory.getLogger(MainGuiTest.class);

	private MainGui mainGui;
   
    @BeforeEach
    void setUp() {
        mainGui = GuiActionRunner.execute(() -> new MainGui(mock(Lottery.class)));
    }

    @Test
    void shouldHaveCorrectFrameDefaultCloseOperation() {
        assertThat(mainGui.getDefaultCloseOperation()).isEqualTo(JFrame.EXIT_ON_CLOSE);
    }
    
    @Test
    void shouldMainGuiHaveCorrectFormat() {    	
    	var layout = (BorderLayout) mainGui.getContentPane().getLayout();
    	assertThat(layout).isExactlyInstanceOf(BorderLayout.class);
    	assertThat(layout.getHgap()).isEqualTo(MAIN_HGAP);
    	assertThat(layout.getVgap()).isEqualTo(MAIN_VGAP);
    }
    
	@Test
	void shouldMainGuiHaveMenuBarObject() {
		assertThat(mainGui.getJMenuBar())
				.isInstanceOf(net.yoedtos.lotto.view.element.MenuBar.class);
	}
	
	@Test
	void shouldMainGuiHaveCustomFontSetted() {
		try {
			var numberFontField = MainGui.class.getDeclaredField("numberFont");
	        numberFontField.setAccessible(true);
	        var numberFont = (Font) numberFontField.get(mainGui);
	        assertThat(numberFont).isEqualTo(new Font("Spicy Sale", Font.BOLD, 26));
		} catch (Exception e) {
			LOGGER.error("{}", e.toString());
			fail("Test failed: " + e.getMessage());
		}
	}
	
    @Test
    void shouldMainGuiHaveControlPanelInBottomPosition() {
        var borderLayout = (BorderLayout) mainGui.getContentPane().getLayout();
        var component = borderLayout.getLayoutComponent(BorderLayout.PAGE_END);        
        assertThat(component).isInstanceOf(ControlPanel.class);
    }
    
    @Test
    void whenMainGuiStartWithoutGridLayout() {
    	var borderLayout = (BorderLayout) mainGui.getContentPane().getLayout();
        var component = borderLayout.getLayoutComponent(BorderLayout.CENTER);
        assertThat(component).isNull();
    }
}
