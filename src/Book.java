public class Book {
    private String title;
    private Author name;
    private int yearPublication;

    public Book(String title, Author name, int yearPublication) {
        this.title = title;
        this.name = name;
        this.yearPublication = yearPublication;
    }

    //Getters
    public String getTitle() {
        return this.title;
    }

    public Author getName() {
        return this.name;
    }

    public int getYearPublication() {
        return this.yearPublication;
    }

    //Setter
    public void setYearPublication(int yearPublication){
        this.yearPublication = yearPublication;
    }
}
