package net.yoedtos.lotto.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DefaultShufflerTest {
	private Shuffler shuffler;
	
	@BeforeEach
	void setup() {
		shuffler = new DefaultShuffler();
	}
	
	@Test
	void whenGenerateValuesShouldBeInTheRange() {
		var list = shuffler.generate(1, 1, 5);
		var value = list.get(0);
		assertThat(list).hasSize(1);
		assertThat(value).isBetween(1, 5);
	}
	
	@Test
	void whenGenerateWithInvalidParametersShouldThrowException() {		
		assertThatThrownBy(() -> shuffler.generate(0, 1, 2))
						.isInstanceOf(IllegalArgumentException.class)
						.hasMessage("Invalid parameters");
	}
}
