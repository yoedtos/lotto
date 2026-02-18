package net.yoedtos.lotto.view.element;

import java.awt.Component;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

import net.yoedtos.lotto.model.LottoType;

@SuppressWarnings("serial")
public final class CellRenderer extends DefaultListCellRenderer {

	@Override
	public Component getListCellRendererComponent(JList<?> list,
												Object value,
												int index,
												boolean isSelected,
												boolean cellHasFocus) {
		
		var lottoType = ((LottoType) value).get().getName();
		
		return super.getListCellRendererComponent(list, lottoType, index, isSelected, cellHasFocus);
	}
}
