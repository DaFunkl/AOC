package de.monx.aoc.year25;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.monx.aoc.util.Day;
import de.monx.aoc.util.common.Pair;

public class Y25D11 extends Day {

	Map<String, Set<String>> dic = new HashMap<>();
	List<String[]> in = getInputList().stream().map(x -> x.split(": ")).toList();

	@Override
	public Object part1() {
		if (true) {
			return true;
		}
		for (var s : in) {
			Set<String> ss = new HashSet<>();
			Arrays.stream(s[1].split(" ")).forEach(ss::add);
			dic.put(s[0], ss);
		}
		Set<String> seen = new HashSet<>();
		ArrayDeque<List<String>> st = new ArrayDeque<>();
		st.add(List.of("you"));
		int amt = 0;
		while (!st.isEmpty()) {
			var c = st.pop();
			var k = Arrays.toString(c.toArray());
			if (seen.contains(k)) {
				continue;
			}
			seen.add(k);
			for (var n : dic.get(c.get(c.size() - 1))) {
				if (n.equals("out")) {
					amt++;
					continue;
				}
				var nl = new ArrayList<String>();
				c.forEach(nl::add);
				nl.add(n);
				st.add(nl);
			}
		}
		return amt;
	}

	@Override
	public Object part2() {
		for (var s : in) {
			Set<String> ss = new HashSet<>();
			Arrays.stream(s[1].split(" ")).forEach(ss::add);
			dic.put(s[0], ss);
		}
//		Set<String> seen = new HashSet<>();
		ArrayDeque<Pair<Set<String>, String>> st = new ArrayDeque<>();
		st.add(new Pair<>(Set.of("svr"), "svr"));
		int amt = 0;
		int cc = 0;
		while (!st.isEmpty()) {
			if (cc++ % 50 == 0) {
				System.out.println(cc + " / " + amt + " / " + st.size());
			}
			var c = st.pop();
//			var k = Arrays.toString(c.toArray());
//			if (seen.contains(k)) {
//				continue;
//			}
//			seen.add(k);
			for (var n : dic.get(c.getSecond())) {
				if (c.getFirst().contains(n)) {
					continue;
				}
				if (n.equals("out")) {
					if (c.getFirst().contains("dac") && c.getFirst().contains("fft")) {
						amt++;
					}
					System.out.println(amt + "/t" + st.size());
					continue;
				}
				var nl = new HashSet<String>();
				c.getFirst().forEach(nl::add);
				nl.add(n);
				st.add(new Pair<>(nl, n));
			}
		}
		return amt;
	}
}
