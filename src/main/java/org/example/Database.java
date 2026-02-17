package org.example;

import java.sql.*;

public class Database {

    String url = "jdbc:postgresql://localhost:5432/Book";
    String username = "postgres";
    String password = "root";

    // ========= CREATE =========
    public void createBook(Book book) {
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement()) {

            // INSERT idsiz, PostgreSQL avtomatik beradi
            String query = "INSERT INTO book(name, title, author, price, categoryid, count) VALUES ('" +
                    book.getName() + "','" +
                    book.getTitle() + "','" +
                    book.getAuthor() + "','" +
                    book.getPrice() + "','" +
                    book.getCategoryid() + "','" +
                    book.getCount() +
                    "')";

            statement.execute(query);
            System.out.println("Saqlandi ✅");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ========= READ =========
    public void readBook() {
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement()) {

            ResultSet rs = statement.executeQuery("SELECT * FROM book");

            while (rs.next()) {
                Book book = new Book(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("price"),
                        rs.getString("categoryid"),
                        rs.getString("count")
                );

                System.out.println(book);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ========= UPDATE =========
    public void updateBook(Book book) {
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement()) {

            String query = "UPDATE book SET " +
                    "name = '" + book.getName() + "', " +
                    "title = '" + book.getTitle() + "', " +
                    "author = '" + book.getAuthor() + "', " +
                    "price = '" + book.getPrice() + "', " +
                    "categoryid = '" + book.getCategoryid() + "', " +
                    "count = '" + book.getCount() + "' " +
                    "WHERE id = " + book.getId();

            int result = statement.executeUpdate(query);

            if (result > 0) {
                System.out.println("Yangilandi 🔄");
            } else {
                System.out.println("ID topilmadi ❌");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ========= DELETE =========
    public void deleteBook(Long id) {
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement()) {

            int result = statement.executeUpdate("DELETE FROM book WHERE id = " + id);

            if (result > 0) {
                System.out.println("O‘chirildi ");
            } else {
                System.out.println("ID topilmadi ❌");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
