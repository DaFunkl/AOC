package de.monx.aoc.year25;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import de.monx.aoc.util.Day;
import de.monx.aoc.util.common.Pair;

public class Y25D10 extends Day {
	List<String> gil = getInputList();
	List<int[][]> in = init(); //

	boolean skip = true;

	@Override
	public Object part1() {
		if (skip) {
			return 479;
		}
		long ret = 0;
		for (int i = 0; i < in.size(); i++) {
			if (i % 10 == 0) {
				System.out.println(i + " / " + in.size() + " -> " + ret);
			}
			long s = sim1(in.get(i));
			ret += s;
		}
		return ret;
	}

	long sim1(int[][] circ) {
		long ret = Long.MAX_VALUE;
		ArrayDeque<Pair<int[], Integer>> stack = new ArrayDeque<>();
		stack.addFirst(new Pair<>(new int[circ[0].length], 0));
		while (!stack.isEmpty()) {
			var e = stack.pollLast();
			for (int i = 1; i < circ.length - 1; i++) {
				var cp = Arrays.copyOf(e.first, e.first.length);
				for (int n : circ[i]) {
					cp[n] = (cp[n] + 1) % 2;
				}
				boolean same = true;
				for (int n = 0; n < cp.length; n++) {
					if (cp[n] != circ[0][n]) {
						same = false;
						break;
					}
				}
				if (same) {
					return e.second + 1;
				}
				stack.addFirst(new Pair<>(cp, e.second + 1));
			}
		}
		return ret;
	}

	@Override
	public Object part2() {
		long ret = 0;
		for (int i = 0; i < in.size(); i++) {
			int[][] ok = in.get(i);
			if (i == 5) {
				System.out.println("here");
				print = true;
			}
			this.ret = Integer.MAX_VALUE;
			int s = sim2(ok, new int[ok[0].length], 0, 0);
			ret += s;
			System.out.println(i + " / " + in.size() + " -> " + ret);
		}
		return ret;
	}

	boolean print = false;
	int cc = 0;
	int ret = 0;

	int sim2(int[][] ok, int[] vs, int x, int r) {
		if (print && cc++ % 1_000_000 == 0) {
			System.out.println(Arrays.toString(vs) + " | " + x + " | " + r + " | " + this.ret);
			cc = 1;
		}
		int ret = Integer.MAX_VALUE;
		boolean done = true;
		for (int i = 0; i < vs.length; i++) {
			if (vs[i] != ok[ok.length - 1][i]) {
				done = false;
				break;
			}
		}
		if(done) {
			this.ret = r;
			return r;
		}
		if (x >= ok.length - 2) {
			return ret;
		}
		
		int[] cc = ok[x + 1];
		int max = fetchMax(ok, vs, x);
		int mm = max;
		for (int xi = x + 1; xi < ok.length - 1; xi++) {
			mm = Math.max(mm, fetchMax(ok, vs, x));
		}
		if(mm == 0) {
			return ret;
		}
//		int max = Integer.MAX_VALUE;
//		for (var i : cc) {
//			max = Math.min(max, ok[ok.length - 1][i] - vs[i]);
//			this.ret = max;
//		}
		for (int i = max; i >= 0; i--) {
			if (i + r >= ret) {
				continue;
			}
			int[] cv = Arrays.copyOf(vs, vs.length);
			for (var j : cc) {
				cv[j] += i;
			}
			ret = Math.min(ret, sim2(ok, cv, x + 1, r + i));
		}
		return ret;
	}

	int fetchMax(int[][] ok, int[] vs, int x) {
		int max = Integer.MAX_VALUE;
		int[] cc = ok[x + 1];
		for (var i : cc) {
			max = Math.min(max, ok[ok.length - 1][i] - vs[i]);
		}
		return max;
	}

	List<int[][]> init() {
		var ret = new ArrayList<int[][]>();
		for (var l : gil) {
			var sar = l.split(" ");
			for (int i = 0; i < sar.length; i++) {
				sar[i] = sar[i].substring(1, sar[i].length() - 1);
			}
			int[][] e = new int[sar.length][];
			e[0] = new int[sar[0].length()];
			for (int i = 0; i < sar[0].length(); i++) {
				if (sar[0].charAt(i) == '#') {
					e[0][i] = 1;
				}
			}
			for (int i = 1; i < sar.length; i++) {
				e[i] = Arrays.stream(sar[i].split(",")).mapToInt(Integer::valueOf).toArray();
			}
			ret.add(e);
		}
		return ret;
	}
}
