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
import java.util.*;

/**
 * Lop quan ly danh sach cac khoa hoc
 */
public class CourseList {
    private ArrayList<CoursePrj> courses;

    // Ham khoi tao
    public CourseList() {
        this.courses = new ArrayList<>();
    }

    // Them khoa hoc moi (kiem tra trung id)
    public boolean addCourse(CoursePrj course) {
        for (CoursePrj c : courses) {
            if (c.getId().equalsIgnoreCase(course.getId())) {
                System.out.println("Loi: Ma khoa hoc da ton tai");
                return false;
            }
        }
        courses.add(course);
        return true;
    }

    // Lay danh sach khoa hoc
    public List<CoursePrj> getCourses() {
        return new ArrayList<>(courses);
    }

    // Xoa khoa hoc theo id
    public boolean removeCourse(String id) {
        for (CoursePrj c : courses) {
            if (c.getId().equalsIgnoreCase(id)) {
                courses.remove(c);
                return true;
            }
        }
        System.out.println("Loi: Khong tim thay khoa hoc voi id " + id);
        return false;
    }

    // Tim khoa hoc theo id
    public CoursePrj findById(String id) {
        for (CoursePrj c : courses) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    // Tim khoa hoc theo ten (tim tuong doi)
    public List<CoursePrj> findByTitle(String keyword) {
        List<CoursePrj> result = new ArrayList<>();
        for (CoursePrj c : courses) {
            if (c.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(c);
            }
        }
        return result.isEmpty() ? null : result;
    }

    // Tim khoa hoc theo khoa
    public List<CoursePrj> findByDepartment(String dept) {
        List<CoursePrj> result = new ArrayList<>();
        for (CoursePrj c : courses) {
            if (c.getDepartment().equalsIgnoreCase(dept)) {
                result.add(c);
            }
        }
        return result.isEmpty() ? null : result;
    }

    // Sap xep khoa hoc theo ten (tra ve danh sach moi)
    public List<CoursePrj> sortByTitle() {
        List<CoursePrj> sorted = new ArrayList<>(courses);
        sorted.sort(Comparator.comparing(CoursePrj::getTitle));
        return sorted;
    }

    // Tim cac khoa hoc co so tin chi lon nhat
    public List<CoursePrj> findMaxCreditCourses() {
        List<CoursePrj> result = new ArrayList<>();
        int maxCredit = 0;
        for (CoursePrj c : courses) {
            if (c.getCredit() > maxCredit) {
                maxCredit = c.getCredit();
            }
        }
        for (CoursePrj c : courses) {
            if (c.getCredit() == maxCredit) {
                result.add(c);
            }
        }
        return result;
    }

    // Tim khoa phu trach co nhieu khoa hoc nhat
    public String findDepartmentWithMostCourses() {
        if (courses.isEmpty()) return null;
        Map<String, Integer> countMap = new HashMap<>();
        for (CoursePrj c : courses) {
            countMap.put(c.getDepartment(), countMap.getOrDefault(c.getDepartment(), 0) + 1);
        }
        String maxDept = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxDept = entry.getKey();
                maxCount = entry.getValue();
            }
        }
        return maxDept;
    }
}

