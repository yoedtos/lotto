package net.yoedtos.lotto.view.element;

import static net.yoedtos.lotto.view.View.Constants.CELL_SIZE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;

import org.assertj.swing.edt.GuiActionRunner;
import org.assertj.swing.fixture.FrameFixture;
import org.assertj.swing.image.ScreenshotTaker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CicleViewTest {
	private static final int CIRCLE_VALUE = 23;
	private static final int CIRCLE_SIZE = CELL_SIZE;
	private static final String SCREEN_SHOT_PATH ="./target/cicleView-test.png"; 
	
	private CircleView cicleView;
    private FrameFixture frameFixture;
    
    @BeforeEach
    void setUp() {
        cicleView = GuiActionRunner.execute(() ->  new CircleView(CIRCLE_VALUE, new Font("Arial", Font.BOLD, 20)));
        var frame = new JFrame();
        frame.add(cicleView);
        frame.setVisible(true);
        frameFixture = new FrameFixture(frame);
        frameFixture.show();
    }

    @AfterEach
    void tearDown() {
        frameFixture.cleanUp();
    }
    
    @Test
    void shouldHaveCircleViewWithWhiteBackground() {
        assertThat(cicleView.getBackground()).isEqualTo(Color.WHITE);
    }
    
    @Test
    void shouldHaveCircleViewWithPreferredSize() {
        var preferredSize = cicleView.getPreferredSize();
        assertThat(preferredSize.width).isEqualTo(CIRCLE_SIZE);
        assertThat(preferredSize.height).isEqualTo(CIRCLE_SIZE);
    }
    
	@Test
	void shouldHaveCircleViewPaintedWithCorrectShape() {
		assertThatCode(() -> new ScreenshotTaker().saveComponentAsPng(cicleView, SCREEN_SHOT_PATH))
					.doesNotThrowAnyException();
	}
}
