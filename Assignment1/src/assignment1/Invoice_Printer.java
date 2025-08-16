package assignment1;
public class Invoice_Printer {
    private String itemName;
    private int quantity;
    private double pricePerUnit;

    
    public InvoicePrinter(String itemName, int quantity, double pricePerUnit) {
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
        InvoicePrinter item1 = new InvoicePrinter("Notebook", 5, 40.50);
        InvoicePrinter item2 = new InvoicePrinter("Pen", 10, 15.25);

        item1.printInvoice();
        item2.printInvoice();
    }
}


