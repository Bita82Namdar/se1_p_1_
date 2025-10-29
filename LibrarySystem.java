

import java.util.*;
import java.time.LocalDate;

public class LibrarySystem {
    // داده‌های موقت
    private List<Student> students = new ArrayList<>();
    private List<Book> books = new ArrayList<>();
    private List<Staff> staffMembers = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();
    private List<LoanRequest> loanRequests = new ArrayList<>();
    
    public LibrarySystem() {
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        // داده‌های نمونه برای تست
        students.add(new Student("student1", "pass123", "علی محمدی", "98123456", true));
        students.add(new Student("student2", "pass456", "فاطمه احمدی", "98123457", true));
        
        staffMembers.add(new Staff("staff1", "staff123", "کارمند نمونه"));
        
        books.add(new Book("1", "طراحی نرم‌افزار", "ایوان بایر", 2020, true));
        books.add(new Book("2", "پایگاه داده", "رامش کومار", 2019, true));
    }
    
    // متدهای getter برای دسترسی به داده‌ها
    public List<Student> getStudents() { return students; }
    public List<Book> getBooks() { return books; }
    public List<Staff> getStaffMembers() { return staffMembers; }
    public List<Loan> getLoans() { return loans; }
    public List<LoanRequest> getLoanRequests() { return loanRequests; }
}