package de.monx.aoc.year26;

import de.monx.aoc.util.Day;

public class Y26D02 extends Day {

	String in = getInputString();
	static final int[] _CD = new int['z'];
	static final int[] _DIC = new int['z'];

	@Override
	public Object part1() {
		int dis = 0;
		char p = 'r';
		_CD['o'] = 1;
		_CD['y'] = 2;
		_CD['g'] = 3;
		_CD['b'] = 4;
		_CD['v'] = 5;
		for (var c : in.toCharArray()) {
			_DIC[c]++;
			int d = _CD[c] - _CD[p];
			d += d <= 0 ? 6 : 0;
			dis += d;
			p = c;
		}
		return dis;
	}

	@Override
	public Object part2() {
		char[] opts = "roygbv".toCharArray();
		boolean fin = false;
		int dis = 0;
		char p = 'r';
		while (!fin) {
			char nb = 'x';
			int dt = 0;
			for(var c : opts) {
				if(_DIC[c] <= 0) {
					continue;
				}
				int d = _CD[c] - _CD[p];
				d += d <= 0 ? 6 : 0;
				if(d > dt) {
					dt = d;
					nb = c;
				}
			}
			if(nb == 'x') {
				return dis;
			}
			dis += dt;
			_DIC[nb]--;
			p = nb;
		}
		return dis;
	}
}
