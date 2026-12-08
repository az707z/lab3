public class Novel extends Book {
    private String genre;

public Novel(){

}

public Novel(String title, String auteur , String ISBN , double price , int stock ,String genre){
this.genre=genre;
    super(title,auteur,ISBN , price ,stock);

}
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public String getMediaType() {
        if (getAverageRating() >= 4.5) {
            return "Bestselling Novel";
        } else {
            return "Novel";
        }
    }

    public String toString() {
        return super.toString() + " " + genre;
    }
}