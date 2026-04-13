import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Book 2.Add User 3.Show Books 4.Show Users 5.Issue 6.Return 7.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID, Title, Author: ");
                    lib.addBook(new Book(sc.nextInt(), sc.next(), sc.next()));
                    break;
                case 2:
                    System.out.print("Enter ID, Name: ");
                    lib.addUser(new User(sc.nextInt(), sc.next()));
                    break;
                case 3:
                    lib.showBooks();
                    break;
                case 4:
                    lib.showUsers();
                    break;
                case 5:
                    System.out.print("Enter Book ID: ");
                    lib.issueBook(sc.nextInt());
                    break;
                case 6:
                    System.out.print("Enter Book ID: ");
                    lib.returnBook(sc.nextInt());
                    break;
                case 7:
                    System.exit(0);
            }
        }
    }
}