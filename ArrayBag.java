import java.util.Arrays;

public class ArrayBag<T extends Item> implements BagInterface<T> {

  private static final int MAX_CAPACITY = 10000;
  private static final int DEFAULT_CAPACITY = 5;

  private T[] bag;
  private boolean integrityOK = false;
  
  private int numberOfEntries = 0;
  private int totalCost = 0;
  
  private void checkIntegrity() {
    if (!integrityOK) {
      throw new SecurityException("ArrayBag object is corrupt.");
    }
  }

  public ArrayBag() { 
    this(DEFAULT_CAPACITY); 
  }

  public ArrayBag (int desiredCapacity) {

    if (desiredCapacity <= MAX_CAPACITY) {
      numberOfEntries = 0;
      @SuppressWarnings("unchecked")
      T[] tempBag = (T[]) new Item[desiredCapacity];
      bag = tempBag;
      integrityOK = true;
    }
    else {
      throw new IllegalStateException("Attempt to create a bag whose" +
        " capacity exceeds allowed maximum)"
      );
    }
  }

  private void checkCapacity(int capacity) {
    if (capacity >= MAX_CAPACITY) {
      throw new IllegalStateException ("Attempt to create a bag whose "+ 
      "capacity exceeds allowed. Maximum of: "
      + MAX_CAPACITY);
    }
  }

  private void doubleCapacity() {
    int newLength = bag.length * 2;
    checkCapacity(newLength);
    bag = Arrays.copyOf(bag, newLength);
  }

  public boolean add(T anEntry) {

    checkIntegrity();
    if (isFull()) {
      System.out.println("Bag size increased!");
      doubleCapacity();
    }

    totalCost += anEntry.getPrice();
    bag[numberOfEntries] = anEntry;
    numberOfEntries++;
    return true;
  }

  public T[] toArray() {
    return (T[]) Arrays.copyOf(bag, numberOfEntries);
  }

  public boolean isFull() {
    return numberOfEntries == bag.length;
  }

  public boolean isEmpty() {
    return numberOfEntries == 0;
  }
  
  public int getCurrentSize() {
    return numberOfEntries;
  }
  
  public int getFrequencyOf(T anEntry) {

    checkIntegrity();
    int count = 0;

    for (int index = 0; index < numberOfEntries; index++) {
      if (bag[index].equals(anEntry)) {
        count++;
      }
    }
    return count;
  }

  private int getIndexOf(T anEntry) {
    for (int i = 0; i < numberOfEntries; i++) {
      if (bag[i].equals(anEntry)) {
        return i;
      }
    }

    return -1;
  }

  private T removeEntry(int givenIndex) {

    T result = null;

    if (!isEmpty() && (numberOfEntries > 0)) {
      result = bag[givenIndex];
      totalCost -= result.getPrice();
      bag[givenIndex] = bag[numberOfEntries - 1];
      bag[numberOfEntries - 1] = null;
      numberOfEntries--;
    }
    return result;
  }

  public boolean remove (T anEntry) {                 // question
    checkIntegrity();
    T result = removeEntry(getIndexOf(anEntry));
    return anEntry.equals(result);
  }

  public T remove () {                                // question 
    checkIntegrity();
    T result = removeEntry(numberOfEntries - 1);
    return result;
  }
  
  public boolean contains(T anEntry) { // --
     return getIndexOf(anEntry) >= 0;
  }

  public void clear () {
    while (!isEmpty()) {
      remove();
    }
  } 

  public int getTotalCost() {
    return totalCost;
  }

  public int getTotalItem() {
    return numberOfEntries;
  }

  public int getBagCapacity(){
    return bag.length;
  }
}