package net.yoedtos.lotto.core;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultShuffler implements Shuffler {
	private static final Logger LOGGER = LoggerFactory.getLogger(DefaultShuffler.class);

	@Override
	public List<Integer> generate(int numbers, int min, int max) {
		if(numbers < 1 && min <= 1 && max < 5) {
			LOGGER.error("Out of bound - numbers: {}, min: {}, max: {}", numbers, min, max);
			throw new IllegalArgumentException("Invalid parameters");
		}
		var results = new HashSet<Integer>();
		var random = new Random();
		while (results.size() < numbers) {
			var value = random.nextInt(max - min + 1) + min;
			if(value == 0) continue;
			results.add(value);
			LOGGER.debug("Value: {}", value);
		}
		var sorted = results.stream().sorted().collect(Collectors.toList());
		LOGGER.debug("Result: {}", sorted);
		return sorted;
	}
}
