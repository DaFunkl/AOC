package de.monx.aoc.year26;

import java.util.ArrayList;
import java.util.List;

import de.monx.aoc.util.Day;
import de.monx.aoc.util.common.pairs.IntPair;

public class Y26D03 extends Day {

	List<String> in = getInputList();
	List<IntPair> pois = new ArrayList<>();

	@Override
	public Object part1() {
		for (int i = 0; i < in.size(); i++) {
			for (int j = 0; j < in.get(i).length(); j++) {
				if (in.get(i).charAt(j) == '#') {
					pois.add(new IntPair(i, j));
				}
			}
		}
		int count = 0;
		for (int i = 0; i < pois.size(); i++) {
			var p1 = pois.get(i);
			for (int j = i + 1; j < pois.size(); j++) {
				var p2 = pois.get(j);
				if (p1.first >= p2.first || p1.second >= p2.second || (p2.first - p1.first != p2.second - p1.second)) {
					continue;
				}
				var p3 = new IntPair(p1.first, p2.second);
				if (in.get(p3.first).charAt(p3.second) != '#') {
					continue;
				}
				var p4 = new IntPair(p2.first, p1.second);
				if (in.get(p4.first).charAt(p4.second) != '#') {
					continue;
				}
				count++;
			}
		}
		return count;
	}

	@Override
	public Object part2() {
		int count = 0;
		for (int i = 0; i < pois.size(); i++) {
			var p1 = pois.get(i);
			for (int j = i + 1; j < pois.size(); j++) {
				var p2 = pois.get(j);
				for (int k = i + 1; k < pois.size(); k++) {
					if (j == k) {
						continue;
					}
					var p3 = pois.get(k);
					int d311 = p3.first - p1.first;
					int d212 = p2.second - p1.second;
					int d132 = p1.second - p3.second;
					int d211 = p2.first - p1.first;
					if (d311 != d212 || d132 != d211) {
						continue;
					}
					for (int m = i + 1; m < pois.size(); m++) {
						if (j == m || m == k) {
							continue;
						}
						var p4 = pois.get(m);
						int d431 = p4.first - p3.first;
						int d432 = p4.second - p3.second;
						if (d431 != d211 || d432 != d212) {
							continue;
						}
						count++;
					}
				}
			}
		}
		return count;
	}
}
