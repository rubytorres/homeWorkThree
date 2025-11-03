package myArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

public class CSArrayListTest {
    public static void main(String[] args) {
        Collection<String> testCollection = new CSArrayList<>();
        testCollection.add("A");
        testCollection.add("B");

        Iterator<String> iterator = testCollection.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println(testCollection.size());
        System.out.println(testCollection.contains("B"));
        System.out.println(((CSArrayList<String>) testCollection).indexOf("B"));

        //----------Part B------------
        //Verifying that a for-each loop throws `ConcurrentModificationException` when the list is modified during iteration.
        try{
            for(String letter: testCollection) {
                //modification:Adding a new element to testCollection
                testCollection.add("C");
            }
        }
        catch(ConcurrentModificationException e) {
            System.out.println("Caught ConcurrentModificationException");
        }
        //----------------------------

    }
}
