package de.monx.aoc.year26;

public class Y26 {
	public Y26(int day) {
		// @formatter:off
		switch (day) {
			case  1: new Y26D01().run(); break;
			case  2: new Y26D02().run(); break;
			case  3: new Y26D03().run(); break;
			case  4: new Y26D04().run(); break;
			case  5: new Y26D05().run(); break;
			case  6: new Y26D06().run(); break;
			case  7: new Y26D07().run(); break;
			case  8: new Y26D08().run(); break;
			case  9: new Y26D09().run(); break;
			case 10: new Y26D10().run(); break;
			case 11: new Y26D11().run(); break;
			case 12: new Y26D12().run(); break;
			default: break;
		}
		// @formatter:on
	}
}
