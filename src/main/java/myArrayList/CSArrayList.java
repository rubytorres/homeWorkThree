package myArrayList;

import java.util.Arrays;
import java.util.AbstractList;
import java.util.Collection;

/**
 *  This class implements some of the methods of the Java
 *  ArrayList class.
 * @param <E> The element type
 *  @author .
 */
public class CSArrayList<E> extends AbstractList<E> {
    // Data Fields

    /** The default initial capacity */
    private static final int INITIAL_CAPACITY = 10;
    /** The underlying data array
     *  private E[] theData declares a private array that can hold objects of a type specified by the generic parameter E. This is a common pattern in implementing generic data structures like lists, stacks, queues, where the underlying storage is an array, and the type of elements stored is flexible.*/
    private E[] theData;
    /** The current size */
    private int size = 0;
    /** The current capacity */
    private int capacity = 0;

    //__________________PART A____________________
    @Override

    //Prints all elements
    public String toString(){
        if(size == 0){
            return "[]";
        }
        StringBuilder string = new StringBuilder("[");
        for(int i = 0; i < size; i++){
            string.append(theData[i]);
            if(i < size - 1){
                string.append(", ");
            }
        }
        string.append("]");
        return string.toString();
    }

    @Override
    //Clears the data array
    public void clear(){
        for(int i = 0; i <size; i++){
            theData[i] = null;

        }
        size = 0;
        modCount++;
    }

    @Override
    //Checks if the data array is empty
    public boolean isEmpty(){
        return size == 0;
    }

    @Override
    //Removes an object from the data array
    public boolean remove(Object obj){
        int index = indexOf(obj);
        if( index == -1){
            return false;
        }
        else{
            remove(index);
            modCount++;
            return true;
        }
    }

    // This method ensures us that the array capacity is large enough to hold the number of elements we want to add.
    public void ensureCapacity(int minCapacity){
        if(minCapacity > capacity){
            capacity = minCapacity;
            theData = Arrays.copyOf(theData, capacity);
        }
    }

    //This method reduces the capacity of the array to the current size
    public void trimToSize(){
        if(size < capacity){
            capacity = size;
            theData = Arrays.copyOf(theData, capacity);
        }
    }

    //--------------------------------------------

    /**
     * Construct an empty CSArrayList with the default
     * initial capacity
     */
    /*Java provides an annotation that enables you to compile the constructor without an error message. If you place the statement @SuppressWarnings("unchecked") before the constructor, the compiler warning will not appear*/
    @SuppressWarnings({"unchecked"})
    public CSArrayList() {
        capacity = INITIAL_CAPACITY;
        theData = (E[]) new Object[capacity];
    }


    /**
     * Construct an ArrayList<E> from any Collection whose elements are E or a subtype of E.
     * @param c The Collection
     */
    public CSArrayList(Collection<? extends E> c) {
        this.addAll(c);
    }

    /**
     * An empty CSArrayList with a specified initial capacity
     * @param capacity The initial capacity
     */
    @SuppressWarnings("unchecked")
    public CSArrayList(int capacity) {
        this.capacity = capacity;
        theData = (E[]) new Object[capacity];
    }


    /**
     * Add an entry to the data inserting it at the end of the list.
     * @param anEntry The value to be added to the list.
     * @return true since the add always succeeds
     */
    @Override
    public boolean add(E anEntry) {
        // if the size is equal to capacity we must first allocate a new array to hold the data and then copy the data to this new array with method reallocate
        if (size == capacity) {
            reallocate();
        }
        theData[size] = anEntry;
        size++;
        modCount++; //incrementing modCount
        return true;
    }

    /**
     * Add an entry to the data inserting it at index of the list.
     * @param index - The index of the item desired
     * @param anEntry The value to be added to the list.
     */
    public void add (int index, E anEntry) {
        if (index < 0 || index > size) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        if (size == capacity) {
            reallocate();
        }
        // Shift data in elements from index to size - 1
        for (int i = size; i > index; i--) {
            theData[i] = theData[i - 1];
        }
        // Insert the new item.
        theData[index] = anEntry;
        size++;
        modCount++; //incrementing modCount
    }

    //___________________PART C___________________

    public boolean addAll(int index, Collection<? extends E> c) {

        //Checks if index is out of bounds
        if(index < 0 || index > size) {
            throw new IndexOutOfBoundsException(index);
        }
        //Checks if c is a null or empty collection
        if(c == null || c.isEmpty()){
            return false;
        }

        int sizeOfCollection = c.size();
        //Uses ensureCapacity method to ensure that the array is large enough to hold all c elements
        ensureCapacity(size + sizeOfCollection);
        //Shifts all of theData array elements before adding the c elements
        System.arraycopy(theData, index, theData, index + sizeOfCollection, size - index);

        //Copying the elements from c to theData starting from index value
        int i = index;
        for(E element: c){
            theData[i] = element;
            i++;
        }
        size += sizeOfCollection; //updating size
        modCount++; //incrementing modCount
        return true;

    }
    //____________________________________________

    /**
     * Get a value in the array based on its index.
     * @param index - The index of the item desired
     * @return The contents of the array at that index
     * @throws ArrayIndexOutOfBoundsException - if the index
     *         is negative or if it is greater than or equal to the
     *         current size
     */
    @Override
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        return theData[index];
    }

    /**
     * Set the value in the array based on its index.
     * @param index - The index of the item desired
     * @param newValue - The new value to store at this position
     * @return The old value at this position
     * @throws ArrayIndexOutOfBoundsException - if the index
     *         is negative or if it is greater than or equal to the
     *         current size
     */
    @Override
    public E set(int index, E newValue) {
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        E oldValue = theData[index];
        theData[index] = newValue;
        return oldValue;
    }

    /**
     * Remove an entry based on its index
     * @param index - The index of the entry to be removed
     * @return The value removed
     * @throws ArrayIndexOutOfBoundsException - if the index
     *         is negative or if it is greater than or equal to the
     *         current size
     */
    @Override
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        E returnValue = theData[index];
        for (int i = index + 1; i < size; i++) {
            theData[i - 1] = theData[i];
        }
        size--;
        modCount++; //incrementing modCount
        return returnValue;
    }

    /**
     * Allocate a new array that is twice the size of the current array. Copies the contents of the current array to the new one using .copyOf
     */
    private void reallocate() {
        capacity = 2 * capacity;
        theData = Arrays.copyOf(theData, capacity);
    }

    /**
     * Get the current size of the array
     * @return The current size of the array
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Returns the index of the first occurrence of the specified element
     * in this list, or -1 if this list does not contain the element
     * @param item The object to search for
     * @return The index of the first occurrence of the specified item
     *         or -1 if this list does not contain the element
     */
    @Override
    public int indexOf(Object item) {
        for (int i = 0; i < size; i++) {
            if (theData[i] == null && item == null) {
                return i;
            }
            if (item.equals(theData[i])) {
                return i;
            }
        }
        return -1;
    }


}

