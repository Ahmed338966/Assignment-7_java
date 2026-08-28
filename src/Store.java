import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Iterator;
import java.util.Collections;

public class Store {
    private ArrayList<Product> products;
    private HashMap<Integer, Product> productMap;
    private HashSet<String> categories;
    private HashMap<Integer, Order> orders;
    private Queue<Order> shippingQueue;
    private ArrayList<Order> deliveredOrders;
    private ArrayList<Review> reviews;
    public Store() {

        products = new ArrayList<>();

        productMap = new HashMap<>();

        categories = new HashSet<>();

        orders = new HashMap<>();

        shippingQueue = new LinkedList<>();

        deliveredOrders = new ArrayList<>();

        reviews = new ArrayList<>();
    }

    public boolean addProduct(Product product) {

        if (productMap.containsKey(product.getId())) {

            System.out.println("Product ID already exist");
            return false;
        }

        products.add(product);

        productMap.put(product.getId(), product);

        categories.add(product.getCategory());

        System.out.println("Product added success");

        return true;
    }

    public boolean removeProduct(int id) {

        if (!productMap.containsKey(id)) {

            System.out.println("Product not found");
            return false;
        }

        deleteProductEverywhere(id);

        System.out.println("Product removed success");

        return true;
    }
    private void deleteProductEverywhere(int id) {

        Product product = productMap.get(id);

        if (product == null) {
            return;
        }

        products.remove(product);

        productMap.remove(id);
        categories.clear();

        for (Product p : products) {
            categories.add(p.getCategory());
        }
    }

    public void displayAllProducts() {

        if (products.isEmpty()) {

            System.out.println("No products available");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
        }
    }

    public void searchProduct(int id) {

        Product product = productMap.get(id);

        if (product == null) {
            System.out.println("Product not found");
        } else {
            System.out.println(product);
        }
    }

    public void showCategories() {

        if (categories.isEmpty()) {

            System.out.println("No categories");
            return;
        }

        for (String category : categories) {
            System.out.println(category);
        }
    }

    public void displayProductsByPrice() {

        ArrayList<Product> copy =
                new ArrayList<>(products);
        Collections.sort(copy);

        for (Product product : copy) {
            System.out.println(product);
        }
    }

    public boolean createOrder(int orderId, String customerName) {

        if (orders.containsKey(orderId)) {

            System.out.println("Order ID already exists");
            return false;
        }

        Order order =
                new Order(orderId, customerName);

        orders.put(orderId, order);

        System.out.println("Order created success");

        return true;
    }

    public void addItemToOrder(
            int orderId,
            int productId,
            int quantity) {

        Order order = orders.get(orderId);

        if (order == null) {

            System.out.println("Order not found");
            return;
        }

        if (order.getStatus() != OrderStatus.Pending) {

            System.out.println("Cannot modify this order");

            return;
        }

        Product product = productMap.get(productId);

        if (product == null) {

            System.out.println("Product not found");
            return;
        }

        if (quantity <= 0) {

            System.out.println("Quantity have be greater than zero");

            return;
        }

        if (quantity > product.getStockQuantity()) {

            System.out.println("Not enough stock");

            return;
        }

        order.addItem(product, quantity);
        product.setStockQuantity(
                product.getStockQuantity() - quantity
        );

        System.out.println("Item added success");
    }

    public void removeItemFromOrder(
            int orderId,
            int productId) {

        Order order = orders.get(orderId);

        if (order == null) {

            System.out.println("Order not found");
            return;
        }

        if (order.getStatus() != OrderStatus.Pending) {

            System.out.println("Cannot modify this order");

            return;
        }

        boolean removed =
                order.removeItem(productId);

        if (removed) {

            System.out.println("Item removed success");

        } else {

            System.out.println("Item not found in order");
        }
    }

    public void displayOrder(int orderId) {

        Order order = orders.get(orderId);

        if (order == null) {

            System.out.println("Order not found");
            return;
        }

        order.displayOrder();
    }

    public void addOrderToShipping(int orderId) {

        Order order = orders.get(orderId);

        if (order == null) {
            System.out.println("Order not found");
            return;
        }

        if (order.getStatus() != OrderStatus.Pending) {

            System.out.println("Only pending orders can be shipped");

            return;
        }

        if (order.getItems().isEmpty()) {

            System.out.println("Order has no items and cannot be shipped");

            return;
        }

        if (shippingQueue.contains(order)) {

            System.out.println("Order is already in shipping list");

            return;
        }

        shippingQueue.offer(order);

        order.updateStatus(OrderStatus.Shipped);

        System.out.println("Order added to shipping list");
    }

    public void shipNextOrder() {

        if (shippingQueue.isEmpty()) {

            System.out.println("Shipping list is empty");

            return;
        }

        Order order = shippingQueue.peek();

        if (order.getItems().isEmpty()) {

            System.out.println("This order has no items and cannot be shipped");

            return;
        }
        shippingQueue.poll();

        order.updateStatus(
                OrderStatus.Delivered
        );

        deliveredOrders.add(order);

        System.out.println(order.getOrderId() + " delivered success");
    }
    public void cancelOrder(int orderId) {

        Order order = orders.get(orderId);

        if (order == null) {

            System.out.println("Order not found");
            return;
        }

        if (order.getStatus() == OrderStatus.Delivered) {

            System.out.println("Delivered order cannot be cancel");

            return;
        }

        if (order.getStatus() == OrderStatus.Cancelled) {

            System.out.println("Order is already cancel");

            return;
        }

        if (order.getStatus() == OrderStatus.Shipped) {

            shippingQueue.remove(order);
        }

        order.updateStatus(
                OrderStatus.Cancelled
        );

        System.out.println("Order is success");
    }

    public void searchOrder(int orderId) {

        Order order = orders.get(orderId);

        if (order == null) {

            System.out.println("Order not found.");
        } else {

            System.out.println(order);
        }
    }
    public void addReview(
            int productId,
            String customerName,
            String comment) {

        if (!productMap.containsKey(productId)) {

            System.out.println("Product does not exist.");

            return;
        }

        Review review =
                new Review(productId, customerName, comment);

        reviews.add(review);

        System.out.println(
                "Review added success");
    }

    public void showReviewsForProduct(
            int productId) {

        if (!productMap.containsKey(productId)) {

            System.out.println("Product does not exist");

            return;
        }

        boolean found = false;

        for (Review review : reviews) {

            if (review.getProductId() == productId) {

                System.out.println(review);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No reviews this product.");
        }
    }

    public void removeOutOfStockProducts() {

        Iterator<Product> iterator =
                products.iterator();

        while (iterator.hasNext()) {

            Product product = iterator.next();

            if (product.getStockQuantity() == 0) {

                int id = product.getId();
                iterator.remove();
                productMap.remove(id);

                System.out.println("Removed product: " + product.getName());
            }
        }
        categories.clear();

        for (Product product : products) {

            categories.add(product.getCategory());
        }
    }

    public void displayOrdersByTotal() {

        ArrayList<Order> copy =
                new ArrayList<>(orders.values());

        Collections.sort(
                copy,
                new OrderTotalComparator()
        );
        for (Order order : copy) {

            System.out.println(order);
        }
    }

    public void displayDeliveredOrders() {
        if (deliveredOrders.isEmpty()) {

            System.out.println("No orders");

            return;
        }

        for (Order order : deliveredOrders) {
            System.out.println(order);
        }
    }
}