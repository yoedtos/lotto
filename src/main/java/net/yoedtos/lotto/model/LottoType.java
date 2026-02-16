package net.yoedtos.lotto.model;

public enum LottoType {
	
    MINI {
        @Override
        public Lotto get() {
        	return new Lotto("Mini Loto", 5, 1, 31);
        }
    },
    SIX {
        @Override
        public Lotto get() {
            return new Lotto("Loto 6", 6, 1, 43);
        }
    },
    SEVEN {
        @Override
        public Lotto get() {
            return new Lotto("Loto 7", 7, 1, 37);
        }
    };
    
    public abstract Lotto get();
}
