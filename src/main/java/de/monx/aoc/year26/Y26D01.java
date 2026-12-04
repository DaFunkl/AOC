package de.monx.aoc.year26;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import de.monx.aoc.util.Day;

public class Y26D01 extends Day {

	List<Integer> in = getInputList().stream().map(Integer::valueOf).toList();
	int[] d = new int[1000];
	Set<Integer> s = new HashSet<>();

	@Override
	public Object part1() {
		for(var i : in) {
			s.add(i);
			d[i]++;
		}
		return s.stream().sorted(new Comparator<Integer>() {
			@Override
			public int compare(Integer o1, Integer o2) {
				return d[o2] - d[o1];
			}
		}).limit(3).reduce(1, (a,b) ->  a*b);
	}

	@Override
	public Object part2() {
		return s.stream().sorted(new Comparator<Integer>() {
			@Override
			public int compare(Integer o1, Integer o2) {
				return d[o1] - d[o2];
			}
		}).limit(3).reduce(1, (a,b) ->  a*b);
	}
}
