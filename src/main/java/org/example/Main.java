package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scannerInt = new Scanner(System.in);
        Scanner scannerString = new Scanner(System.in);

        Database database = new Database();

        while (true) {

            System.out.println("""
                    1. Create
                    2. Read
                    3. Update
                    4. Delete
                    0. Exit
                    """);

            int tanlash = scannerInt.nextInt();
            scannerInt.nextLine(); // 🔥 MUHIM: buffer tozalash

            switch (tanlash) {

                case 1 -> {
                    System.out.print("Enter id: ");
                    Long id = scannerInt.nextLong();
                    scannerInt.nextLine(); // 🔥 buffer tozalash

                    System.out.print("Enter name: ");
                    String name = scannerString.nextLine();

                    System.out.print("Enter title: ");
                    String title = scannerString.nextLine();

                    System.out.print("Enter author: ");
                    String author = scannerString.nextLine();

                    System.out.print("Enter price: ");
                    String price = scannerString.nextLine();

                    System.out.print("Enter categoryid: ");
                    String categoryid = scannerString.nextLine();

                    System.out.print("Enter count: ");
                    String count = scannerString.nextLine();

                    Book book = new Book(id, name, title, author, price, categoryid, count);
                    database.createBook(book);
                }

                case 2 -> database.readBook();

                case 3 -> {
                    System.out.print("Enter id to update: ");
                    Long id = scannerInt.nextLong();
                    scannerInt.nextLine(); //  buffer tozalash

                    System.out.print("Enter name: ");
                    String name = scannerString.nextLine();

                    System.out.print("Enter title: ");
                    String title = scannerString.nextLine();

                    System.out.print("Enter author: ");
                    String author = scannerString.nextLine();

                    System.out.print("Enter price: ");
                    String price = scannerString.nextLine();

                    System.out.print("Enter categoryid: ");
                    String categoryid = scannerString.nextLine();

                    System.out.print("Enter count: ");
                    String count = scannerString.nextLine();

                    Book book = new Book(id, name, title, author, price, categoryid, count);
                    database.updateBook(book);
                }

                case 4 -> {
                    System.out.print("Enter id to delete: ");
                    Long id = scannerInt.nextLong();
                    scannerInt.nextLine(); //  buffer tozalash
                    database.deleteBook(id);
                }

                case 0 -> {
                    System.out.println("Dastur tugadi ");
                    return;
                }

                default -> System.out.println("Noto‘g‘ri tanlov ❌");
            }
        }
    }
}
