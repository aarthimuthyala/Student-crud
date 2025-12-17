import java.util.List;
import java.util.Scanner;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StudentSave {
    public static void main(String[] args) {
        
        Configuration cfg = new Configuration();
        cfg.configure("/hibernate.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Insert Student");
            System.out.println("2. Display Student by ID");
            System.out.println("3. Delete Student");
            System.out.println("4. Update Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    // Insert Student
                    System.out.print("Enter Student Name: ");
                    sc.nextLine(); // consume newline
                    String sname = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    // ID is 0 because generator class is increment
                    Student st = new Student(0, sname, marks, course);
                    Transaction tx = session.beginTransaction();
                    session.save(st);
                    tx.commit();
                    System.out.println("Student Inserted Successfully.");
                    break;

                case 2:
                    // Display Student
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    Student s = session.get(Student.class, sid);
                    if (s != null) {
                        System.out.println(s);
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    // Delete Student
                    System.out.print("Enter Student ID to Delete: ");
                    sid = sc.nextInt();
                    s = session.get(Student.class, sid);
                    if (s != null) {
                        tx = session.beginTransaction();
                        session.delete(s);
                        tx.commit();
                        System.out.println("Student Deleted Successfully.");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    // Update Student
                    System.out.print("Enter Student ID to Update: ");
                    sid = sc.nextInt();
                    s = session.get(Student.class, sid);
                    if (s != null) {
                        System.out.print("Enter New Name: ");
                        sc.nextLine(); // consume newline
                        sname = sc.nextLine();
                        System.out.print("Enter New Marks: ");
                        marks = sc.nextDouble();
                        sc.nextLine(); // consume newline
                        System.out.print("Enter New Course: ");
                        course = sc.nextLine();

                        s.setSname(sname);
                        s.setMarks(marks);
                        s.setCourse(course);

                        tx = session.beginTransaction();
                        session.update(s);
                        tx.commit();
                        System.out.println("Student Updated Successfully.");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5:
                    // Display All Students
                    Query query = session.createQuery("FROM Student");
                    List<Student> studentList = query.list();
                    System.out.println("\n******** Student List ********");
                    for (Student stdObj : studentList) {
                        System.out.println(stdObj);
                    }
                    System.out.println("********************************");
                    break;

                case 6:
                    // Exit
                    System.out.println("Exiting...");
                    session.close();
                    sf.close();
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Option! Try Again.");
            }
        }
    }
}