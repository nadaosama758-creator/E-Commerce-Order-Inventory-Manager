import java.util.*;
public class Order {
    private final int orderId;
    private String customerName;
    List<CartItem> cartItems;
    private Double total;
    private CurrentStatus status;

    //>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>First Order Creation>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
    public Order(int orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.cartItems=new ArrayList<>();
        this.total = 0.0;
        this.status =CurrentStatus.PENDING;
    }

    public int getOrderId() {
        return orderId;
    }



    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(ArrayList<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public CurrentStatus getStatus() {
        return status;
    }

    public void setStatus(CurrentStatus status) {
        this.status = status;
    }

    public void addItem(CartItem newCartItem){
        for (CartItem item : cartItems) {
            if (item.getProduct().equals(newCartItem.getProduct())) {
                item.setQuantity(item.getQuantity() + newCartItem .getQuantity());
                calculateTotal();
                return;
            }}
            cartItems.add(newCartItem);
            calculateTotal();

    }
    public void removeItem(int productId){
        for(CartItem c:cartItems){
            if(productId==c.getProduct().getId()) {
                cartItems.remove(c);
                calculateTotal();
                return;
            }
        }
    }
    public double calculateTotal(){
        for(CartItem c:cartItems){
            total+=c.calculateSubtotal();
        }
        return total;
    }
    public void updateOrderStatus(CurrentStatus status){
        this.status=status;
    }

    @Override
    public String toString() {
        return "Order { " +"\n"+
                "Order Id = " + orderId +"\n"+
                "Customer Name = '" + customerName + '\'' +"\n"+
                "\n"+
                 cartItems +"\n"+
                "\n"+
                "Total = " + total +"\n"+
                "Status = " + status +"\n"+
                '}';
    }

    public void display(){
        int countOrder=0;
        System.out.println("========================================================");
        System.out.println("               \" ORDER ( "+(++countOrder)+" ) \""         );
        System.out.println("========================================================");
        System.out.println("Order Id : "+orderId);
        System.out.println("Customer Name : "+ customerName);
        System.out.println("Current Status : "+status);
        for(CartItem c:cartItems){
            System.out.println(c.getProduct().getName()+" X "+c.getQuantity()+" = "+c.calculateSubtotal());
        }
        System.out.println("Total Price : "+calculateTotal());
    }

}
