public class ProductClient {
   
   public static void main(String args[]){
      String name = "Apple";
      double price = 0.40;
      int num = 3;
      Product p = new Product(name, price, num);
      String name1 = "Granny Smith";
      double price1 = 0.50;
      int count1 = 6;
      Product q = new Product(name1, price1, count1);
      System.out.println(q.getCode());

      // Test 1 - Are instance variables set/returned properly?
      System.out.println("Name: " + p.getCode());   // Should be 'Apple'
      System.out.printf("Price: %.2f\n", p.getPrice()); // Should be '0.40'
      System.out.println("Count: " + p.getCount()); // Should be 3
      System.out.println();

      // Test 2 - Are instance variables set/returned properly after adding and selling?
      num = 10;
      p.addInventory(num);
      num = 5;
      p.sellInventory(num);
      System.out.println("Name: " + p.getCode()); // Should be 'Apple'
      System.out.printf("Price: %.2f\n", p.getPrice()); // Should be '0.40'
      System.out.println("Count: " + p.getCount()); // Should be 8
      System.out.println();

      // Test 3 - Do setters work properly?
      name = "Golden Delicious";
      p.setCode(name);
	   price = 0.55;
      p.setPrice(price);
      num = 4;
      p.setCount(num);
      System.out.println("Name: " + p.getCode()); // Should be 'Golden Delicious'
      System.out.printf("Price: %.2f\n", p.getPrice()); // Should be '0.55'
      System.out.println("Count: " + p.getCount()); // Should be 4

      // Test 4 - Does costsMoreThan work? p should cost more than q
      if (p.costsMoreThan(q)) {
          System.out.println(p.getCode() + " costs more than " + q.getCode());
      } else {
          System.out.println(p.getCode() + " does not cost more than " + q.getCode());
      }
    
   }
   
}
