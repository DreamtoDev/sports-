package fanta.calcio.utility;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Utility {
	
    public static <T> List<T> uniqueBy(List<T> objects, Function<T, Object> keyExtractor) {
    	return new ArrayList<>(objects.stream().collect(
    		Collectors.toMap(
    			keyExtractor,
    			Function.identity(),
    			(a, b) -> a,
    			LinkedHashMap::new)
    		).values()
    	);
   }

}
