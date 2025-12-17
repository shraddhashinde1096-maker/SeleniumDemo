package maven.practice.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JavaStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <String> names = new ArrayList <String> ();
		names.add("Abdul");
		names.add("komal");
		names.add("Arvind");
		names.add("Akram");
		names.add("yash");
		
		long a= names.stream().filter(s -> s.startsWith("A")).count();
		System.out.println(a);
		
		//Stream.of("Abhi","don","komal","Ankit").map(s -> s.toUpperCase()).forEach(s -> System.out.println(s));
		Stream.of("Abhi","don","komal","Ankit").sorted().map(s -> s.concat("ing")).forEach(s -> System.out.println(s));
		
		String lists [] = {"saheli", "Abhijit", "Akshay", "chiki", "Adam"};
		List <String> nam = Arrays.asList(lists);
		nam.stream().filter(s -> s.startsWith("A")).map(s -> s.toUpperCase()).sorted().forEach(s -> System.out.println(s));
		
		
		ArrayList <String> exp = new ArrayList <String> ();
		exp.add("Austria");
		exp.add("Europe");
		exp.add("Afganistan");
		exp.add("India");
		exp.add("London");
		
		boolean val = exp.stream().anyMatch(s -> s.equalsIgnoreCase("India"));
		System.out.println(val);
		
		List <String> newList= exp.stream().collect(Collectors.toList());
		
		System.out.println(newList.get(2));
		
		
		List <Integer> number = Arrays.asList(2, 2, 4, 1, 5, 7);
		number.stream().distinct().forEach(s -> System.out.print(s));
		
		
	}

}
