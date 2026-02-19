package net.yoedtos.lotto.view.element;
import static net.yoedtos.lotto.view.View.Constants.*;

import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SuppressWarnings("serial")
public class GridView extends JPanel {
	private static final Logger LOGGER = LoggerFactory.getLogger(GridView.class);
	
	public GridView() {
		setBorder(BorderFactory.createEmptyBorder(BORDER_TOP, BORDER_LEFT, BORDER_BOTTOM, BORDER_RIGHT));
		LOGGER.debug("GridView constructed");
	}
	
	public void setGridLayout(GridLayout gridLayout) {
		gridLayout.setHgap(GRID_HGAP);
		gridLayout.setVgap(GRID_VGAP);
		setLayout(gridLayout);
		LOGGER.debug("GridLayout setted");
	}
}
