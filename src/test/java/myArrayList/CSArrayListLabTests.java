package myArrayList;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class CSArrayListLabTests {

    //-----------PART B--------------
    @Test
    @DisplayName("The for each loop successfully throws 'ConcurrentModificationException' when the list is modified during iteration")
    void testFailFastIterator(){
        CSArrayList<String> list = new CSArrayList<>();
        list.add("E");
        list.add("Y");
        list.add("E");

        assertThrows(ConcurrentModificationException.class, () -> {
            for(String s : list){
                list.remove(1);
            }
        });
    }
    //------------------------------


    @Test
    @DisplayName("Adding elements at index 0, size, and size - 1 works correctly")
    void testEdgeIndexCases() {
        CSArrayList<String> list = new CSArrayList<>();
        list.add("U");
        list.add("B");

        //index 0
        assertEquals("U",list.getFirst());
        list.addFirst("R");
        assertEquals("R", list.getFirst());

        //index size
        list.add(list.size(), "Y");
        assertEquals(4, list.size());
        assertEquals("[R, U, B, Y]", list.toString());

        //index size - 1
        list.add(list.size() - 1, "A");
        assertEquals("[R, U, B, A, Y]", list.toString());

    }

    @Test
    @DisplayName("Add all method works when a new string list is added to a different list")
    void testAddAll() {
        CSArrayList<String> list = new CSArrayList<>();
        list.add("C");
        list.add("A");
        list.add("T");

        Collection<String> newList = Arrays.asList("A", "B", "C");
        list.addAll(1, newList);
        assertEquals(6, list.size());
        assertEquals("[C, A, B, C, A, T]", list.toString());


    }

    @Test
    @DisplayName("successfully tested multiple resizes")
    void testMultipleResizes(){
        CSArrayList<Integer> list = new CSArrayList<>();
        for(int i = 0; i < 100; i++) {
            list.add(i);
        }

            assertEquals(100, list.size());
            assertEquals(0, list.getFirst());
            assertEquals(99, list.get(99));

    }

    @Test
    @DisplayName("Test will not run because the indexOf method in CSArrayList does not check for null correctly")
    void testSearchWithDuplicatesAndNulls(){
        CSArrayList<String> list = new CSArrayList<String>();
        list.add("F");
        list.add(null);
        list.add("U");
        list.add(null);
        list.add("N");
        list.add("N");
        list.add("Y");

        //indexOf("N") will return the index of the first N
        assertEquals(4,list.indexOf("N"));
        //This will not work because list has null
        assertEquals(1,list.indexOf(null));
    }

    @Test
    @DisplayName("remove(Object) removes an element present in the array and returns true")
    void testRemoveObjectPresent(){
        CSArrayList<String> list = new CSArrayList<>();
        list.add("A");
        list.add("B");

        assertTrue(list.remove("A"));
        assertEquals("[B]", list.toString());
    }

    @Test
    @DisplayName("remove(Object) returns false when you try to remove an absent element")
    void testRemoveObjectAbsent(){
        CSArrayList<String> list = new CSArrayList<>();
        list.add("T");

        assertFalse(list.remove("O"));
        assertEquals("[T]", list.toString());
    }






}