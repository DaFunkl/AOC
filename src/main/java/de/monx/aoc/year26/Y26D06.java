package de.monx.aoc.year26;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.monx.aoc.util.Day;
import de.monx.aoc.util.common.pairs.IntPair;

public class Y26D06 extends Day {

	List<String> in = getInputList();
	Map<Integer, Set<Integer>> connections = new HashMap<>();
	Map<Integer, IntPair> miip = new HashMap<>();
	Map<IntPair, Integer> mipi = new HashMap<>();
	IntPair max = new IntPair();

	@Override
	public Object part1() {
		for (var x : in) {
			var x1 = Integer.valueOf(x.split("-")[0]);
			connections.putIfAbsent(x1, new HashSet<>());
			var spl = x.split("-")[1].split(",");
			for (var s : spl) {
				int xo = Integer.valueOf(s);
				connections.putIfAbsent(xo, new HashSet<>());
				connections.get(x1).add(xo);
				connections.get(xo).add(x1);
			}
		}
		formGrid();
		return mipi.get(max.div(2));
	}

	@Override
	public Object part2() {

		var dip = miip.get(2).sub(miip.get(1));
		var nip1 = new IntPair(47, 30);
		var nip2 = new IntPair(29, 59);
		var dnp = nip2.sub(nip1);

		var poi = miip.get(2026);

		IntPair dd = poi.sub(miip.get(1));
		if (Math.abs(dnp.first) != Math.abs(dip.first)) {
			dd.revi();
			dip.revi();
		}
		if (dnp.second == -dip.second) {
			dd.second = -dd.second;
		}
		if (dnp.first == -dip.first) {
			dd.first = -dd.first;
		}
		return nip1.add(dd);
	}

	void formGrid() {
		// start Corner
		var start = connections.keySet().stream().filter(x -> connections.get(x).size() == 2).findFirst().get();
		miip.put(start, new IntPair(0, 0));
		mipi.put(new IntPair(0, 0), start);
		int[] arr = connections.get(start).stream().mapToInt(Integer::valueOf).toArray();
		miip.put(arr[0], new IntPair(1, 0));
		mipi.put(new IntPair(1, 0), arr[0]);
		miip.put(arr[1], new IntPair(0, 1));
		mipi.put(new IntPair(0, 1), arr[1]);
		ArrayDeque<Integer> stack = new ArrayDeque<>();
		stack.addLast(arr[0]);
		stack.addLast(arr[1]);
		while (!stack.isEmpty()) {
			int cur = stack.removeFirst();
			arr = connections.get(cur).stream().mapToInt(Integer::valueOf).toArray();
			int prev = Arrays.stream(arr).filter(x -> miip.containsKey(x)).findFirst().getAsInt();
			int next = Arrays.stream(arr).filter(x -> x != prev && connections.get(x).size() < 4).findFirst()
					.getAsInt();
			if (miip.containsKey(next)) {
				continue;
			}
			IntPair ipn = miip.get(cur).clone();
			if (connections.get(cur).size() == 2) { // corner
				if (ipn.first == 0) {
					ipn.first++;
				} else {
					ipn.second++;
				}
			} else {
				ipn.muli(2);
				ipn.subi(miip.get(prev));
			}
			max.first = Math.max(max.first, ipn.first);
			max.second = Math.max(max.second, ipn.second);
			miip.put(next, ipn);
			mipi.put(ipn, next);
			stack.addLast(next);
		}
		// inner
		stack.push(connections.get(mipi.get(new IntPair(0, 1))) //
				.stream().filter(x -> !miip.containsKey(x)).findFirst().get());
		while (!stack.isEmpty()) {
			var cur = stack.removeFirst();
			if (miip.containsKey(cur)) {
				continue;
			}
			IntPair[] nei = (IntPair[]) connections.get(cur).stream() //
					.filter(x -> miip.containsKey(x)) //
					.sorted((o1, o2) -> miip.get(o1).manhattenDistance() - miip.get(o2).manhattenDistance()) //
					.limit(2).map(miip::get).toList().toArray(new IntPair[0]);
			var nip = nei[0].maxVals(nei[1]);
			miip.put(cur, nip);
			mipi.put(nip, cur);
			connections.get(cur).stream().filter(x -> !miip.containsKey(x)).forEach(stack::addLast);
		}
	}
}
