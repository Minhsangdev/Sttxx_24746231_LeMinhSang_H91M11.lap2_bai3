package iuh.fit.se;

/**
 * @description TODO
 * @author minhs
 * @version 1.0
 * @created 2 thg 9, 2025
 */
import java.util.*;

/**
 * Lop chay chuong trinh chinh
 */
public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseList courseList = new CourseList();
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Them khoa hoc");
            System.out.println("2. Hien danh sach khoa hoc");
            System.out.println("3. Xoa khoa hoc");
            System.out.println("4. Tim khoa hoc theo id");
            System.out.println("5. Tim khoa hoc theo ten");
            System.out.println("6. Tim khoa hoc theo khoa");
            System.out.println("7. Sap xep khoa hoc theo ten");
            System.out.println("8. Tim khoa hoc co so tin chi lon nhat");
            System.out.println("9. Tim khoa phu trach nhieu khoa hoc nhat");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhap id: ");
                    String id = sc.nextLine();
                    System.out.print("Nhap ten khoa hoc: ");
                    String title = sc.nextLine();
                    System.out.print("Nhap so tin chi: ");
                    int credit = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nhap ten khoa phu trach: ");
                    String dept = sc.nextLine();
                    CoursePrj c = new CoursePrj(id, title, credit, dept);
                    courseList.addCourse(c);
                    break;

                case 2:
                    for (CoursePrj course : courseList.getCourses()) {
                        System.out.println(course);
                    }
                    break;

                case 3:
                    System.out.print("Nhap id khoa hoc can xoa: ");
                    String removeId = sc.nextLine();
                    courseList.removeCourse(removeId);
                    break;

                case 4:
                    System.out.print("Nhap id khoa hoc can tim: ");
                    String findId = sc.nextLine();
                    CoursePrj found = courseList.findById(findId);
                    System.out.println(found != null ? found : "Khong tim thay");
                    break;

                case 5:
                    System.out.print("Nhap ten khoa hoc can tim: ");
                    String keyword = sc.nextLine();
                    List<CoursePrj> foundByTitle = courseList.findByTitle(keyword);
                    if (foundByTitle != null) foundByTitle.forEach(System.out::println);
                    else System.out.println("Khong tim thay");
                    break;

                case 6:
                    System.out.print("Nhap khoa phu trach can tim: ");
                    String dep = sc.nextLine();
                    List<CoursePrj> foundByDept = courseList.findByDepartment(dep);
                    if (foundByDept != null) foundByDept.forEach(System.out::println);
                    else System.out.println("Khong tim thay");
                    break;

                case 7:
                    List<CoursePrj> sorted = courseList.sortByTitle();
                    sorted.forEach(System.out::println);
                    break;

                case 8:
                    List<CoursePrj> maxCredit = courseList.findMaxCreditCourses();
                    maxCredit.forEach(System.out::println);
                    break;

                case 9:
                    String deptMost = courseList.findDepartmentWithMostCourses();
                    System.out.println("Khoa phu trach nhieu khoa hoc nhat: " + deptMost);
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le");
            }
        } while (choice != 0);

        sc.close();
    }
}

