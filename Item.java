public class Item {
  
  private String description;
  private int price;

  public Item(String productDescription, int productPrice) {
    description = productDescription;
    price = productPrice;
  }

  public String getDescription() {return description; }

  public int getPrice() {return price; }

  //  question??
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || !(o instanceof Item)) return false;
    
    Item other = (Item) o;
    return description.equals(other.description) && price == other.price;
  }

  public String toString() {
    return description + "\t$" + price ; 
  }
  
}
