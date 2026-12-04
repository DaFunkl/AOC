package de.monx.aoc.year25;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import de.monx.aoc.util.Day;

public class Y25D12 extends Day {

	List<String> in = getInputList();
	List<char[][]> grids = new ArrayList<>();
	List<int[][]> instrs = new ArrayList<>();

	@Override
	public Object part1() {
		init();
		return null;
	}

	@Override
	public Object part2() {
		return null;
	}

	void init() {
		char[][] car = null;
		int cc = 0;
		for (var l : in) {
			if (l.isBlank()) {
				if (car == null) {
					continue;
				}
				grids.add(car);
				car = null;
			} else if (l.contains("x")) {
				var sa = l.split(": ");
				instrs.add(new int[][] { //
						Arrays.stream(sa[0].split("x")).mapToInt(Integer::valueOf).toArray(), //
						Arrays.stream(sa[1].split(" ")).mapToInt(Integer::valueOf).toArray() //
				});
			} else {
				if (l.endsWith(":")) {
					car = new char[3][3];
					cc = 0;
				} else {
					car[cc++] = l.toCharArray();
				}
			}
		}
	}
}
