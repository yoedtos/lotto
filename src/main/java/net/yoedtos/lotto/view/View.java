package net.yoedtos.lotto.view;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.io.InputStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
		public static final int SEPARATOR_WIDTH = 11;
		public static final int SEPARATOR_HEIGHT = 60;
		public static final int MAIN_HGAP = 10;
		public static final int MAIN_VGAP = 10;
		
		public static final String CUSTOM_FONT = "font/Spicy-Sale.ttf";
	}

	public class Utils {
		private static final Logger LOGGER = LoggerFactory.getLogger(Utils.class);

		private Utils() {}

		public static Font setCustomFont(InputStream inputStream) {
			LOGGER.debug("Setting custom font");
			try {
				var customFont = Font.createFont(Font.TRUETYPE_FONT, inputStream);
				GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(customFont);
				return customFont.deriveFont(26f).deriveFont(Font.BOLD);
			} catch (IOException | FontFormatException e) {
				LOGGER.error("Cannot set font! Using default");
				return new Font("Serif", Font.BOLD, 26);
			} 
		}
	}
}
