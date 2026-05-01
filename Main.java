public class Main {
    public static void main(String[] args) {

        UserService service = new UserService();

        User user1 = service.getUser(1);
        System.out.println(user1.getName());

        for (Order o : user1.getOrders()) {
            System.out.println(o.getProductName());
        }

        User user2 = service.getUser(1);
        System.out.println(user2.getName());

        for (Order o : user2.getOrders()) {
            System.out.println(o.getProductName());
        }
    }
}
