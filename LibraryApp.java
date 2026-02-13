import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


class Book {
    private String title;
    private String author;
    private String isbn;
    private String borrowedBy;
    private String contactNumber;


    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.borrowedBy = null;
        this.contactNumber = null;
    }


    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public String getBorrowedBy() { return borrowedBy; }
    public String getContactNumber() { return contactNumber; }


    public boolean borrow(String borrower, String contact) {
        if (borrowedBy == null) {
            borrowedBy = borrower;
            contactNumber = contact;
            return true;
        }
        return false;
    }


    public void returnBook() {
        borrowedBy = null;
        contactNumber = null;
    }


    public boolean isAvailable() {
        return borrowedBy == null;
    }
}


class Library {
    private List<Book> books = new ArrayList<>();


    public Library() {
        addDefaultBooks();
    }


    public boolean addBook(String title, String author, String isbn) {
        if (books.stream().anyMatch(b -> b.getIsbn().equals(isbn))) return false;
        books.add(new Book(title, author, isbn));
        return true;
    }


    public boolean borrowBook(String isbn, String borrower, String contact) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) return b.borrow(borrower, contact);
        }
        return false;
    }


    public boolean returnBook(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                b.returnBook();
                return true;
            }
        }
        return false;
    }


    public List<Book> getBooks() { return books; }


    private void addDefaultBooks() {
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4"));
        books.add(new Book("1984", "George Orwell", "978-0-452-28423-4"));
        books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5"));
        books.add(new Book("Pride and Prejudice", "Jane Austen", "978-0-14-143951-8"));
        books.add(new Book("The Catcher in the Rye", "J.D. Salinger", "978-0-316-76948-0"));
    }
}


public class LibraryApp extends JFrame {


    private Library library = new Library();
    private DefaultTableModel tableModel;
    private JTable booksTable;


    private JTextField titleField, authorField, isbnField, actionIsbnField, borrowerField, contactField;


    private StringBuilder logs = new StringBuilder();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    public LibraryApp() {


        setTitle("Simple Library Borrowing System");
        setSize(950, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(232, 245, 232));
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);


        Font mainFont = new Font("Georgia", Font.PLAIN, 14);
        Font headerFont = new Font("Georgia", Font.BOLD, 20);
        Font sectionFont = new Font("Georgia", Font.BOLD, 16);


        JLabel titleLabel = new JLabel("Simple Library System.", SwingConstants.CENTER);
        titleLabel.setFont(headerFont);
        titleLabel.setForeground(new Color(46, 125, 50));
        add(titleLabel, BorderLayout.NORTH);


        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(new Color(232, 245, 232));
        add(contentPanel, BorderLayout.CENTER);


