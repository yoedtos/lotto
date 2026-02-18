package net.yoedtos.lotto.view;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import net.yoedtos.lotto.core.Lottery;
import net.yoedtos.lotto.model.Lotto;
import nl.altindag.console.ConsoleCaptor;

@ExtendWith(MockitoExtension.class)
class ConsoleUITest {
	
	@Mock
	private Lottery lottery;
	
	@InjectMocks
	private ConsoleUI commandLine;
	
	private ConsoleCaptor consoleCaptor;
	
	@BeforeEach
	void setup() {
		consoleCaptor = new ConsoleCaptor();
	}
	
	@Test
	void whenExecuteMiniLotoShouldDisplayMiniViewCli() {
		when(lottery.play(any(Lotto.class), anyInt())).thenReturn(List.of(List.of(1, 2, 3, 4, 5)));
		commandLine.execute(new String[]{"mini loto", "1"});
		
		verify(lottery, times(1)).play(new Lotto("Mini Loto", 5, 1, 31), 1);		
		assertThat(consoleCaptor.getStandardOutput()).contains("- Mini Loto", 
				"--------------------------",
				"|  1 |  2 |  3 |  4 |  5 |",
				"--------------------------");
	}

	@Test
	void whenExecuteLotoSixShouldDisplaySixViewCli() {
		when(lottery.play(any(Lotto.class), anyInt())).thenReturn(List.of(List.of(1, 2, 3, 4, 5, 6)));
		commandLine.execute(new String[]{"loto 6", "1"});
		
		verify(lottery, times(1)).play(new Lotto("Loto 6", 6, 1, 43), 1);		
		assertThat(consoleCaptor.getStandardOutput()).contains("- Loto 6", 
				"-------------------------------",
				"|  1 |  2 |  3 |  4 |  5 |  6 |",
				"-------------------------------");
		
	}
	
	@Test
	void whenExecuteLotoSevenShouldDisplaySevenViewCli() {
		when(lottery.play(any(Lotto.class), anyInt())).thenReturn(List.of(List.of(1, 2, 3, 4, 5, 6, 7)));
		commandLine.execute(new String[]{"loto 7", "1"});
		
		verify(lottery, times(1)).play(new Lotto("Loto 7", 7, 1, 37), 1);		
		assertThat(consoleCaptor.getStandardOutput()).contains("- Loto 7", 
				"------------------------------------",
				"|  1 |  2 |  3 |  4 |  5 |  6 |  7 |",
				"------------------------------------");
		
	}
	
	@Test
	void whenExecuteInvalidCommandShouldDisplayHelpViewCli() {
		commandLine.execute(new String[]{"loto siz", "1"});
		
		assertThat(consoleCaptor.getStandardOutput()).contains(
				"Lucky Loto - Command Line",
				"---------------------------------------",
				"help          - show this help",
				"'mini loto' x  - mini loto x times",
				"'loto 6' x     - loto 6 x times",
				"'loto 7' x     - loto 7 x times",
				"---------------------------------------");
	}
	
	@Test
	void whenExecuteInvalidQuantityShouldShowErrorMessage() {
		final var quantity = "0";
		var expected = "Invalid quantity: 0";
		
		assertThatThrownBy(() -> commandLine.execute(new String[]{"loto 6", quantity}))
							.isInstanceOf(IllegalArgumentException.class)
							.hasMessage(expected);

		assertThat(consoleCaptor.getErrorOutput()).contains("Error - " + expected);
	}

}
