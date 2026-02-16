package net.yoedtos.lotto.core;

import java.util.List;

public interface Shuffler {
	List<Integer> generate(int numbers, int min, int max);
}
