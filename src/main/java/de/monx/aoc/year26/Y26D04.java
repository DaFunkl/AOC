package de.monx.aoc.year26;

import java.util.List;

import de.monx.aoc.util.Day;

public class Y26D04 extends Day {

	List<String> in = getInputList();

	@Override
	public Object part1() {
		return in.stream().mapToInt(this::shortestSequ).sum();
	}

	@Override
	public Object part2() {
		return shortestSequ(in.stream().reduce("", (a, b) -> a + b));
	}

	int shortestSequ(String s) {
		int i = 1;
		for (; i < s.length(); i++) {
			var sl = s.substring(0, i).toCharArray();
			boolean cont = false;
			for (int j = 0; j < s.length(); j++) {
				if (s.charAt(j) == '?') {
					continue;
				}
				if (sl[j % sl.length] != s.charAt(j)) {
					if (sl[j % sl.length] == '?') {
						sl[j % sl.length] = s.charAt(j);
					} else {
						cont = true;
						break;
					}
				}
			}
			if (cont) {
				continue;
			}
			break;
		}
		return i;
	}
}
