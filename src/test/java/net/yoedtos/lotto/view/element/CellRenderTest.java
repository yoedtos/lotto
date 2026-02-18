package net.yoedtos.lotto.view.element;

import static org.assertj.core.api.Assertions.assertThat;

import javax.swing.JComboBox;

import org.assertj.swing.edt.GuiActionRunner;
import org.junit.jupiter.api.Test;

import net.yoedtos.lotto.model.LottoType;

class CellRenderTest {
	
	@Test
	void shouldComboBoxDisplayNameOfLotto() {
		var lottoTypeCombo = GuiActionRunner.execute(() -> new JComboBox<LottoType>(LottoType.values()));
		lottoTypeCombo.setRenderer(new CellRenderer());
		
		var lottoType = (LottoType)lottoTypeCombo.getSelectedItem();
		assertThat(lottoType.get().getName()).isEqualTo("Mini Loto");
	}
}
