import java.util.*;
public class Store {
    private List<Product> products;
    private Map<Integer,Product> productById;
    private Map<Integer,Order> orders;
    private Set<String> categories;
    private Queue<Order> pendingOrders;
    private Map<Integer,Order> deliveredOrders;
    private List<Review> reviews;


    public Store() {
        this.products = new ArrayList<>();
        this.productById=new HashMap<>();
        this.orders=new HashMap<>();
        this.categories=new HashSet<>();
        this.pendingOrders=new ArrayDeque<>();
        this.deliveredOrders=new LinkedHashMap<>();
        this.reviews=new ArrayList<>();
    }

    //>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>Products>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>

    public Product searchProductById(int productId) {    //find by key from map
        return productById.get(productId);
    }

    public boolean addProduct(Product product){
        if(searchProductById(product.getId())!=null) {
            //System.out.println("the product is already exist");
            return false;
        }
        products.add(product);
        productById.put(product.getId(),product);
        categories.add(product.getCategory());
        //System.out.println("the product is added successfully");
        return true;
    }

    private void deleteProductEveryWhere(int productId){
        Product product=productById.remove(productId);
        if(product!=null)
            products.remove(product);

    }
    public boolean removeProduct(int productId){
        Product product= searchProductById(productId);
        if(product==null){
            //System.out.println("product doesn't exist");
            return false;
        }
        deleteProductEveryWhere(productId);
        //System.out.println("the product is deleted successfully");
        return true;
    }


    public void displayAllProducts(){
        for(Product p:products){
            System.out.println(p);
        }
    }

   // >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>Category>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
    public void displayCategories(){
        int categoryCount=0;
        for(String category : categories)
            System.out.println("Category "+(++categoryCount)+" : "+category);
    }

    public void displayProductsOrderedByPrice(){
        List<Product> byPrice=new ArrayList<>(products);   //Copy List
        Collections.sort(byPrice);
        for(Product p:byPrice) {
            System.out.println(p);
            System.out.println("-----------------------------------");
        }
    }

    //>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>Order>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
public Order searchOrderById(int orderId){
        return orders.get(orderId);
}

    public void createOrder(int orderId,String customerName){
        if(orders.containsKey(orderId)){
            System.out.println("the order is already exist.");
            return;
        }
        Order order= new Order(orderId,customerName);
        orders.put(order.getOrderId(),order);
        System.out.println("the order is created successfully.");
    }

    public void addItemsToOrder(int orderId,int productId,int quantity) {
        Order order=searchOrderById(orderId);
        if (order==null) {
            System.out.println("the order is not exist");
            return;
        }
        if(order.getStatus()!=CurrentStatus.PENDING) {
            System.out.println("the order status is not pending");
            return;
        }
        Product product=searchProductById(productId);
        if (product==null) {
            System.out.println("the product is not exist");
            return;
        }
        if(quantity<=0){
            System.out.println("Not enough stock.");
            return;
        }
        if (quantity > product.getStockQuantity()) {
            System.out.println("Not enough stock.");
            return;
        }
        product.setStockQuantity(product.getStockQuantity() - quantity);
        CartItem cartItem=new CartItem(product,quantity);
        order.addItem(cartItem);
        System.out.println(order);
        System.out.println("Products is added to order successfully");
    }

    public void removeItemFromOrder(int orderId,int productId){
        Order order=searchOrderById(orderId);
        if (order==null) {
            System.out.println("the order is not exist");
            return;
        }
        if(order.getStatus()!=CurrentStatus.PENDING) {
            System.out.println("the order status is not pending");
            return;
        }
        if(order.cartItems.isEmpty()){
            System.out.println("There Is No Items In This Order.");
            return;
        }
        Product product=searchProductById(productId);
        if (product==null) {
            System.out.println("the product is not exist");
            return;
        }
        order.removeItem(productId);
        System.out.println(order);
        System.out.println("product removed successfully.");
    }

    public void displayAllOrders(){
        for(Map.Entry<Integer,Order> o:orders.entrySet()){
            o.getValue().display();
            System.out.println();
        }
    }

    public void addOrderIShippingList(int orderId){
        Order order=searchOrderById(orderId);
        if (order==null) {
            System.out.println("the order is not exist");
            return ;
        }
        if(order.getStatus()!=CurrentStatus.PENDING) {
            System.out.println("the order status is not pending");
            return;
        }
        if(order.cartItems.isEmpty()){
            System.out.println("order with no items can not be placed in shipping list");
            return;
        }
        pendingOrders.offer(order);
        order.setStatus(CurrentStatus.SHIPPING);
        System.out.println("THe Order With Id ( "+orderId+" ) Is Added To Shipping List.");
    }

    public void shipNextOrder(){
        if(pendingOrders.isEmpty()){
            System.out.println("the Shipping list is empty ");
            return;
        }
        Order order=pendingOrders.peek();
        if(order.cartItems.isEmpty()){
            System.out.println("the order must contain at least one item");
            return;
        }
        pendingOrders.poll();
        order.setStatus(CurrentStatus.DELIVERED);
        deliveredOrders.put(order.getOrderId(),order);
        System.out.println("Order With ID (" + order.getOrderId() + ") Has Been Delivered.");
    }

    public void cancelOrder(int orderId){
        Order order=searchOrderById(orderId);
        if (order==null) {
            System.out.println("the order is not exist");
            return ;
        }
        if(order.getStatus()==CurrentStatus.DELIVERED){
            System.out.println("Delivered order cannot be cancelled.");
            return;
        }
        if (order.getStatus() == CurrentStatus.CANCELLED) {
            System.out.println("This order is already cancelled.");
            return;
        }
        // Return the quantities to stock
        for (CartItem item : order.getCartItems()) {

            Product product = item.getProduct();

            product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
        }
        if (order.getStatus() == CurrentStatus.SHIPPING) {
            pendingOrders.remove(order);
        }
        order.setStatus(CurrentStatus.CANCELLED);
        System.out.println(
                "Order With ID (" + orderId + ") Has Been Cancelled.");
    }

    public void addReview(int productId,String customerName,String comment){
        Product product = products.get(productId);
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }
        Review review=new Review(productId,customerName,comment);
        reviews.add(review);
        System.out.println("your review is registered");
    }

    public boolean showAllReviewsForProduct(int productId) {
        int reviewCount = 0;
        for (Review r : reviews) {
            System.out.println("Review ( " + (++reviewCount) + " )");
            if (productId == r.getProductId()) {
                System.out.println(r);
            }
        }
        return true;
    }

    public void removeHelper(int productId) {
        productById.remove(productId);
    }
    public void removeOutOfStock(){
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getStockQuantity() == 0) {
                iterator.remove();
                removeHelper(product.getId());
            }
        }
    }

    public void displayOrdersOrderedByTotal(){
        ArrayList<Order> sortedOrders = new ArrayList<>(orders.values());
        sortedOrders.sort(new OrderComparator());
        for (Order order : sortedOrders) {
            System.out.println(order);
        }

    }







}

