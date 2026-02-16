package net.yoedtos.lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LottoTypeTest {

	@Test
	void whenLottoTypeIsMiniShouldGetMiniLotto() {
		var lotto = LottoType.MINI.get();
		assertThat(lotto).isEqualTo(new Lotto("Mini Loto", 5, 1, 31));
	}

	@Test
	void whenLottoTypeIsSixShouldGetLotoSix() {
		var lotto = LottoType.SIX.get();
		assertThat(lotto).isEqualTo(new Lotto("Loto 6", 6, 1, 43));
	}

	@Test
	void whenLottoTypeIsSevenShouldGetLotoSeven() {
		var lotto = LottoType.SEVEN.get();
		assertThat(lotto).isEqualTo(new Lotto("Loto 7", 7, 1, 37));
	}
}