        JPanel formWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        formWrapper.setBackground(new Color(232, 245, 232));


        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(232, 245, 232));


        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.CENTER;


        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel addLabel = new JLabel("Add Book");
        addLabel.setFont(sectionFont);
        addLabel.setForeground(new Color(46, 125, 50));
        formPanel.add(addLabel, gbc);


        gbc.gridwidth = 1;
        gbc.gridy++;


        gbc.gridx = 0;
        JLabel t1 = new JLabel("Title:");
        t1.setFont(mainFont);
        formPanel.add(t1, gbc);


        gbc.gridx = 1;
        titleField = new JTextField(22);
        titleField.setFont(mainFont);
        formPanel.add(titleField, gbc);


        gbc.gridy++; gbc.gridx = 0;
        JLabel t2 = new JLabel("Author:");
        t2.setFont(mainFont);
        formPanel.add(t2, gbc);


        gbc.gridx = 1;
        authorField = new JTextField(22);
        authorField.setFont(mainFont);
        formPanel.add(authorField, gbc);


        gbc.gridy++; gbc.gridx = 0;
        JLabel t3 = new JLabel("ISBN:");
        t3.setFont(mainFont);
        formPanel.add(t3, gbc);


        gbc.gridx = 1;
        isbnField = new JTextField(22);
        isbnField.setFont(mainFont);
        formPanel.add(isbnField, gbc);


        gbc.gridy++; gbc.gridx = 0; gbc.gridwidth = 2;
        JButton addButton = styledButton("Add Book");
        formPanel.add(addButton, gbc);
        addButton.addActionListener(e -> addBook());


        gbc.gridy++; gbc.gridx = 0; gbc.gridwidth = 2;
        JLabel borrowLabel = new JLabel("Borrow / Return");
        borrowLabel.setFont(sectionFont);
        borrowLabel.setForeground(new Color(46, 125, 50));
        formPanel.add(borrowLabel, gbc);


        gbc.gridwidth = 1;
        gbc.gridy++; gbc.gridx = 0;
        JLabel b1 = new JLabel("ISBN:");
        b1.setFont(mainFont);
        formPanel.add(b1, gbc);


        gbc.gridx = 1;
        actionIsbnField = new JTextField(22);
        actionIsbnField.setFont(mainFont);
        formPanel.add(actionIsbnField, gbc);


        gbc.gridy++; gbc.gridx = 0;
        JLabel b2 = new JLabel("Borrower Name:");
        b2.setFont(mainFont);
        formPanel.add(b2, gbc);


        gbc.gridx = 1;
        borrowerField = new JTextField(22);
        borrowerField.setFont(mainFont);
        formPanel.add(borrowerField, gbc);


        gbc.gridy++; gbc.gridx = 0;
        JLabel b3 = new JLabel("Contact Number:");
        b3.setFont(mainFont);
        formPanel.add(b3, gbc);


        gbc.gridx = 1;
        contactField = new JTextField(22);
        contactField.setFont(mainFont);
        formPanel.add(contactField, gbc);


        gbc.gridy++; gbc.gridx = 0;
        JButton borrowButton = styledButton("Borrow");
        formPanel.add(borrowButton, gbc);
        borrowButton.addActionListener(e -> borrowBook());


        gbc.gridx = 1;
        JButton returnButton = styledButton("Return");
        formPanel.add(returnButton, gbc);
        returnButton.addActionListener(e -> returnBook());


        formWrapper.add(formPanel);
        contentPanel.add(formWrapper);


        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBackground(new Color(232, 245, 232));


        JLabel listLabel = new JLabel("Books in Library", SwingConstants.CENTER);
        listLabel.setFont(sectionFont);
        listLabel.setForeground(new Color(46, 125, 50));
        listPanel.add(listLabel, BorderLayout.NORTH);


        tableModel = new DefaultTableModel(new Object[]{"Title", "Author", "ISBN", "Status"}, 0);
        booksTable = new JTable(tableModel);
        booksTable.setFont(mainFont);
        booksTable.setRowHeight(22);


        booksTable.setBackground(new Color(232, 245, 232));
        booksTable.setForeground(new Color(46, 125, 50));
        booksTable.getTableHeader().setBackground(new Color(200, 230, 200));
        booksTable.getTableHeader().setForeground(new Color(46, 125, 50));
        booksTable.getTableHeader().setFont(mainFont);


        JScrollPane scrollPane = new JScrollPane(booksTable);
        scrollPane.setPreferredSize(new Dimension(800, 200));
        listPanel.add(scrollPane, BorderLayout.CENTER);


        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(232, 245, 232));


        JButton booksButton = styledButton("Books");
        buttonPanel.add(booksButton);
        booksButton.addActionListener(e -> showDefaultBooks());


        JButton logsButton = styledButton("View Logs");
        buttonPanel.add(logsButton);
        logsButton.addActionListener(e -> showLogsDialog());


        JButton refreshButton = styledButton("Refresh List");
        buttonPanel.add(refreshButton);
        refreshButton.addActionListener(e -> refreshList());


        listPanel.add(buttonPanel, BorderLayout.SOUTH);


        contentPanel.add(listPanel);


        refreshList();
    }


    private JButton styledButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(new Color(76, 175, 80));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Georgia", Font.BOLD, 14));
        return b;
    }


    private void addBook() {
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String isbn = isbnField.getText().trim();


        if (title.isEmpty() || author.isEmpty() || isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }


        if (library.addBook(title, author, isbn)) {
            JOptionPane.showMessageDialog(this, "Book added successfully.");
            titleField.setText("");
            authorField.setText("");
            isbnField.setText("");
            refreshList();
        } else {
            JOptionPane.showMessageDialog(this, "ISBN already exists.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }


    private void borrowBook() {


        String isbn = actionIsbnField.getText().trim();
        String borrower = borrowerField.getText().trim();
        String contact = contactField.getText().trim();


        if (isbn.isEmpty() || borrower.isEmpty() || contact.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields in Borrow section are required.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }


        if (!contact.matches("^09\\d{9}$")) {
            JOptionPane.showMessageDialog(this, "Contact number must start with 09 and be exactly 11 digits.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }


        if (library.borrowBook(isbn, borrower, contact)) {
            JOptionPane.showMessageDialog(this, "Book borrowed successfully.");
            logAction("Borrowed: '" + getBookTitleByIsbn(isbn) + "' by " + borrower + " (" + contact + ")");
            actionIsbnField.setText("");
            borrowerField.setText("");
            contactField.setText("");
            refreshList();
        } else {
            JOptionPane.showMessageDialog(this, "Book not found or already borrowed.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void returnBook() {
        String isbn = actionIsbnField.getText().trim();


        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ISBN required.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }


        if (library.returnBook(isbn)) {
            JOptionPane.showMessageDialog(this, "Book returned.");
            logAction("Returned: '" + getBookTitleByIsbn(isbn) + "'");
            actionIsbnField.setText("");
            borrowerField.setText("");
            contactField.setText("");
            refreshList();
        } else {
            JOptionPane.showMessageDialog(this, "Book not found.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }


    private void refreshList() {
        tableModel.setRowCount(0);
        for (Book b : library.getBooks()) {
            String status = b.isAvailable() ? "Available" :
                    "Borrowed by " + b.getBorrowedBy() + " (" + b.getContactNumber() + ")";
            tableModel.addRow(new Object[]{
                    b.getTitle(), b.getAuthor(), b.getIsbn(), status
            });
        }
    }


    private void showDefaultBooks() {
        JOptionPane.showMessageDialog(this,
                """
                Default Books:


                1) To Kill a Mockingbird – Harper Lee
                2) 1984 – George Orwell
                3) The Great Gatsby – F. Scott Fitzgerald
                4) Pride and Prejudice – Jane Austen
                5) The Catcher in the Rye – J.D. Salinger
                """,
                "Default Books", JOptionPane.INFORMATION_MESSAGE);
    }


    private void showLogsDialog() {
        JDialog dialog = new JDialog(this, "Borrowing Logs", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        JTextArea area = new JTextArea(logs.toString());
        area.setEditable(false);
        area.setFont(new Font("Georgia", Font.PLAIN, 14));
        dialog.add(new JScrollPane(area));
        dialog.setVisible(true);
    }


    private void logAction(String action) {
        logs.append("[").append(dateFormat.format(new Date())).append("] ")
                .append(action).append("\n");
    }


    private String getBookTitleByIsbn(String isbn) {
        for (Book b : library.getBooks()) {
            if (b.getIsbn().equals(isbn)) return b.getTitle();
        }
        return "Unknown Book";
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryApp().setVisible(true));
    }
}



