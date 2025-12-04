public class SelfPayKiosk{
   private final double SALES_TAX = 0.07;
   private int numCust; 
   private double amtDue;
   private double totalSales;
   private boolean checkedOut;
  


   // Constructor // complete constructor and initialize all field to 0 
   public SelfPayKiosk(){
      this.numCust = 0;
      this.amtDue = 0.0;
      this.totalSales = 0.0;
      
      
   } 

   // Return total daily sales    // do this one 
   public double getTotalSales() {
      /* Update the return statment */        
      return this.totalSales;
   }

   // Return current amount due // do this one     
   public double getAmountDue() {
      /* Update the return statment */        
      return this.amtDue;
   }

   // Return number of customers served  // update this one    
   public int getNumCustomers() {
      /* Update the return statment */        
      return this.numCust;
   } 
    
   // Scan one item  // increase amount due by price only if positive 
   public void scanItem(double price) {   
      /* Complete the method */ 
      if (price > 0) {
         this.amtDue += price;
      }
   }

   // Apply sales tax to current purchases 
   //Multiply amount due by SALES_TAX and add to amount due.
   public void checkOut() {
      /* Complete the method */ 
      double n;
      n = this.amtDue * SALES_TAX;
      this.amtDue += n;
      this.checkedOut = true;
      
   }

   // Cancel current purchases    
   public void cancelTransaction() {
      /* Complete the method */ 
      if (checkedOut == false) {
         this.amtDue = 0.0;
      }
   }

   // Reset register for the day    
   public void resetKiosk() {      
      /* Complete the method */ 
      // set all privatre fields to zero
      this.numCust = 0;
      this.amtDue = 0.0;
      this.totalSales = 0.0;
   }  

   // Apply payment to amount due 
   public void makePayment(double payment) {
      /* Complete the method */ 
      /* if parameter payment is enough to pay for amount due then (>=) 
      then increase total sales by amtDue*/
      if (payment > this.amtDue) {
         this.totalSales += this.amtDue;
         this.numCust += 1;
         this.amtDue = 0.0; 
      }
      
      else if (payment < 0) {
         this.totalSales = 0.0;
      }

      // else statmement to handle if the payment is not enough
      else {
         this.totalSales += payment;
         this.amtDue -= payment; 
         this.checkedOut = false;
      }
   }
   
   // Simulate multiple transactions
   public void simulateSales(int numSales, double initialPrice, double incrPrice) {
      /* Complete the method */ 
      
      // loop for the multiple number of sales.
      for (int i = 0; i < numSales; i++) {
         scanItem(initialPrice);
         checkOut();
         // variable to hold the value of the payment amount thats 1 more than the amount due
         double oneMore = this.amtDue +1;
         if (checkedOut == true ) {
            makePayment(oneMore);
         }
         initialPrice += incrPrice;
      }
   }
   public class LabProgram {
   public static void main(String[] args) {
      SelfPayKiosk kiosk = new SelfPayKiosk();
      
      // Test basic operations
      kiosk.scanItem(20.49);
      kiosk.checkOut();
      kiosk.makePayment(25.20);
      System.out.println("Number of customers: " + kiosk.getNumCustomers());
      System.out.printf("Amount due: %.2f\n", kiosk.getAmountDue());
      System.out.printf("Total Sales: %.2f\n", kiosk.getTotalSales());
 
      // Add statements as methods are completed to support development mode testing
      
      
      // Test simulateSales()
      kiosk.resetKiosk();
      kiosk.simulateSales(100, 5, 2.5); 
      System.out.println("Number of customers: " + kiosk.getNumCustomers());
      System.out.printf("Amount due: %.2f\n", kiosk.getAmountDue());
      System.out.printf("Total Sales: %.2f\n", kiosk.getTotalSales());
   }
}
}


