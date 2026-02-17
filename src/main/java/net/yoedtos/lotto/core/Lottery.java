package net.yoedtos.lotto.core;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.yoedtos.lotto.model.Lotto;

public class Lottery {
	private static final Logger LOGGER = LoggerFactory.getLogger(Lottery.class);
	
	private Shuffler shuffler;
	
	public Lottery(Shuffler shuffler) {
		this.shuffler = shuffler;
	}
	
	public List<List<Integer>> play(Lotto lotto, int quantity) {
		LOGGER.debug("Ticket play called");
		var ticket = new ArrayList<List<Integer>>();
		for (int i = 0; i < quantity; i++) {
			ticket.add(play(lotto));
		}
		return ticket;
	}
	
	public List<Integer> play(Lotto lotto) {
		LOGGER.debug("Play called: {}", lotto);
		return shuffler.generate(lotto.getNumbers(), lotto.getMinimum(), lotto.getMaximum());
	}
}
