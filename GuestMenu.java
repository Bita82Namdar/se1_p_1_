

import java.util.Scanner;
import models.*;

public class GuestMenu {
    public static void showMenu(Scanner scanner, LibrarySystem system) {
        while (true) {
            System.out.println("\n=== منوی کاربر مهمان ===");
            System.out.println("1. مشاهده تعداد دانشجویان ثبت‌نام‌کرده");
            System.out.println("2. جستجوی کتاب بر اساس نام");
            System.out.println("3. مشاهده اطلاعات آماری");
            System.out.println("0. بازگشت به منوی اصلی");
            System.out.print("گزینه مورد نظر را انتخاب کنید: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    showStudentCount(system);
                    break;
                case 2:
                    searchBooksByName(scanner, system);
                    break;
                case 3:
                    showStatistics(system);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("گزینه نامعتبر!");
            }
        }
    }
    
    private static void showStudentCount(LibrarySystem system) {
        System.out.println("تعداد دانشجویان ثبت‌نام‌کرده: " + system.getStudents().size());
    }
    
    private static void searchBooksByName(Scanner scanner, LibrarySystem system) {
        System.out.print("نام کتاب برای جستجو: ");
        String bookName = scanner.nextLine();
        
        System.out.println("\nنتایج جستجو:");
        for (Book book : system.getBooks()) {
            if (book.getTitle().toLowerCase().contains(bookName.toLowerCase())) {
                System.out.println("عنوان: " + book.getTitle() + 
                                 " | نویسنده: " + book.getAuthor() + 
                                 " | سال نشر: " + book.getPublicationYear());
            }
        }
    }
    
    private static void showStatistics(LibrarySystem system) {
        System.out.println("=== آمار کتابخانه ===");
        System.out.println("تعداد کل دانشجویان: " + system.getStudents().size());
        System.out.println("تعداد کل کتاب‌ها: " + system.getBooks().size());
        System.out.println("تعداد کل امانت‌ها: " + system.getLoans().size());
        
        long activeLoans = system.getLoans().stream()
            .filter(loan -> !loan.isReturned())
            .count();
        System.out.println("تعداد کتاب‌های در امانت: " + activeLoans);
    }
}