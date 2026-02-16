package net.yoedtos.lotto.model;

import java.util.Objects;

public class Lotto {
	private String name;	
	private int numbers;
	private int minimum;
	private int maximum;
	
	public Lotto(String name, int numbers, int minimum, int maximun) {
		this.name = name;
		this.numbers = numbers;
		this.minimum = minimum;
		this.maximum = maximun;
	}

	public String getName() {
		return name;
	}

	public int getNumbers() {
		return numbers;
	}

	public int getMinimum() {
		return minimum;
	}

	public int getMaximum() {
		return maximum;
	}

	@Override
	public String toString() {
		return "Lotto [name=" + name + ", numbers=" + numbers + ", minimum=" + minimum + ", maximum=" + maximum + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(maximum, minimum, name, numbers);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Lotto other = (Lotto) obj;
		return maximum == other.maximum && minimum == other.minimum && Objects.equals(name, other.name)
				&& numbers == other.numbers;
	}
}