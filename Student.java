

public class Student {
    private String username;
    private String password;
    private String fullName;
    private String studentId;
    private boolean active;
    
    public Student(String username, String password, String fullName, String studentId, boolean active) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.studentId = studentId;
        this.active = active;
    }
    
    // getters and setters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getStudentId() { return studentId; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}