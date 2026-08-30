import java.util.*;
public class Main {
    static Scanner input = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        Store store = new Store();
        fillStore(store);
        int choice;
        do {
            printStoreMenu();
            System.out.println("--------------------------------------------");
            choice=choiceValidation();
            switch (choice) {
                case 1->{
                    int productId=productIdValidation();
                    input.nextLine();        //clean buffer
                    String productName=productNameValidation();
                    Double price=priceValidation();
                    input.nextLine();        //clean buffer
                    String category=categoryValidation();
                    int stockQuantity=stockQuantityValidation();
                    Product product=new Product(productId,productName,price,category,stockQuantity);
                    if(store.addProduct(product))
                            System.out.println("The Product Is Added to Menu.");
                    else
                            System.out.println("The Product Is Already Exist.");
                }
                case 2->{
                    int productId=productIdValidation();
                    if(store.removeProduct(productId))
                       System.out.println("the product is deleted successfully");
                    else
                        System.out.println("product doesn't exist");
                }
                case 3-> store.displayAllProducts();
                case 4->{
                    int productId=productIdValidation();
                    Product product =store.searchProductById(productId);
                    if(product==null){
                        System.out.println("Product Not Found");
                    }
                    else
                        System.out.println(product);
                }
                case 5-> store.displayCategories();
                case 6-> store.displayProductsOrderedByPrice();
                case 7->{
                    int orderId=orderIdValidation();
                    input.nextLine();        //clean buffer
                    String customerName=customerNameValidation();
                    store.createOrder(orderId,customerName);
                }
                case 8->{
                    int orderId=orderIdValidation();
                    int productId=productIdValidation();
                    System.out.println("Enter Quantity");
                    int quantity= input.nextInt();
                    store.addItemsToOrder(orderId,productId,quantity);
                }
                case 9->{
                    int orderId=orderIdValidation();
                    int productId=productIdValidation();
                    store.removeItemFromOrder(orderId,productId);
                }
                case 10->store.displayAllOrders();
                case 11->{
                    int orderId=orderIdValidation();
                    store.addOrderIShippingList(orderId);
                }
                case 12-> store.shipNextOrder();
                case 13->{
                    int orderId=orderIdValidation();
                    store.cancelOrder(orderId);
                }
                case 14->{
                    int orderId=orderIdValidation();
                    Order order=store.searchOrderById(orderId);
                    if(order==null)
                        System.out.println("Order Not Found");
                    else
                        System.out.println(order);
                }
                case 15->{
                    int productId=productIdValidation();
                    input.nextLine();        //clean buffer
                    String customerName=customerNameValidation();
                    System.out.println("Enter Comment");
                    String comment=input.nextLine();
                    store.addReview(productId,customerName,comment);
                }
                case 16->{
                    int productId=productIdValidation();
                    if(!store.showAllReviewsForProduct(productId)){
                        System.out.println("No reviews found for this product.");
                    }
                }
                case 17->store.removeOutOfStock();
                case 18->store.displayOrdersOrderedByTotal();
                case 19->{
                    System.out.println("=====================================");
                    System.out.println("Thank You For using My Store.");
                    System.out.println("Goodbye (: ");
                    System.out.println("=====================================");
                }
            }
        }while(choice!=19);


    }

    public static void fillStore(Store store) {
        store.addProduct(new Product(1, "Wireless Mouse", 250, "Electronics", 15));
        store.addProduct(new Product(2, "Notebook", 30, "Stationery", 2));
        store.addProduct(new Product(3, "Desk Lamp", 180, "Home", 8));
        store.addProduct(new Product(4, "USB Cable", 60, "Electronics", 20));
    }
    public static void printStoreMenu() {
        System.out.println("---------------------------------------------------------------");
        System.out.println("\"                     Store Menu                       \"");
        System.out.println("---------------------------------------------------------------");
        System.out.println("1 )  Add Product");
        System.out.println("2 )  Remove Product");
        System.out.println("3 )  Display All Products");
        System.out.println("4 )  Search Product By Id");
        System.out.println("5 )  Show All Categories");
        System.out.println("6 )  Display Products Ordered By Price");
        System.out.println("7 )  Create Order");
        System.out.println("8 )  Add Item To Order");
        System.out.println("9 )  Remove Item From Order");
        System.out.println("10)  Display Orders");
        System.out.println("11)  Add Order To Shipping List");
        System.out.println("12)  Ship Next Order");
        System.out.println("13)  Cancel Order");
        System.out.println("14)  Search Order By Id");
        System.out.println("15)  Add Review To Product");
        System.out.println("16)  Show All Reviews For Product");
        System.out.println("17)  Remove Out_Of_Stock Products");
        System.out.println("18)  Display Orders Ordered By Total");
        System.out.println("19)  Exit");
    }

    //>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>Validations>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
    public static int choiceValidation() {
        int choice;
        while (true) {
            System.out.println("Please Enter Your Choice : ");
            if (input.hasNextInt()) {
                choice = input.nextInt();
                if(choice>=1 && choice<=19)
                    return choice;
                else
                    System.out.println("Your Choice Not Exist.");
            }
            else {
                System.out.println("Please enter a valid number.");
                input.next();
            }
        }
    }
    public static int productIdValidation(){
        int productId;
        while (true) {
            System.out.print("Enter Product ID: ");
            if (input.hasNextInt()) {
                productId = input.nextInt();
                if (productId > 0) {
                    return productId;
                }
                else {
                    System.out.println("Product ID must be greater than 0.");
                }
            }
            else {
                System.out.println("Please enter a valid number.");
                input.next();
            }
        }
    }
    public static int orderIdValidation(){
        int OrderId;
        while (true) {
            System.out.print("Enter Order ID: ");
            if (input.hasNextInt()) {
                OrderId = input.nextInt();
                if (OrderId > 0) {
                    return OrderId;
                }
                else {
                    System.out.println("Order ID must be greater than 0.");
                }
            }
            else {
                System.out.println("Please enter a valid number.");
                input.next();
            }
        }
    }
    public static String customerNameValidation() {
        String customerName;
        while (true) {
            System.out.print("Enter A Customer Name : ");
            customerName = input.nextLine();

            if (customerName.matches("[a-zA-Z]+")) {
                return customerName;
            }
            System.out.println("Customer Name must contain letters only.");
        }
    }
    public static String productNameValidation(){
        String itemName;
        while (true) {
            System.out.print("Enter Product Name : ");
            itemName = input.nextLine();

            if (itemName.matches("[a-zA-Z]+")) {
                return itemName;
            }
            System.out.println("Product Name must contain letters only.");
        }
    }
    public static Double priceValidation(){
        Double price;
        while (true) {
            System.out.println("Enter Product Price : ");
            if (input.hasNextDouble()) {
                price = input.nextDouble();
                if(price>0)
                    return price;
                else
                    System.out.println("Price must be greater than zero.");
            }
            else {
                System.out.println("Please enter a valid number.");
                input.next();
            }
        }
    }
    public static String categoryValidation(){
        String category;
        while (true) {
            System.out.print("Enter Product Category : ");
            category = input.nextLine();
            if (category.matches("[a-zA-Z]+")) {
                return category;
            }
            System.out.println("Category must contain letters only.");
        }
    }
    public static int stockQuantityValidation(){
        int stockQuantity;
        while (true) {
            System.out.print("Enter Stock Quantity : ");
            if (input.hasNextInt()) {
                stockQuantity = input.nextInt();
                if (stockQuantity >= 0) {
                    return stockQuantity;
                }
                else {
                    System.out.println(" Stock Quantity must not be less than 0.");
                }
            }
            else {
                System.out.println("Please enter a valid number.");
                input.next();
            }
        }
    }






}
