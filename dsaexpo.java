import java.util.*;

// Grocery Store Management System using DSA concepts
public class GroceryStoreDSA {

    // -------------------- Product Class --------------------
    static class Product {
        int id;
        String name;
        double price;
        int stock;

        Product(int id, String name, double price, int stock) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.stock = stock;
        }

        public String toString() {
            return id + " - " + name + " | Price: ₹" + price + " | Stock: " + stock;
        }
    }

    // -------------------- CO2: Linked List for Cart --------------------
    static class CartNode {
        Product product;
        int quantity;
        CartNode next;

        CartNode(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
            this.next = null;
        }
    }

    static class CartLinkedList {
        CartNode head;

        public void addToCart(Product product, int quantity) {
            if (head == null) {
                head = new CartNode(product, quantity);
                return;
            }

            CartNode temp = head;
            while (temp != null) {
                if (temp.product.id == product.id) {
                    temp.quantity += quantity;
                    return;
                }
                if (temp.next == null) break;
                temp = temp.next;
            }
            temp.next = new CartNode(product, quantity);
        }

        public void removeFromCart(int productId) {
            if (head == null) return;

            if (head.product.id == productId) {
                head = head.next;
                return;
            }

            CartNode temp = head;
            while (temp.next != null) {
                if (temp.next.product.id == productId) {
                    temp.next = temp.next.next;
                    return;
                }
                temp = temp.next;
            }
        }

        public double getTotal() {
            double total = 0;
            CartNode temp = head;
            while (temp != null) {
                total += temp.product.price * temp.quantity;
                temp = temp.next;
            }
            return total;
        }

        public void displayCart() {
            if (head == null) {
                System.out.println("Cart is empty.");
                return;
            }

            CartNode temp = head;
            System.out.println("\nCart Items:");
            while (temp != null) {
                System.out.println(temp.product.name + " x " + temp.quantity + " = ₹" +
                        (temp.product.price * temp.quantity));
                temp = temp.next;
            }
            System.out.println("Total: ₹" + getTotal());
        }

        public List<String> getCartItems() {
            List<String> items = new ArrayList<>();
            CartNode temp = head;
            while (temp != null) {
                items.add(temp.product.name + " x " + temp.quantity);
                temp = temp.next;
            }
            return items;
        }

        public void clearCart() {
            head = null;
        }
    }

    // -------------------- Order Class --------------------
    static class Order {
        int orderId;
        String customerName;
        List<String> items;
        double totalAmount;

        Order(int orderId, String customerName, List<String> items, double totalAmount) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.items = items;
            this.totalAmount = totalAmount;
        }

        public String toString() {
            return "Order ID: " + orderId +
                    ", Customer: " + customerName +
                    ", Items: " + items +
                    ", Total: ₹" + totalAmount;
        }
    }

    // -------------------- CO3: Circular Queue for Order Processing --------------------
    static class CircularQueue {
        Order[] queue;
        int front, rear, size, capacity;

        CircularQueue(int capacity) {
            this.capacity = capacity;
            queue = new Order[capacity];
            front = 0;
            rear = -1;
            size = 0;
        }

        public boolean isFull() {
            return size == capacity;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void enqueue(Order order) {
            if (isFull()) {
                System.out.println("Order Queue is full.");
                return;
            }
            rear = (rear + 1) % capacity;
            queue[rear] = order;
            size++;
        }

        public Order dequeue() {
            if (isEmpty()) {
                System.out.println("Order Queue is empty.");
                return null;
            }
            Order order = queue[front];
            front = (front + 1) % capacity;
            size--;
            return order;
        }

        public void displayQueue() {
            if (isEmpty()) {
                System.out.println("No pending orders.");
                return;
            }

            System.out.println("\nPending Orders:");
            for (int i = 0; i < size; i++) {
                int index = (front + i) % capacity;
                System.out.println(queue[index]);
            }
        }
    }

    // -------------------- CO4: HashMap for Inventory --------------------
    static HashMap<Integer, Product> inventory = new HashMap<>();

    // -------------------- CO5: ArrayList for Order History --------------------
    static ArrayList<Order> orderHistory = new ArrayList<>();

    // -------------------- CO1: Merge Sort by Price --------------------
    public static void mergeSortByPrice(Product[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSortByPrice(arr, left, mid);
            mergeSortByPrice(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    public static void merge(Product[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Product[] L = new Product[n1];
        Product[] R = new Product[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i].price <= R[j].price) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // -------------------- CO1: Binary Search by Product Name --------------------
    public static int binarySearchByName(Product[] arr, String target) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = arr[mid].name.compareToIgnoreCase(target);

            if (cmp == 0) return mid;
            else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // Sort by name before binary search
    public static void sortByName(Product[] arr) {
        Arrays.sort(arr, Comparator.comparing(p -> p.name.toLowerCase()));
    }

    // Display inventory
    public static void displayInventory() {
        System.out.println("\nAvailable Products:");
        for (Product p : inventory.values()) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Add products to inventory
        inventory.put(1, new Product(1, "Rice", 50, 20));
        inventory.put(2, new Product(2, "Milk", 30, 15));
        inventory.put(3, new Product(3, "Bread", 25, 10));
        inventory.put(4, new Product(4, "Eggs", 60, 12));
        inventory.put(5, new Product(5, "Chips", 20, 25));
        inventory.put(6, new Product(6, "Apples", 80, 18));

        CartLinkedList cart = new CartLinkedList();
        CircularQueue orderQueue = new CircularQueue(10);
        int orderCounter = 1001;

        while (true) {
            System.out.println("\n===== Grocery Store Management System =====");
            System.out.println("1. Display Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. Remove from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Sort Products by Price (Merge Sort)");
            System.out.println("6. Search Product by Name (Binary Search)");
            System.out.println("7. Place Order");
            System.out.println("8. Process Next Order");
            System.out.println("9. View Order History");
            System.out.println("10. View Pending Orders");
            System.out.println("11. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayInventory();
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int addId = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    if (inventory.containsKey(addId)) {
                        Product p = inventory.get(addId);
                        if (p.stock >= qty) {
                            cart.addToCart(p, qty);
                            p.stock -= qty;
                            System.out.println("Added to cart successfully.");
                        } else {
                            System.out.println("Not enough stock available.");
                        }
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to remove: ");
                    int removeId = sc.nextInt();
                    cart.removeFromCart(removeId);
                    System.out.println("Removed from cart if present.");
                    break;

                case 4:
                    cart.displayCart();
                    break;

                case 5:
                    Product[] priceArray = inventory.values().toArray(new Product[0]);
                    mergeSortByPrice(priceArray, 0, priceArray.length - 1);
                    System.out.println("\nProducts Sorted by Price:");
                    for (Product p : priceArray) {
                        System.out.println(p);
                    }
                    break;

                case 6:
                    sc.nextLine();
                    System.out.print("Enter product name to search: ");
                    String searchName = sc.nextLine();

                    Product[] nameArray = inventory.values().toArray(new Product[0]);
                    sortByName(nameArray);
                    int index = binarySearchByName(nameArray, searchName);

                    if (index != -1) {
                        System.out.println("Product Found: " + nameArray[index]);
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 7:
                    sc.nextLine();
                    System.out.print("Enter customer name: ");
                    String customerName = sc.nextLine();

                    if (cart.head == null) {
                        System.out.println("Cart is empty. Cannot place order.");
                        break;
                    }

                    Order newOrder = new Order(orderCounter++, customerName, cart.getCartItems(), cart.getTotal());
                    orderQueue.enqueue(newOrder);
                    orderHistory.add(newOrder);

                    System.out.println("Order placed successfully.");
                    System.out.println(newOrder);

                    cart.clearCart();
                    break;

                case 8:
                    Order processed = orderQueue.dequeue();
                    if (processed != null) {
                        System.out.println("Processed Order: " + processed);
                    }
                    break;

                case 9:
                    if (orderHistory.isEmpty()) {
                        System.out.println("No order history available.");
                    } else {
                        System.out.println("\nOrder History:");
                        for (Order o : orderHistory) {
                            System.out.println(o);
                        }
                    }
                    break;

                case 10:
                    orderQueue.displayQueue();
                    break;

                case 11:
                    System.out.println("Exiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}