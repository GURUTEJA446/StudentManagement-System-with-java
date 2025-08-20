package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.*;

public class Main1 extends Application {

    private Connection connect() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_management", "root", "wj28@krhps");
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void start(Stage primaryStage) {
        TextField nameField = new TextField();
        TextField rollField = new TextField();
        TextField courseField = new TextField();
        TextField semesterField = new TextField();
        TextField emailField = new TextField();
        TextField phoneField = new TextField();

        nameField.setPromptText("Name");
        rollField.setPromptText("Roll Number");
        courseField.setPromptText("Course");
        semesterField.setPromptText("Semester");
        emailField.setPromptText("Email");
        phoneField.setPromptText("Phone");

        Button insertBtn = new Button("Insert");
        Button searchBtn = new Button("Search");
        Button updateBtn = new Button("Update");
        Button deleteBtn = new Button("Delete");
        Button clearBtn = new Button("Clear");
        insertBtn.setOnAction(e -> {
            String sql = "INSERT INTO students (name, roll_number, course, semester, email, phone) VALUES (?, ?, ?, ?, ?, ?)";
            try (Connection conn = connect();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, nameField.getText());
                pstmt.setString(2, rollField.getText());
                pstmt.setString(3, courseField.getText());
                pstmt.setString(4, semesterField.getText());
                pstmt.setString(5, emailField.getText());
                pstmt.setString(6, phoneField.getText());
                pstmt.executeUpdate();
                showAlert("Inserted Successfully!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        searchBtn.setOnAction(e -> {
            String sql = "SELECT * FROM students WHERE roll_number=?";
            try (Connection conn = connect();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, rollField.getText());
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    nameField.setText(rs.getString("name"));
                    courseField.setText(rs.getString("course"));
                    semesterField.setText(rs.getString("semester"));
                    emailField.setText(rs.getString("email"));
                    phoneField.setText(rs.getString("phone"));
                } else {
                    showAlert("No Record Found!");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        updateBtn.setOnAction(e -> {
            String sql = "UPDATE students SET name=?, course=?, semester=?, email=?, phone=? WHERE roll_number=?";
            try (Connection conn = connect();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, nameField.getText());
                pstmt.setString(2, courseField.getText());
                pstmt.setString(3, semesterField.getText());
                pstmt.setString(4, emailField.getText());
                pstmt.setString(5, phoneField.getText());
                pstmt.setString(6, rollField.getText());
                int rows = pstmt.executeUpdate();
                if (rows > 0) {
                    showAlert("Updated Successfully!");
                } else {
                    showAlert("Update Failed!");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
        deleteBtn.setOnAction(e -> {
            String sql = "DELETE FROM students WHERE roll_number=?";
            try (Connection conn = connect();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, rollField.getText());
                int rows = pstmt.executeUpdate();
                if (rows > 0) {
                    showAlert("Deleted Successfully!");
                } else {
                    showAlert("Delete Failed!");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
        clearBtn.setOnAction(e -> {
            nameField.clear();
            rollField.clear();
            courseField.clear();
            semesterField.clear();
            emailField.clear();
            phoneField.clear();
        });
        VBox vbox = new VBox(10, nameField, rollField, courseField, semesterField, emailField, phoneField,
                new HBox(10, insertBtn, searchBtn, updateBtn, deleteBtn, clearBtn));
        vbox.setPadding(new Insets(20));
        Scene scene = new Scene(vbox, 500, 400);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Student Management System");
        primaryStage.show();
    }
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}