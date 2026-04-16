//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Book 1
        Author author1 = new Author("George", "Martin");
        Book book1 = new Book("A Song of Ice and Fire", author1, 1996);

        //Book 2
        Author author2 = new Author("Haruki", "Murakami");
        Book book2 = new Book("A Wild Sheep Chase", author2, 1982);

        book1.setYearPublication(2000);
        System.out.println("Title: '" + book1.getTitle() + "', Author: " + book1.getName().firstName + " " + book1.getName().lastName + ", Year of publication: " + book1.getYearPublication());
        System.out.println("Title: '" + book2.getTitle() + "', Author: " + book2.getName().firstName + " " + book2.getName().lastName + ", Year of publication: " + book2.getYearPublication());
    }
}