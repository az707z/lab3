public class AcademicBook extends Book {
    private String subject;

    public AcademicBook(){

    }

    public AcademicBook(String title , String auteur , String ISBN ,double price , int stock , String subject) {
        this.subject=subject;
        super(title, auteur , ISBN , price , stock);
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }


    public String getMediaType() {
        if (getAverageRating() >= 4.5) {
            return "Bestselling AcademicBook";
        } else {
            return "AcademicBook";
        }
    }


    public String toString() {
        return super.toString() + " " + subject;
    }
}