package net.yoedtos.lotto.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import net.yoedtos.lotto.model.LottoType;

@ExtendWith(MockitoExtension.class)
class LotteryTest {

	@Mock
	private Shuffler shuffler;

	@InjectMocks
	private Lottery lottery;

	@Test
	void whenPlayMiniShouldReturnMiniLoto() {
		when(shuffler.generate(5, 1, 31)).thenReturn(Arrays.asList(1, 2, 3, 4, 5));
		var actual = lottery.play(LottoType.MINI.get());
		assertThat(actual).hasSize(5).contains(1, 2, 3, 4, 5);
	}

	@Test
	void whenPlaySixShouldReturnLotoSix() {
		when(shuffler.generate(6, 1, 43)).thenReturn(Arrays.asList(1, 2, 3, 4, 5, 6));
		var actual = lottery.play(LottoType.SIX.get());
		assertThat(actual).hasSize(6).contains(1, 2, 3, 4, 5, 6);
	}

	@Test
	void whenPlaySevenShouldReturnLotoSeven() {
		when(shuffler.generate(7, 1, 37)).thenReturn(Arrays.asList(1, 2, 3, 4, 5, 6, 7));
		var actual = lottery.play(LottoType.SEVEN.get());
		assertThat(actual).hasSize(7).contains(1, 2, 3, 4, 5, 6, 7);
	}

	@Test
	void whenPlaySixInCommandShoultReturnListOfLotoSix() {
		final int quantity = 1;
		when(shuffler.generate(6, 1, 43)).thenReturn(Arrays.asList(1, 2, 3, 4, 5, 6));
		var actual = lottery.play(LottoType.SIX.get(), quantity);
		assertThat(actual).hasSize(1).contains(List.of(1, 2, 3, 4, 5, 6));
	}
}
