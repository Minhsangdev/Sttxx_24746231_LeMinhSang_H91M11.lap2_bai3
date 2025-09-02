package iuh.fit.se;

/**
 * @description TODO
 * @author minhs
 * @version 1.0
 * @created 2 thg 9, 2025
 */
/**
 * 
 */
/**
 * Lop mo ta mot khoa hoc trong truong
 * Moi khoa hoc co: id, ten, so tin chi, khoa phu trach
 */
public class CoursePrj {
    private String id;
    private String title;
    private int credit;
    private String department;

    // Ham khoi tao
    public CoursePrj(String id, String title, int credit, String department) {
        if (id == null || id.length() < 3 || !id.matches("[a-zA-Z0-9]+")) {
            throw new IllegalArgumentException("Id khong hop le");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten khoa hoc khong duoc rong");
        }
        if (credit <= 0) {
            throw new IllegalArgumentException("So tin chi phai > 0");
        }
        this.id = id;
        this.title = title;
        this.credit = credit;
        this.department = department;
    }

    // Getter va Setter
    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getCredit() { return credit; }
    public String getDepartment() { return department; }

    @Override
    public String toString() {
        return "CoursePrj{id='" + id + "', title='" + title + "', credit=" + credit + ", department='" + department + "'}";
    }
}


