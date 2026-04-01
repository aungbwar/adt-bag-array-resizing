public interface BagInterface<T> {

  public int getCurrentSize();            // good

  public int getFrequencyOf(T anEntry);   // good

  public T[] toArray();                   // question

  public boolean add(T anEntry);          // good

  public boolean isFull ();               // good

  public boolean isEmpty();               // good

  public boolean remove(T anEntry);       // good

  public T remove();                      // good

  public void clear();                    // good
               
  public boolean contains(T anEntry);     // good

  public int getTotalCost();              // good

  public int getTotalItem();              // good

  public int getBagCapacity();            // good

} 