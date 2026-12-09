package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> countMap = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character c : map.keySet()) {
				if (!countMap.containsKey(c)) {
					countMap.put(c, new HashMap<>());
				}
				Map<String, Integer> cMap = countMap.get(c);
				for (String str : map.get(c)) {
					if (!cMap.containsKey(str)) {
						cMap.put(str, 1);
					} else {
						cMap.put(str, cMap.get(str) + 1);
					}
				}

			}
		}
		Map<Character, Integer> resultMap = new HashMap<>();
		for (Character c : countMap.keySet()) {
			int maxVal = 0;
			for (int val : countMap.get(c).values()) {
				if (val > maxVal) {maxVal = val;}
			}
			resultMap.put(c, maxVal);
		}
		return resultMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, new WeirdComparator(p));
		return result;
	}

	private static class WeirdComparator implements Comparator<Integer> {
		private int p;

		public WeirdComparator(int p) {this.p = p;}

		@Override
		public int compare(Integer a, Integer b) {
			return Double.compare(Math.cos(a % p), Math.cos(b % p));
		}
	}

}


