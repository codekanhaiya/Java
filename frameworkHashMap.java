

import java.util.HashMap;
import java.util.Map;

public class frameworkHashMap {
    public static void main(String[] args){

        Map<Integer,String> namesMap = new HashMap();
        namesMap.put(2,"Shashank");
        namesMap.put(45,"Rahul");
        namesMap.put(23,"Neha");
        namesMap.put(22,"Sunita");

        System.out.println(namesMap.get(2));
        System.out.println("_________________________________");
        String name=namesMap.get(45);
        System.out.println(name);
        System.out.println("_________________________________");

        for (Map.Entry entry: namesMap.entrySet())
            System.out.println(entry.getKey() + " " + entry.getValue());
    }
}






//Here are a few commonly used methods to perform operations on the ArrayList:
//
//void add(int index, Object element): It is used to insert the specified element at the specified position index in a list
//remove(int index): Removes the element at the specified position in the list
//int size(): Returns the size of the list
//void clear(): It is used to remove all of the elements from this list
//int lastIndexOf(Object o): It is used to return the index in this list of the last occurrence of the specified element, or -1 if the list does not contain this element
//Object[] toArray(): It is used to return an array containing all of the elements in this list in the correct order
//boolean add(Object o): It is used to append the specified element to the end of a list
//int indexOf(Object o): It is used to return the index in this list of the first occurrence of the specified element, or -1 if the List does not contain this element
//Few more methods to perform operations on HashMap:
//
//void clear(): It is used to remove all of the mappings from this map
//boolean containsKey(Object key): It is used to return true if this map contains a mapping for the specified key
//boolean containsValue(Object value): It is used to return true if this map maps one or more keys to the specified value
//boolean isEmpty(): It is used to return true if this map contains no key-value mappings
//Set entrySet(): It is used to return a collection view of the mappings contained in this map
//Set keySet(): It is used to return a set view of the keys contained in this map
//int size(): It is used to return the number of key-value mappings in this map

//Apart from List and Map, there are various other interfaces that are a part of the Java Collection Framework:
//
//Set
//
//It is very similar to List interface but a Set cannot contain duplicate elements whereas a List can contain duplicate entries.
//
//
//Queue
//
//It is a collection that follows a principle of FIFO i.e. First In First Out. According to FIFO,
// the element that enters the Queue first will be removed from Queue first.
// It can be compared to a queue in front of a ticket counter where each person is served on the basis of first come,
// first serve basis i.e. a person who joins the queue first leaves the queue first after getting served.
//
//Deque
//
//Deques can be used both as FIFO (first-in, first-out) and LIFO (last-in, first-out). In a deque,
// all new elements can be inserted, retrieved, and removed at both ends.
//
//Curious to know more? Check this official documentation of Collections: https://docs.oracle.com/javase/tutorial/collections/interfaces/index.html