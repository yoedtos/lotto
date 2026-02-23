package net.yoedtos.lotto.view.element;

import static net.yoedtos.lotto.view.View.Constants.BORDER_BOTTOM;
import static net.yoedtos.lotto.view.View.Constants.BORDER_LEFT;
import static net.yoedtos.lotto.view.View.Constants.BORDER_RIGHT;
import static net.yoedtos.lotto.view.View.Constants.BORDER_TOP;
import static net.yoedtos.lotto.view.View.Constants.GRID_HGAP;
import static net.yoedtos.lotto.view.View.Constants.GRID_VGAP;

import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.yoedtos.lotto.model.LottoType;
import net.yoedtos.lotto.view.View.ComboValues;

@SuppressWarnings("serial")
public class SelectPanel extends JPanel {
	private static final Logger LOGGER = LoggerFactory.getLogger(SelectPanel.class);

	private static final int MIN_QUANTITY = 1;
	private static final int MAX_QUANTITY = 5;

	private JComboBox<String> quantityCombo;
	private JComboBox<LottoType> lottoTypeCombo;

	public SelectPanel() {
		setBorder(BorderFactory.createEmptyBorder(BORDER_TOP, BORDER_LEFT, BORDER_BOTTOM, BORDER_RIGHT));
		setLayout(new GridLayout(2, 2, GRID_HGAP, GRID_VGAP));

		quantityCombo = new JComboBox<>(buildIntStringArray(MIN_QUANTITY, MAX_QUANTITY));
		quantityCombo.setName("quantity");
		lottoTypeCombo = new JComboBox<>(LottoType.values());
		lottoTypeCombo.setName("lottoType");
		lottoTypeCombo.setRenderer(new CellRenderer());

		add(new JLabel("Quantity"));
		add(new JLabel("Lotto type"));
		add(quantityCombo);
		add(lottoTypeCombo);
		LOGGER.debug("Select Panel constructed");
	}

	public ComboValues getValues() {
		var lottoType = (LottoType) lottoTypeCombo.getSelectedItem();
		var strQuantity = quantityCombo.getSelectedItem().toString();
		return new ComboValues(lottoType, Integer.valueOf(strQuantity));
	}

	private String[] buildIntStringArray(int min, int max) {
		var values = new String[max];
		for (int i = min; i <= max; i++) {
			values[i - 1] = String.valueOf(i);
		}
		return values;
	}
}
