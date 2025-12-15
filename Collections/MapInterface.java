package Collections;

import java.util.*;

public class MapInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			Map<String, Integer> map = new HashMap<>();
			map.put("A", 1);
			map.put("B", 2);
			map.put("C", 3);
			map.put("D", 4);
				
			map.remove("D");
			
			System.out.println(map.get("C"));
			System.out.println(map.getOrDefault("R", 7));
			
			System.out.println(map.containsKey("R"));
			System.out.println(map.containsKey("C"));
			System.out.println(map.containsKey("D"));
			
			Map<Integer, List<Integer>> adj = new HashMap<>();
			
			//Idea of creating a adjacency matrix
			//if(adj.get(1) == null)
			//	adj.put(1, new ArrayList<>());
			//adj.get(1).add(3);
			
			//adj.computeIfAbsent(1, f -> new ArrayList<>()).add(2);
			
			
			//Iterating over a map
			Set<Map.Entry<String, Integer>> entrySet = map.entrySet();
			for(Map.Entry<String, Integer> entry: entrySet)
				System.out.println(entry.getKey() + ", " + entry.getValue());
			
			Set<String> keySets = map.keySet();
			for(String key: keySets)
				System.out.println(key + ", " + map.get(key));
			
			
			NavigableMap<String, Integer> tmap = new TreeMap<>(map);
			System.out.println(tmap);
			
			
			Set<Map.Entry<String, Integer>> tEntrySet = tmap.entrySet();
			for(Map.Entry<String, Integer> entry: tEntrySet)
				System.out.println(entry.getKey() + ", " + entry.getValue());
			
			Set<String> tKeySets = tmap.keySet();
			for(String key: tKeySets)
				System.out.println(key + ", " + map.get(key));
			
			System.out.println(tmap.ceilingEntry("C").getValue());
			
	}

}
