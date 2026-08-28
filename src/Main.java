import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Store store = new Store();

        int choice;

        do {
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Display All Products");
            System.out.println("4. Search Product by ID");
            System.out.println("5. Show All Categories");
            System.out.println("6. Display Products Ordered by Price");
            System.out.println("7. Create Order");
            System.out.println("8. Add Item to Order");
            System.out.println("9. Remove Item from Order");
            System.out.println("10. Display Order");
            System.out.println("11. Add Order to Shipping List");
            System.out.println("12. Ship Next Order");
            System.out.println("13. Cancel Order");
            System.out.println("14. Search Order by ID");
            System.out.println("15. Add Review to a Product");
            System.out.println("16. Show All Reviews for a Product");
            System.out.println("17. Remove Out-of-Stock Products");
            System.out.println("18. Display Orders Ordered by Total");
            System.out.println("19. Exit");
            choice = input.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter product ID: ");
                    int productId = input.nextInt();

                    input.nextLine();

                    System.out.print("Enter product name: ");
                    String name = input.nextLine();

                    System.out.print("Enter price: ");
                    double price = input.nextDouble();

                    input.nextLine();

                    System.out.print("Enter category: ");
                    String category = input.nextLine();

                    System.out.print("Enter stock quantity: ");
                    int stock = input.nextInt();

                    Product product = new Product(productId, name, price, category, stock);

                    store.addProduct(product);

                    break;

                case 2:

                    System.out.print("Enter product ID to remove: ");

                    int removeId = input.nextInt();

                    store.removeProduct(removeId);

                    break;

                case 3:

                    store.displayAllProducts();

                    break;

                case 4:

                    System.out.print("Enter product ID: ");

                    int searchProductId = input.nextInt();

                    store.searchProduct(searchProductId);

                    break;

                case 5:

                    store.showCategories();

                    break;

                case 6:

                    store.displayProductsByPrice();

                    break;

                case 7:

                    System.out.print("Enter order ID: ");

                    int orderId = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter customer name: ");

                    String customerName = input.nextLine();

                    store.createOrder(orderId, customerName);

                    break;

                case 8:

                    System.out.print("Enter order ID: ");

                    int addOrderId =
                            input.nextInt();

                    System.out.print("Enter product ID: ");

                    int addProductId = input.nextInt();

                    System.out.print("Enter quantity: ");

                    int quantity = input.nextInt();

                    store.addItemToOrder(addOrderId, addProductId, quantity);

                    break;

                case 9:

                    System.out.print("Enter order ID: ");

                    int removeOrderId = input.nextInt();

                    System.out.print("Enter product ID: ");

                    int removeProductId = input.nextInt();

                    store.removeItemFromOrder(removeOrderId, removeProductId);

                    break;

                case 10:

                    System.out.print("Enter order ID: ");

                    int displayOrderId = input.nextInt();

                    store.displayOrder(displayOrderId);

                    break;

                case 11:

                    System.out.print("Enter order ID: ");

                    int shippingOrderId = input.nextInt();

                    store.addOrderToShipping(shippingOrderId);

                    break;

                case 12:

                    store.shipNextOrder();

                    break;

                case 13:

                    System.out.print("Enter order ID: ");

                    int cancelOrderId = input.nextInt();

                    store.cancelOrder(cancelOrderId);

                    break;

                case 14:

                    System.out.print("Enter order ID: ");

                    int searchOrderId = input.nextInt();
                    store.searchOrder(searchOrderId);

                    break;

                case 15:

                    System.out.print("Enter product ID: ");

                    int reviewProductId = input.nextInt();

                    input.nextLine();

                    System.out.print("Enter customer name: ");

                    String reviewCustomer = input.nextLine();

                    System.out.print("Enter comment: ");

                    String comment = input.nextLine();

                    store.addReview(reviewProductId, reviewCustomer, comment);

                    break;

                case 16:

                    System.out.print(
                            "Enter product ID: "
                    );

                    int productReviewId =
                            input.nextInt();

                    store.showReviewsForProduct(productReviewId);

                    break;

                case 17:

                    store.removeOutOfStockProducts();

                    break;

                case 18:

                    store.displayOrdersByTotal();

                    break;

                case 19:

                    System.out.println("Program terminated");

                    break;
            }

        } while (choice != 19);
    }
}