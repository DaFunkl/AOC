package de.monx.aoc.year26;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

import de.monx.aoc.util.Day;

public class Y26D05 extends Day {

	String[] in = getInputString().split(" ");

	@Override
	public Object part1() {
		boolean[] nums = new boolean[1_000_000]; // pseudo set
		int res = 0;
		for (int i = 0; i < in.length; i++) {
			for (int j = 0; j < in.length; j++) {
				for (int k = 0; k < in.length; k++) {
					int ret = eval(0, in[i]);
					ret = eval(ret, in[j]);
					ret = eval(ret, in[k]);
					if (!nums[ret]) {
						res += ret;
					}
					nums[ret] = true;
				}
			}
		}
		return res;
	}

	@Override
	public Object part2() {
		boolean[] seen = new boolean[10_000]; // pseudo set
		ArrayDeque<Integer> stack = new ArrayDeque<>();
		stack.push(0);
		int ret = 0;
		while (!stack.isEmpty()) {
			var num = stack.pop();
			if (seen[num]) {
				continue;
			}
			seen[num] = true;
			ret += num;
			for (var s : in) {
				int newNum = eval(num, s);
				if (newNum > 9999 || seen[newNum]) {
					continue;
				}
				stack.push(newNum);
			}
		}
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
