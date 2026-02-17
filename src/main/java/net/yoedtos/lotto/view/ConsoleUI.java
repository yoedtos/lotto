package net.yoedtos.lotto.view;

import java.util.List;

import net.yoedtos.lotto.core.Lottery;
import net.yoedtos.lotto.model.LottoType;

public class ConsoleUI {

	private static final int LOTTO_TYPE_INDEX = 0;
	private static final int QUANTITY_INDEX = 1;
	private static final String HELP = "help";
	private static final String MINI = "mini loto";
	private static final String SIX = "loto 6";
	private static final String SEVEN = "loto 7";
	
	private Lottery lottery;
	
	public ConsoleUI(Lottery lottery) {
		this.lottery = lottery;
	}

	public void execute(String[] args) {
		switch (args[LOTTO_TYPE_INDEX]) {
			case HELP -> showHelp();
			case MINI -> play(LottoType.MINI, Integer.valueOf(args[QUANTITY_INDEX]));
			case SIX -> play(LottoType.SIX, Integer.valueOf(args[QUANTITY_INDEX]));
			case SEVEN -> play(LottoType.SEVEN,Integer.valueOf(args[QUANTITY_INDEX]));
			default -> showHelp();
		}
	}

	public void showHelp() {
		System.out.printf("%33s", "Lucky Loto - Command Line\n");
		System.out.printf("-".repeat(39) + "\n");
		System.out.printf("%34s", "help          - show this help\n");
		System.out.printf("%37s", "'mini loto' x  - mini loto x times\n");
		System.out.printf("%34s", "'loto 6' x     - loto 6 x times\n");
		System.out.printf("%34s", "'loto 7' x     - loto 7 x times\n");
		System.out.printf("-".repeat(39) + "\n");
	}
	
	private void play(LottoType lottoType, int quantity) {
		if(quantity < 1 || quantity > 20) { 
			var message = "Invalid quantity: " + quantity;
			System.err.println("Error - " + message);
			throw new IllegalArgumentException(message);
		}
		
		var lotto = lottoType.get();
		System.out.printf("- " + lotto.getName() + "\n");
		showLine(lottoType);
		var valuesList = lottery.play(lotto, quantity);
		for (List<Integer> values : valuesList) {
			var builder = new StringBuilder().append("| ");
			for (Integer value : values) {
				builder.append(String.format("%2d", value)).append(" | ");
			}
			System.out.printf(builder.toString() + "\n");
			showLine(lottoType);
		}
	}

	private void showLine(LottoType lottoType) {
		switch (lottoType) {	
			case MINI -> System.out.printf("-".repeat(26) + "\n");
			case SIX -> System.out.printf("-".repeat(31) + "\n");
			case SEVEN -> System.out.printf("-".repeat(36) + "\n");
			default ->  System.out.printf("");
		}
	}
}
