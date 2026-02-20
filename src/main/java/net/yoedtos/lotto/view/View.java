package net.yoedtos.lotto.view;

import net.yoedtos.lotto.model.LottoType;

public class View {
	public record ComboValues(LottoType lottoType, int quantity) {}
	
	private View() {}

	public class Constants {
		private Constants() {}
		
		public static final int BORDER_TOP = 10;
		public static final int BORDER_BOTTOM = 10;
		public static final int BORDER_LEFT = 10;
		public static final int BORDER_RIGHT = 10;
		public static final int BUTTON_WIDTH = 200;
		public static final int BUTTON_HEIGHT = 40;
		public static final int GRID_HGAP = 15;
		public static final int GRID_VGAP = 5;
		public static final int CELL_SIZE = 100;
		
	}
}
