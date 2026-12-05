package de.monx.aoc.year26;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import de.monx.aoc.util.Day;

public class Y26D05 extends Day {

	String[] in = getInputString().split(" ");

	@Override
	public Object part1() {
		Set<Integer> sols = new HashSet<>();
		for (int i = 0; i < in.length; i++) {
			for (int j = 0; j < in.length; j++) {
				for (int k = 0; k < in.length; k++) {
					String[] ops = { in[i], in[j], in[k] };
					int res = evalOpts(ops);
//					System.out.println(Arrays.toString(ops) + " -> " + res);
					sols.add(res);
				}
			}
		}
		return sols.parallelStream().mapToInt(Integer::valueOf).sum();
	}

	@Override
	public Object part2() {
		Set<Integer> seen = new HashSet<>();
		ArrayDeque<Integer> stack = new ArrayDeque<>();
		stack.push(0);
		while (!stack.isEmpty()) {
			var num = stack.pop();
			if (seen.contains(num)) {
				continue;
			}
			seen.add(num);
			for (var s : in) {
				int newNum = eval(num, s);
				if (newNum > 9999 || seen.contains(newNum)) {
					continue;
				}
				stack.push(newNum);
			}
		}
		return seen.parallelStream().mapToInt(Integer::valueOf).sum();
	}

	Map<String, Integer> hash = new HashMap<>();

	int evalOpts(String[] ops) {
		if (hash.containsKey(Arrays.toString(ops))) {
			return hash.get(Arrays.toString(ops));
		}
		int ret = 0;
		for (var s : ops) {
			ret = eval(ret, s);
		}
		hash.put(Arrays.toString(ops), ret);
		return ret;
	}

	int eval(int ret, String s) {
		if (s.equals("[bksp]")) {
			return ret / 10;
		} else if (s.equals("[oct]")) {
			return Integer.valueOf(Integer.toString(ret, 8));
		} else if (s.charAt(1) == '*') {
			return ret * Character.getNumericValue(s.charAt(2));
		} else if (s.charAt(1) == '/') {
			return ret / Character.getNumericValue(s.charAt(2));
		} else if (s.charAt(2) == '-') {
			return Integer.valueOf((ret + "").replace( //
					Character.getNumericValue(s.charAt(1)) + "", //
					Character.getNumericValue(s.charAt(4)) + ""));
		} else {
			return (ret * 10) + Character.getNumericValue(s.charAt(1));
		}
	}

}
