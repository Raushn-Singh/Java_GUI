package com.training.ducat;

import com.formdev.flatlaf.FlatDarculaLaf;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.training.ducat.dao.StudentDao;
import com.training.ducat.dao.impl.StudentDaoImpl;
import com.training.ducat.model.Student;
import com.training.ducat.ui.MainUi;
import javax.swing.UIManager;

public class Main {

    private static Student getStu(BufferedReader br) throws IOException {
        Student stu = new Student();

        System.out.print("Enter Student Name : ");
        stu.setName(br.readLine());

        System.out.print("Enter Gender (M/F): ");
        stu.setGender(br.readLine().charAt(0));

        System.out.print("Enter Mobile No: ");
        stu.setMobileNo(Long.parseLong(br.readLine()));

        System.out.print("Enter Email: ");
        stu.setEmail(br.readLine());

        System.out.print("Enter Password: ");
        stu.setPassword(br.readLine());

        System.out.print("Enter Marks: ");
        stu.setMarks(Float.parseFloat(br.readLine()));

        System.out.print("Enter Fee: ");
        stu.setFee(Double.parseDouble(br.readLine()));

        System.out.print("Is Member (true/false): ");
        stu.setMember(Boolean.parseBoolean(br.readLine()));

        stu.setRegisteredAt(LocalDate.now());
        stu.setJoinedAt(LocalDateTime.now());

        return stu;
    }

    public static void main(String[] args) throws IOException {
        try {
            UIManager.setLookAndFeel( new FlatDarculaLaf() );
} catch( Exception ex ) {
    System.err.println( "Failed to initialize LaF" );
}
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainUi().setVisible(true);
            }
        });
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StudentDao dao = new StudentDaoImpl();

        do {
            System.out.println("""
                    1. add student
                    2. update student
                    3. delete student
                    4. get All students
                    5. get student by id
                    6. get student by email
                    0. exit
                    """);
            System.out.print("Enter ur choice : ");
            int choice = Integer.parseInt(br.readLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter student data to be inserted:");
                    int rows = dao.addStudent(getStu(br));
                    System.out.println(rows > 0 ? "Student added!" : "Unable to add!");
                }
                case 2 -> {
                    System.out.print("Enter Student ID to update: ");
                    int id = Integer.parseInt(br.readLine());
                    System.out.println("Enter new student data:");
                    boolean updated = dao.updateSudent(id, getStu(br));
                    System.out.println(updated ? "Student updated!" : "Update failed!");
                }
                case 3 -> {
                    System.out.print("Enter Student ID to delete: ");
                    int id = Integer.parseInt(br.readLine());
                    boolean deleted = dao.deleteStudentById(id);
                    System.out.println(deleted ? "Student deleted!" : "Delete failed!");
                }
                case 4 -> {
                    List<Student> students = dao.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found!");
                    } else {
                        students.forEach(System.out::println);
                    }
                }
                case 5 -> {
                    System.out.print("Enter Student ID: ");
                    int id = Integer.parseInt(br.readLine());
                    Student stu = dao.getStudentById(id);
                    System.out.println(stu != null ? stu : "Student not found!");
                }
                case 6 -> {
                    System.out.print("Enter Student Email: ");
                    String email = br.readLine();
                    Student stu = dao.getStudentByEmail(email);
                    System.out.println(stu != null ? stu : "Student not found!");
                }
                case 0 -> {
                    br.close();
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        } while (true);
    }
}
