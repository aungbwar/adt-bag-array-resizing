import java.util.Arrays;

public class OnlineShopper {
  public static void main(String[] args) {
    
    Item[] items = {new Item("Computer 1", 1000),
                    new Item("Computer 2", 1000),
                    new Item("Computer 3", 1000),
                    new Item("Computer 4", 1000),
                    new Item("Computer 5", 1000)};

    BagInterface<Item> shoppingCart = new ArrayBag<>();
    
    for (int i = 0; i < items.length; i++) {
      Item tempItem  = items[i];
      shoppingCart.add(tempItem);
    }
    
    System.out.println("\n\nCurrent size: " + shoppingCart.getCurrentSize());
    System.out.println(Arrays.toString(shoppingCart.toArray())); // question

    System.out.println("\nIs full? : " + shoppingCart.isFull());
    System.out.println("Is empty? : " + shoppingCart.isEmpty()+ "\n");

    shoppingCart.remove(new Item("Computer 5", 1000));
    shoppingCart.add(new Item("Computer 3", 1000));
    shoppingCart.add(new Item("Computer 3", 1000));
  

    System.out.println("\n----------------------");
    System.out.println("# of \"Computer 3\" is: " + 
    shoppingCart.getFrequencyOf(new Item("Computer 3", 1000)));
    System.out.println("Bag has \"Computer 5\" ?: " + 
    shoppingCart.contains(new Item("Computer 5", 1000)));

    System.out.println("\n------ CHECKOUT ------");
    for (Item item : shoppingCart.toArray()) {
      System.out.println(item);
    }
    System.out.println("----------------------");
    System.out.println("Total cost:\t$" + shoppingCart.getTotalCost());
    System.out.println("\nTotal Items\t:" + shoppingCart.getTotalItem());
    System.out.println("Bag size\t:" + shoppingCart.getBagCapacity());

  }
}
