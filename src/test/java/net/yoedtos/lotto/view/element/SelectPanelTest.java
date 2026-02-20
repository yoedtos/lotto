package net.yoedtos.lotto.view.element;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Component;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.ListModel;

import org.assertj.swing.edt.GuiActionRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import net.yoedtos.lotto.model.LottoType;
import net.yoedtos.lotto.view.View.ComboValues;

class SelectPanelTest {
	private SelectPanel selectPanel;

	@BeforeEach
	void setUp() {
		selectPanel = GuiActionRunner.execute(SelectPanel::new);
	}

	@Test
	void shouldHaveCorrectLabelsForComboBox() {
		var components = selectPanel.getComponents();
		assertThat(components).hasSize(4);

		var labels = new ArrayList<JLabel>();
		for (Component component : components) {
			if (component instanceof JLabel)
				labels.add((JLabel) component);
		}

		assertThat(labels).hasSize(2)
							.extracting(JLabel::getText)
							.contains("Quantity", "Lotto type");
	}

	@Test
	void whenGetValuesShouldHaveCorrectComboValues() {
		var comboValues = selectPanel.getValues();
		assertThat(comboValues).isEqualTo(new ComboValues(LottoType.MINI, 1));
	}

	@SuppressWarnings("unchecked")
	@Test
	void shouldHaveQuantityComboBoxWithCorrectValues() {
		var component = selectPanel.getComponents()[2];
		var quantityCombo = (JComboBox<String>) component;

		var values = extractListModel(quantityCombo.getModel());

		assertThat(quantityCombo.getSelectedItem()).isEqualTo("1");
		assertThat(values).hasSize(5).contains("1", "2", "3", "4", "5");
	}

	@SuppressWarnings("unchecked")
	@Test
	void shouldHaveLottoTypeComboBoxWithCorrectValues() {
		var component = selectPanel.getComponents()[3];
		var lottoTypeCombo = (JComboBox<LottoType>) component;
		var values = extractListModel(lottoTypeCombo.getModel());

		assertThat(lottoTypeCombo.getSelectedItem()).isEqualTo(LottoType.MINI);
		assertThat(values).hasSize(3).contains(LottoType.MINI, LottoType.SIX, LottoType.SEVEN);
	}

	private <E> List<E> extractListModel(ListModel<E> listModel) {
		var values = new ArrayList<E>();
		for (int i = 0; i < listModel.getSize(); i++) {
			values.add(listModel.getElementAt(i));
		}
		return values;
	}
}
