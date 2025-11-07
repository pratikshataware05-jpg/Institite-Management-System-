package com.cjc.ims.app.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.cjc.ims.app.model.Batch;
import com.cjc.ims.app.model.Course;
import com.cjc.ims.app.model.Faculty;
import com.cjc.ims.app.model.Student;

/**
 * Implementation class for InstituteRepository interface.
 * This class provides the logic for performing CRUD operations
 * on Course, Faculty, Batch, and Student entities using JDBC.
 */
public class InstituteRepositoryImpl implements InstituteRepository {

    // Scanner for user input (optional, not used much here)
    Scanner sc = new Scanner(System.in);

    // Variables to temporarily store input (not essential)
    int cid = 0;
    String cname = null;

    /**
     * Save a new Course record into the database.
     * @param c - Course object containing ID and Name.
     */
    @Override
    public void saveCourse(Course c) {
        try {
            // 1. Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish database connection
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

            // 3. Prepare SQL statement for insertion
            String sql = "INSERT INTO course VALUES (?, ?)";
            PreparedStatement pr = con.prepareStatement(sql);
            pr.setInt(1, c.getCid());
            pr.setString(2, c.getCname());

            // 4. Execute SQL
            pr.executeUpdate();
            System.out.println("Course added successfully to DB!");

            // 5. Close resources
            pr.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieve all Course records from the database.
     * @return List of Course objects.
     */
    @Override
    public List<Course> getAllcourses() {
        List<Course> list = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

            String sql = "SELECT * FROM course";
            PreparedStatement pr = con.prepareStatement(sql);
            ResultSet rs = pr.executeQuery();

            // Map each record to a Course object
            while (rs.next()) {
                Course c = new Course();
                c.setCid(rs.getInt("cid"));
                c.setCname(rs.getString("cname"));
                list.add(c);
            }

            // Close resources
            pr.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Save a new Faculty record in the database.
     * @param f - Faculty object containing ID, Name, and assigned Course.
     */
    @Override
    public void saveFaculty(Faculty f) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

            String sql = "INSERT INTO faculty VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, f.getFid());
            ps.setString(2, f.getFname());
            ps.setInt(3, f.getCourse().getCid());

            ps.executeUpdate();
            System.out.println("Faculty added successfully to DB!");

            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieve all Faculty records from the database.
     * @return List of Faculty objects with their associated Course.
     */
    @Override
    public List<Faculty> getAllFacilties() {
        List<Faculty> list = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

            String sql = "SELECT * FROM faculty";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            // For each record, map Faculty and its related Course
            while (rs.next()) {
                Course c = new Course();
                c.setCid(rs.getInt("cid"));
                c.setCname(rs.getString("cname"));

                Faculty f = new Faculty();
                f.setFid(rs.getInt("fid"));
                f.setFname(rs.getString("fname"));
                f.setCourse(c);

                list.add(f);
            }

            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    /**
     * Save a new Batch record into the database.
     * Each Batch is linked with a Faculty.
     * @param b - Batch object containing ID, Name, and assigned Faculty.
     */
    @Override
    public void saveBatch(Batch b) {
        String sql = "INSERT INTO batch VALUES (?, ?, ?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, b.getBid());
            ps.setString(2, b.getBname());
            ps.setInt(3, b.getFaculty().getFid());

            ps.executeUpdate();
            System.out.println("Batch added successfully to DB!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieve all Batch records with Faculty and Course details.
     * @return List of Batch objects.
     */
    @Override
    public List<Batch> getAllBatches() {
        List<Batch> list = new ArrayList<>();
        String sql = "SELECT b.bid, b.bname, f.fid, f.fname, c.cid, c.cname "
                   + "FROM batch b "
                   + "JOIN faculty f ON b.fid = f.fid "
                   + "JOIN course c ON f.cid = c.cid";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            // Create nested objects (Batch -> Faculty -> Course)
            while (rs.next()) {
                Course c = new Course();
                c.setCid(rs.getInt("cid"));
                c.setCname(rs.getString("cname"));

                Faculty f = new Faculty();
                f.setFid(rs.getInt("fid"));
                f.setFname(rs.getString("fname"));
                f.setCourse(c);

                Batch b = new Batch();
                b.setBid(rs.getInt("bid"));
                b.setBname(rs.getString("bname"));
                b.setFaculty(f);

                list.add(b);
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Save a new Student record in the database.
     * Each Student is linked with a Batch.
     * @param s - Student object with assigned Batch.
     */
    @Override
    public void saveStudent(Student s) {
        String sql = "INSERT INTO student (sid, sname, bid) VALUES (?, ?, ?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, s.getSid());
            ps.setString(2, s.getSname());
            ps.setInt(3, s.getBatch().getBid());

            ps.executeUpdate();
            System.out.println("Student added successfully to DB!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieve all Student records with Batch, Faculty, and Course details.
     * @return List of Student objects with nested relationships.
     */
    @Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT s.sid, s.sname, b.bid, b.bname, f.fid, f.fname, c.cid, c.cname "
                   + "FROM student s "
                   + "JOIN batch b ON s.bid = b.bid "
                   + "JOIN faculty f ON b.fid = f.fid "
                   + "JOIN course c ON f.cid = c.cid";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            // Map joined data to object hierarchy
            while (rs.next()) {
                Course c = new Course();
                c.setCid(rs.getInt("cid"));
                c.setCname(rs.getString("cname"));

                Faculty f = new Faculty();
                f.setFid(rs.getInt("fid"));
                f.setFname(rs.getString("fname"));
                f.setCourse(c);

                Batch b = new Batch();
                b.setBid(rs.getInt("bid"));
                b.setBname(rs.getString("bname"));
                b.setFaculty(f);

                Student s = new Student();
                s.setSid(rs.getInt("sid"));
                s.setSname(rs.getString("sname"));
                s.setBatch(b);

                list.add(s);
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
