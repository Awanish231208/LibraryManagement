import dao.AdminDAO;
import java.util.Scanner;
import dao.BookDAO;
import model.Book;
import dao.StudentDAO;
import model.Student;
import java.util.ArrayList;
import dao.IssueDAO;
import model.IssueBook;
import java.sql.Date;
import java.time.LocalDate;

public class LibraryManagementSystem{

    static Scanner sc = new Scanner(System.in);
   
    static BookDAO bookDAO = new BookDAO();
    static StudentDAO studentDAO = new StudentDAO();
    static IssueDAO issueDAO = new IssueDAO();
    
    public static void main(String[] args) {

        AdminDAO adminDAO = new AdminDAO();

        System.out.println("==================================");
        System.out.println(" LIBRARY MANAGEMENT SYSTEM ");
        System.out.println("==================================");

        System.out.print("Username : ");
        String username = sc.next();

        System.out.print("Password : ");
        String password = sc.next();

        if (adminDAO.login(username, password)) {

            System.out.println("\nLogin Successful");

            menu();

        } else {

            System.out.println("\nInvalid Username or Password");
        }

    }

    public static void menu() {

        while (true) {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Add Student");
            System.out.println("7. View Students");
            System.out.println("8. Issue Book");
            System.out.println("9. Return Book");
            System.out.println("10. View Issued Books");
            System.out.println("11. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    updateBook();
                    break;

                case 5:
                    deleteBook();
                    break;

                case 6:
                    addStudent();
                    break;

                case 7:
                    viewStudents();
                    break;

                case 8:
                    issueBook();
                    break;

                case 9:
                    returnBook();
                    break;

                case 10:
                    viewIssuedBooks();
                    break;

                case 11:
                    System.out.println("Thank You");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }

        }

    }

    static void addBook() {

    	 Book book = new Book();

    	    sc.nextLine();

    	    System.out.print("Enter Title : ");
    	    book.setTitle(sc.nextLine());

    	    System.out.print("Enter Author : ");
    	    book.setAuthor(sc.nextLine());

    	    System.out.print("Enter Publisher : ");
    	    book.setPublisher(sc.nextLine());

    	    System.out.print("Enter Category : ");
    	    book.setCategory(sc.nextLine());

    	    System.out.print("Enter Price : ");
    	    book.setPrice(sc.nextDouble());

    	    System.out.print("Enter Quantity : ");
    	    book.setQuantity(sc.nextInt());

    	    if(bookDAO.addBook(book)) {

    	        System.out.println("Book Added Successfully.");

    	    } else {

    	        System.out.println("Failed to Add Book.");
    	    }

    }
    
    
    
 //===================================================================================================================================

    static void viewBooks() {

    	ArrayList<Book> list = bookDAO.getAllBooks();

        if(list.isEmpty()) {

            System.out.println("No Books Found.");
            return;

        }

        System.out.println("--------------------------------------------------------------");

        System.out.printf("%-5s %-20s %-15s %-10s %-10s %-8s %-8s\n",
                "ID","Title","Author","Publisher","Category","Price","Qty");

        System.out.println("--------------------------------------------------------------");

        for(Book b : list) {

            System.out.printf("%-5d %-20s %-15s %-10s %-10s %-8.2f %-8d\n",

                    b.getBookId(),
                    b.getTitle(),
                    b.getAuthor(),
                    b.getPublisher(),
                    b.getCategory(),
                    b.getPrice(),
                    b.getQuantity());

        }

    }
    
    
    //===================================================================================================================================

    static void searchBook() {

    	 System.out.print("Enter Book ID : ");

    	    int id = sc.nextInt();

    	    Book book = bookDAO.searchBookById(id);

    	    if(book == null) {

    	        System.out.println("Book Not Found.");

    	    } else {

    	        System.out.println(book);

    	    }

    }
    
    
    //=====================================================================================================================================

