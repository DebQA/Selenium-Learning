package org.example;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsLearning {
    //count the no. of names starting with Alphabet 'A' in list
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<String>();
        names.add("Abhijeet");
        names.add("Babu");
        names.add("Rahu");
        names.add("Abhishek");
        names.add("Alekhya");

        ArrayList<String> namesOne = new ArrayList<String>();
        namesOne.add("Deba");
        namesOne.add("Bablu");
        namesOne.add("Rocky");
        namesOne.add("Teja");
        namesOne.add("Mampi");

        /*int count = 0;
        for(int i = 0; i<names.size(); i++){
            String actual = names.get(i);
            if(actual.startsWith("A")){
                count++;
            }
        }
        System.out.println("No. of Names with A: " + count);
    */
     //Using Streams API - scans list of data in parallely and prints the count of names with A
        long val = names.stream().filter(s->s.startsWith("A")).count();
        System.out.println(val);

        System.out.println("=============================================================");

        //print all the names greater than 4 in length
        names.stream().filter(s-> s.length() > 4).forEach(s-> System.out.println(s));

        System.out.println("=============================================================");

        //print only 1 or first name whos names length is greater than 4
        names.stream().filter(s -> s.length() > 4).limit(1).forEach(s -> System.out.println(s));

        System.out.println("=============================================================");

        //Using Stream MAP
        //print names with last letter as "a" and in Uppercase
        names.stream().filter(s-> s.endsWith("a")).map(s->s.toUpperCase())
                .forEach(s-> System.out.println(s));

        System.out.println("=============================================================");

        //print names in Uppercase and sorted
        names.stream().filter(s-> s.startsWith("A")).sorted().map(s->s.toUpperCase())
                .forEach(s-> System.out.println(s));

        System.out.println("=============================================================");

        //merging 2 diff list
        Stream<String> newStream = Stream.concat(names.stream(), namesOne.stream());
        newStream.sorted().forEach(s-> System.out.println(s));

        System.out.println("=============================================================");

        //print True or false if name match found
        Stream<String> newStreamOne = Stream.concat(names.stream(), namesOne.stream());
        boolean flag = newStreamOne.anyMatch(s-> s.equalsIgnoreCase("Bablu"));
        System.out.println(flag);

        System.out.println("=============================================================");

        //Stream Collect
        //list --> manipulate data --> get the result --> return back to list
        //namesOne.stream().filter(s -> s.endsWith("a")).map(s -> s.toUpperCase()).forEach(s-> System.out.println(s));
        List<String> str = namesOne.stream().filter(s-> s.endsWith("a")).map(s-> s.toUpperCase())
              .collect(Collectors.toList());
        System.out.println(str.getFirst());

        System.out.println("=============================================================");

        //print unique numbers and sort it.
        List<Integer> values = Arrays.asList(2,3,4,5,2,3,5,6,7,9);
        //values.stream().distinct().forEach(s-> System.out.println(s));
        Optional<Integer> a = values.stream().max(Comparator.naturalOrder());
        System.out.println("Max Value"  + a);

        System.out.println("=============================================================");

        //sort and print 3rd index
        List<Integer> list = values.stream().distinct().sorted().collect(Collectors.toList());
        System.out.println(list.get(2));
        System.out.println("=============================================================");
        boolean flagVal = namesOne.stream().anyMatch(s-> s.equalsIgnoreCase("Rocky"));
        System.out.println("Match Result: " +  flagVal);
    }
}
