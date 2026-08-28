import java.util.ArrayList;

public class Order {

    private int orderId;
    private String customerName;
    private ArrayList<CartItem> items;
    private double total;
    private OrderStatus status;

    public Order(int orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.items = new ArrayList<>();
        this.total = 0;
        this.status = OrderStatus.Pending;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public ArrayList<CartItem> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void updateStatus(OrderStatus status) {
        this.status = status;
    }

    public void addItem(Product product, int quantity) {
        for (CartItem item : items) {

            if (item.getProduct().getId() == product.getId()) {

                item.setQuantity(item.getQuantity() + quantity);

                calculateTotal();
                return;
            }
        }
        items.add(new CartItem(product, quantity));

        calculateTotal();
    }

    public boolean removeItem(int productId) {

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).getProduct().getId() == productId) {

                items.remove(i);

                calculateTotal();
                return true;
            }
        }

        return false;
    }
    public void calculateTotal() {
        total = 0;
        for (CartItem item : items) {
            total += item.calculateSubtotal();
        }
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Status: " + status);
        if (items.isEmpty()) {
            System.out.println("No items.");
        } else {

            for (CartItem item : items) {
                System.out.println(item.getProduct().getName() + " x " + item.getQuantity() + " = " + item.calculateSubtotal());
            }
        }
        System.out.println("Total: " + total);
    }

    @Override
    public String toString() {
        return "Order ID " + orderId + " Customer " + customerName + " Status " + status + "Total " + total;
    }
}