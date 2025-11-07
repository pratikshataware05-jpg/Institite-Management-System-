package com.cjc.ims.app.serviceimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.cjc.ims.app.model.Batch;
import com.cjc.ims.app.model.Course;
import com.cjc.ims.app.model.Faculty;
import com.cjc.ims.app.model.Student;
import com.cjc.ims.app.repository.InstituteRepository;
import com.cjc.ims.app.repository.InstituteRepositoryImpl;
import com.cjc.ims.app.servicei.Cjc;

/**
 * Karvenagar class implements the Cjc interface.
 * It handles the logic for adding and viewing Course, Faculty, Batch, and Student details.
 * This class interacts with the database using InstituteRepository.
 */
public class Karvenagar implements Cjc {

    // Repository object to handle database operations
    InstituteRepository ir = new InstituteRepositoryImpl();

    // Lists to temporarily store data in memory
    List<Course> clist = new ArrayList<>();
    List<Faculty> flist = new ArrayList<>();
    List<Batch> blist = new ArrayList<>();
    List<Student> slist = new ArrayList<>();

    // Scanner for user input
    Scanner sc = new Scanner(System.in);

    // Declaring objects (used as placeholders)
    Batch b = new Batch();
    Student s = new Student();

    /**
     * Add new course details to the list and database.
     */
    @Override
    public void addCourse() {
        Course c = new Course();

        System.out.println("Enter course id: ");
        c.setCid(sc.nextInt());
        sc.nextLine(); // consume the leftover newline

        System.out.println("Enter course name: ");
        c.setCname(sc.next());

        // Save course details to DB
        ir.saveCourse(c);

        // Optionally add to in-memory list
        clist.add(c);

        System.out.println("Course added successfully!");
    }

    /**
     * View all available courses.
     */
    @Override
    public void viewCourse() {
        for (Course c1 : clist) {
            System.out.println("Course ID   : " + c1.getCid());
            System.out.println("Course Name : " + c1.getCname());
        }

        // Fetch and display from DB as well
        ir.getAllcourses();
    }

    /**
     * Add new faculty details and assign to a selected course.
     */
    @Override
    public void addFaculty() {
        // Display available courses for faculty assignment
        System.out.println("Available Courses:");
        for (Course c1 : clist) {
            System.out.println(c1.getCid() + " : " + c1.getCname());
        }

        System.out.println("Enter Course ID to assign to this faculty:");
        int cid = sc.nextInt();

        // Search for the selected course
        Course selectedCourse = null;
        for (Course c1 : clist) {
            if (c1.getCid() == cid) {
                selectedCourse = c1;
                break;
            }
        }

        // If invalid course ID
        if (selectedCourse == null) {
            System.out.println("Invalid Course ID!");
            return;
        }

        // Create and store new Faculty details
        Faculty f = new Faculty();
        System.out.println("Enter Faculty ID: ");
        f.setFid(sc.nextInt());
        System.out.println("Enter Faculty Name: ");
        f.setFname(sc.next());
        f.setCourse(selectedCourse);

        flist.add(f);

        // Save to DB
        ir.saveFaculty(f);
        System.out.println("Faculty added successfully in DB!");
    }

    /**
     * View all available faculty details.
     */
    @Override
    public void viewFaculty() {
        if (flist.isEmpty()) {
            System.out.println("No faculty data found! Please add faculty first.");
            return;
        }

        System.out.println("===== Faculty List =====");
        for (Faculty f1 : flist) {
            System.out.println("Faculty ID   : " + f1.getFid());
            System.out.println("Faculty Name : " + f1.getFname());
            System.out.println("Course Name  : " + f1.getCourse().getCname());
            System.out.println("------------------------");
        }
    }

    /**
     * Add new batch details and assign to a selected faculty.
     */
    @Override
    public void addBatch() {
        // Display available faculty for batch assignment
        System.out.println("Available Faculties:");
        for (Faculty f1 : flist) {
            System.out.println(f1.getFid() + " : " + f1.getFname() + 
                               " (Course: " + f1.getCourse().getCname() + ")");
        }

        System.out.println("Enter Faculty ID to assign to this batch:");
        int fid = sc.nextInt();

        // Search for the selected faculty
        Faculty selectedFaculty = null;
        for (Faculty f1 : flist) {
            if (f1.getFid() == fid) {
                selectedFaculty = f1;
                break;
            }
        }

        if (selectedFaculty == null) {
            System.out.println("Invalid Faculty ID!");
            return;
        }

        // Create and store new Batch details
        Batch b = new Batch();
        System.out.println("Enter Batch ID: ");
        b.setBid(sc.nextInt());
        System.out.println("Enter Batch Name: ");
        b.setBname(sc.next());
        b.setFaculty(selectedFaculty);

        blist.add(b);

        // Save to DB
        ir.saveBatch(b);
        System.out.println("Batch added successfully!");
    }

    /**
     * View all available batches.
     */
    @Override
    public void viewBatch() {
        System.out.println("===== Batch List =====");
        for (Batch b1 : blist) {
            System.out.println("Batch ID      : " + b1.getBid());
            System.out.println("Batch Name    : " + b1.getBname());
            System.out.println("Faculty Name  : " + b1.getFaculty().getFname());
            System.out.println("Course Name   : " + b1.getFaculty().getCourse().getCname());
            System.out.println("------------------------");
        }

        // Fetch from DB
        ir.getAllBatches();
    }

    /**
     * Add new student details and assign to a selected batch.
     */
    @Override
    public void addStudent() {
        // Display available batches for student assignment
        System.out.println("Available Batches:");
        for (Batch b1 : blist) {
            System.out.println(b1.getBid() + " : " + b1.getBname() + 
                               " (Faculty: " + b1.getFaculty().getFname() + 
                               ", Course: " + b1.getFaculty().getCourse().getCname() + ")");
        }

        System.out.println("Enter Batch ID to assign to this student:");
        int bid = sc.nextInt();

        // Find selected batch
        Batch selectedBatch = null;
        for (Batch b1 : blist) {
            if (b1.getBid() == bid) {
                selectedBatch = b1;
                break;
            }
        }

        if (selectedBatch == null) {
            System.out.println("Invalid Batch ID!");
            return;
        }

        // Create new Student record
        Student s = new Student();
        System.out.println("Enter Student ID: ");
        s.setSid(sc.nextInt());
        System.out.println("Enter Student Name: ");
        s.setSname(sc.next());
        s.setBatch(selectedBatch);

        slist.add(s);

        // Save to DB
        ir.saveStudent(s);
        System.out.println("Student added successfully!");
    }

    /**
     * View all available students.
     */
    @Override
    public void viewStudent() {
        System.out.println("===== Student List =====");
        for (Student s1 : slist) {
            System.out.println("Student ID    : " + s1.getSid());
            System.out.println("Student Name  : " + s1.getSname());
            System.out.println("Batch Name    : " + s1.getBatch().getBname());
            System.out.println("Faculty Name  : " + s1.getBatch().getFaculty().getFname());
            System.out.println("Course Name   : " + s1.getBatch().getFaculty().getCourse().getCname());
            System.out.println("------------------------");
        }

        // Fetch from DB
        ir.getAllStudents();
    }
}
