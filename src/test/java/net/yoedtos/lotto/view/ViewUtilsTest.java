package net.yoedtos.lotto.view;

import static net.yoedtos.lotto.view.View.Constants.CUSTOM_FONT;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ViewUtilsTest {
	
	@Test
	void whenLoadShouldReturnCorrectCustomFont() {
		var resourceStream = this.getClass().getClassLoader().getResourceAsStream(CUSTOM_FONT);
		var customFont = View.Utils.setCustomFont(resourceStream);
		assertThat(customFont.getFontName()).isEqualTo("Spicy Sale");
		assertThat(customFont.getSize()).isEqualTo(26);
		assertThat(customFont.isBold()).isTrue();
	}
	
	@Test
	void whenLoadFailedShouldReturnFontSerifBoldWithSize22() {
		var resourceStream = this.getClass().getClassLoader().getResourceAsStream("font/NotFound-test");
		var customFont = View.Utils.setCustomFont(resourceStream);
		
		assertThat(customFont.getFontName()).isEqualTo("Serif.bold");
		assertThat(customFont.getSize()).isEqualTo(26);
		assertThat(customFont.isBold()).isTrue();
	}
}
