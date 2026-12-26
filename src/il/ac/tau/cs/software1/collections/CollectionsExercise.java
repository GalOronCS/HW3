package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set ;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>() ;

		for (Map<Character, Set<String>> charSet : mapsList) {
			for (Character charac : charSet.keySet()) {
				Map<String, Integer> map = counts.get(charac) ;

				if (map == null) {
					map = new HashMap<>() ;
					counts.put(charac, map) ;
				}

				for (String s : charSet.get(charac)) {
					if (map.get(s) == null) {map.put(s, 1) ;}
					else {map.put(s, map.get(s) + 1) ;}
				}
			}
		}

		Map<Character, Integer> max = new HashMap<>() ;

		for (Character charac : counts.keySet()) {
			int max_charac = 0 ;
			Map<String, Integer> map_charac = counts.get(charac) ;

			for (String s : map_charac.keySet()) {
				int val = map_charac.get(s) ;

				if (val > max_charac) {max_charac = val ;}
			}
			
			max.put(charac, max_charac) ;
		}

		return max ;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst) ;

		Collections.sort(result, (a, b) -> Double.compare(Math.cos(a % p), Math.cos((b % p)))) ;

		return result ;
	}
}
