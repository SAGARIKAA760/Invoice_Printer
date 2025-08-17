package assignment1;
public class Invoice_Printer {
    private String itemName;
    private int quantity;
    private double pricePerUnit;

    
    public Invoice_Printer(String itemName, int quantity, double pricePerUnit) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
    }

    
    public double calculateTotal() {
        return quantity * pricePerUnit;
    }

    
    public void printInvoice() {
        System.out.println("--------------- INVOICE ---------------");
        System.out.println("Item Name   : " + itemName);
        System.out.println("Quantity    : " + quantity);
        System.out.println("Price/Unit  : $" + pricePerUnit);
        System.out.println("Total Price : $" + calculateTotal());
        System.out.println("---------------------------------------");
    }

    
    public static void main(String[] args) {
        Invoice_Printer item1 = new Invoice_Printer("Notebook", 5, 40.50);
        Invoice_Printer item2 = new Invoice_Printer("Pen", 10, 15.25);

        item1.printInvoice();
        item2.printInvoice();
    }
}


