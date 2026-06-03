package collection;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Occureance_of_car {

	public static void main(String[] args) {
		// TODO Auo-generaed method sub
String str="// TODO Auto-generated method sub";
		
		// 1) this is first way if you want store values in map (key value ) pair 
		Map<String, Long> map=Arrays.stream(str.split(""))
							.collect(Collectors.groupingBy(Function.identity() ,Collectors.counting()))
							.entrySet().stream().filter(x->x.getValue()>2)
							.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		
	System.out.println("Geting value into map => "+map);
	
	
	
	
	//2) if we want to convert our output into List or Set then
	
	
	List<Map.Entry<String, Long>> map2= Arrays.stream(str.split(""))
			.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
			.entrySet()
			.stream()
			.filter(f->f.getValue()>2)
			.collect(Collectors.toList());

	System.out.println("map to list convert => "+map2);
	}

}
