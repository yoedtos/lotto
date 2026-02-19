package net.yoedtos.lotto.view.element;

import static net.yoedtos.lotto.view.View.Constants.BORDER_BOTTOM;
import static net.yoedtos.lotto.view.View.Constants.BORDER_LEFT;
import static net.yoedtos.lotto.view.View.Constants.BORDER_RIGHT;
import static net.yoedtos.lotto.view.View.Constants.BORDER_TOP;
import static net.yoedtos.lotto.view.View.Constants.GRID_HGAP;
import static net.yoedtos.lotto.view.View.Constants.GRID_VGAP;
import static org.assertj.core.api.Assertions.assertThat;

import java.awt.GridLayout;
import java.awt.Insets;

import org.assertj.swing.edt.GuiActionRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GridViewTest {
    private GridView gridView;
   
    @BeforeEach
    void setUp() {
        gridView = GuiActionRunner.execute(GridView::new);
    }

    @Test
    void shouldHaveBorderWithCorrectSize() {
    	var expected = new Insets(BORDER_TOP, BORDER_LEFT, BORDER_BOTTOM, BORDER_RIGHT);
    	var border = gridView.getBorder();    	
    	assertThat(border.getBorderInsets(gridView)).isEqualTo(expected);
    }

    @Test
    void whenSetGridLayoutShouldHaveCorrectSize() {
    	gridView.setGridLayout(new GridLayout());    	
    	var layout = (GridLayout) gridView.getLayout();
    	
    	assertThat(layout.getHgap()).isEqualTo(GRID_HGAP);
    	assertThat(layout.getVgap()).isEqualTo(GRID_VGAP);
    }
}
