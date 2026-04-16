package chatapp.manager;

import java.util.*;
import model.*;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FriendManager fm = new FriendManager();
        MessageManager mm = new MessageManager();
        StoreManager sm = new StoreManager();

        while (true) {
            System.out.println("\n1.Add Friend\n2.View Friends\n3.Send Message\n4.Read Messages");
            System.out.println("5.Add Store\n6.Add Mobile\n7.Show Mobiles\n8.Highest Price\n9.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Contact: ");
                    String contact = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    fm.addFriend(new Friend(name, contact, email));
                    break;

                case 2:
                    fm.getAllFriends().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Friend Name: ");
                    String fname = sc.nextLine();
                    System.out.print("Message: ");
                    String msg = sc.nextLine();

                    if (!fm.exists(fname)) {
                        System.out.println("Friend not found.");
                        break;
                    }

                    mm.sendMessage(new Friend(fname,"",""), new Message(new Date(), msg));
                    break;

                case 4:
                    mm.readMessages().forEach(System.out::println);
                    break;

                case 5:
                    System.out.print("Store Name: ");
                    sm.addStore(sc.nextLine());
                    break;

                case 6:
                    System.out.print("Mobile Name: ");
                    String mname = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Store ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    try {
                        sm.addMobile(new Mobile(mname, price, sid));
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 7:
                    sm.showAllMobiles();
                    break;

                case 8:
                    sm.showHighestPrice();
                    break;

                case 9:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
