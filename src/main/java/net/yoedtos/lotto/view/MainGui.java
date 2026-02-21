package net.yoedtos.lotto.view;

import static net.yoedtos.lotto.view.View.Constants.CUSTOM_FONT;
import static net.yoedtos.lotto.view.View.Constants.MAIN_HGAP;
import static net.yoedtos.lotto.view.View.Constants.MAIN_VGAP;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.yoedtos.lotto.core.Lottery;
import net.yoedtos.lotto.view.View.ComboValues;
import net.yoedtos.lotto.view.element.CircleView;
import net.yoedtos.lotto.view.element.ControlPanel;
import net.yoedtos.lotto.view.element.GridView;
import net.yoedtos.lotto.view.element.MenuBar;
import net.yoedtos.lotto.view.element.SelectPanel;

@SuppressWarnings("serial")
public class MainGui extends JFrame implements ActionListener {
	private static final Logger LOGGER = LoggerFactory.getLogger(MainGui.class);

	private GridView gridView;
	private Font numberFont;
	private ControlPanel controlPanel;
	private CircleView[][] circleViews;
	private Lottery lottery;

	public MainGui(Lottery lottery) {
		setTitle("Lucky - Lotto");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new BorderLayout(MAIN_HGAP, MAIN_VGAP));
		setJMenuBar(new MenuBar());
		
		numberFont = View.Utils.setCustomFont(this.getClass()
								.getClassLoader().getResourceAsStream(CUSTOM_FONT));
		controlPanel = new ControlPanel(this);
		add(controlPanel, BorderLayout.PAGE_END);
		
		pack();
		setLocationRelativeTo(null);
		
		LOGGER.debug("MainGUI constructed");
		this.lottery = lottery;		
	}

	@Override
	public void actionPerformed(ActionEvent e) {		
		LOGGER.debug("Action event: fill gridView with values");
		
		var comboValues = extractComboValues();
		var lotto = comboValues.lottoType().get();
		var quantity = comboValues.quantity();
		var numbers = lotto.getNumbers();
	
		LOGGER.debug("Combo values: {}", comboValues);
		circleViews = new CircleView[quantity][numbers];
		
		var newGridView = new GridView();
		newGridView.setGridLayout(new GridLayout(quantity, numbers));

		for (int row = 0; row < quantity; row++) {
			var values = lottery.play(lotto);
			for (int column = 0; column < values.size(); column++) {
				circleViews[row][column] = new CircleView(values.get(column), numberFont);
				newGridView.add(circleViews[row][column]);
			}
		}

		if (gridView != null)
			this.remove(gridView);

		this.add(newGridView, BorderLayout.CENTER);
		this.pack();

		this.setLocationRelativeTo(null);
		this.gridView = newGridView;
	}
	
	private ComboValues extractComboValues() {
		var selectPanel = (SelectPanel) controlPanel.getComponents()[0];
		return selectPanel.getValues();
	}
}
