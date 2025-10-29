import java.util.Scanner;
import menus.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibrarySystem system = new LibrarySystem();
        
        while (true) {
            System.out.println("\n=== سیستم مدیریت کتابخانه دانشگاه ===");
            System.out.println("1. کاربر مهمان");
            System.out.println("2. دانشجو");
            System.out.println("3. کارمند کتابخانه");
            System.out.println("4. مدیر سیستم");
            System.out.println("0. خروج");
            System.out.print("نقش خود را انتخاب کنید: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // مصرف newline
            
            switch (choice) {
                case 1:
                    GuestMenu.showMenu(scanner, system);
                    break;
                case 2:
                    StudentMenu.showMenu(scanner, system);
                    break;
                case 3:
                    StaffMenu.showMenu(scanner, system);
                    break;
                case 4:
                    AdminMenu.showMenu(scanner, system);
                    break;
                case 0:
                    System.out.println("با تشکر از استفاده شما!");
                    return;
                default:
                    System.out.println("گزینه نامعتبر!");
            }
        }
    }
}