    static void updateBook() {

    	 System.out.print("Enter Book ID : ");

    	    int id = sc.nextInt();

    	    Book book = bookDAO.searchBookById(id);

    	    if(book == null) {

    	        System.out.println("Book Not Found.");

    	        return;
    	    }

    	    sc.nextLine();

    	    System.out.print("Title : ");
    	    book.setTitle(sc.nextLine());

    	    System.out.print("Author : ");
    	    book.setAuthor(sc.nextLine());

    	    System.out.print("Publisher : ");
    	    book.setPublisher(sc.nextLine());

    	    System.out.print("Category : ");
    	    book.setCategory(sc.nextLine());

    	    System.out.print("Price : ");
    	    book.setPrice(sc.nextDouble());

    	    System.out.print("Quantity : ");
    	    book.setQuantity(sc.nextInt());

    	    if(bookDAO.updateBook(book)) {

    	        System.out.println("Book Updated Successfully.");

    	    }

    	    else {

    	        System.out.println("Update Failed.");

    	    }

    }
    
    
    //=====================================================================================================================================

    static void deleteBook() {

    	 System.out.print("Enter Book ID : ");

    	    int id = sc.nextInt();

    	    if(bookDAO.deleteBook(id)) {

    	        System.out.println("Book Deleted Successfully.");

    	    }

    	    else {

    	        System.out.println("Book Not Found.");

    	    }

    }
//=========================================================================================================================================
    
    static void addStudent() {

    	 Student student = new Student();

    	    sc.nextLine();

    	    System.out.print("Enter Name : ");
    	    student.setName(sc.nextLine());

    	    System.out.print("Enter Email : ");
    	    student.setEmail(sc.nextLine());

    	    System.out.print("Enter Phone : ");
    	    student.setPhone(sc.nextLine());

    	    if(studentDAO.addStudent(student)) {

    	        System.out.println("Student Added Successfully.");

    	    } else {

    	        System.out.println("Failed to Add Student.");

    	    }

    }
    
    //=====================================================================================================================================

    static void viewStudents() {

    	ArrayList<Student> list = studentDAO.getAllStudents();

        if(list.isEmpty()) {

            System.out.println("No Students Found.");
            return;

        }

        System.out.println("------------------------------------------------------------");

        System.out.printf("%-5s %-20s %-25s %-15s\n",
                "ID","Name","Email","Phone");

        System.out.println("------------------------------------------------------------");

        for(Student s : list) {

            System.out.printf("%-5d %-20s %-25s %-15s\n",

                    s.getStudentId(),
                    s.getName(),
                    s.getEmail(),
                    s.getPhone());

        }

    }
//====================================================================================================================================
    
    static void issueBook() {

    	IssueBook issue = new IssueBook();

        System.out.print("Enter Book ID : ");
        int bookId = sc.nextInt();

        System.out.print("Enter Student ID : ");
        int studentId = sc.nextInt();

        issue.setBookId(bookId);
        issue.setStudentId(studentId);

        // Today's Date
        LocalDate today = LocalDate.now();

        // Return Date = 7 Days Later
        LocalDate returnDate = today.plusDays(7);

        issue.setIssueDate(Date.valueOf(today));
        issue.setReturnDate(Date.valueOf(returnDate));

        if(issueDAO.issueBook(issue)) {

            System.out.println("Book Issued Successfully.");
            System.out.println("Issue Date : " + today);
            System.out.println("Return Date : " + returnDate);

        } else {

            System.out.println("Issue Failed.");
        }

    }
//=====================================================================================================================================
    static void returnBook() {

    	 System.out.print("Enter Issue ID : ");

    	    int issueId = sc.nextInt();

    	    if(issueDAO.returnBook(issueId)) {

    	        System.out.println("Book Returned Successfully.");

    	    } else {

    	        System.out.println("Return Failed.");

    	    }


    }
    
    //=====================================================================================================================================

    static void viewIssuedBooks() {

    	ArrayList<IssueBook> list = issueDAO.getIssuedBooks();

        if(list.isEmpty()) {

            System.out.println("No Issued Books Found.");
            return;

        }

        System.out.println("--------------------------------------------------------------------------");

        System.out.printf("%-8s %-8s %-10s %-15s %-15s %-12s\n",
                "IssueID",
                "BookID",
                "StudentID",
                "IssueDate",
                "ReturnDate",
                "Status");

        System.out.println("--------------------------------------------------------------------------");

        for(IssueBook issue : list) {

            System.out.printf("%-8d %-8d %-10d %-15s %-15s %-12s\n",

                    issue.getIssueId(),
                    issue.getBookId(),
                    issue.getStudentId(),
                    issue.getIssueDate(),
                    issue.getReturnDate(),
                    issue.getStatus());

        }


    }

}