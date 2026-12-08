import java.util.ArrayList;

public class Book extends Media {

    private int stock;
    private ArrayList<Review> reviews = new ArrayList<>();

    public Book() {
    }

    public Book(String title, String auteur, String ISBN,
                double price, int stock) {

        super(title, auteur, ISBN, price);
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public ArrayList<Review> getReviews() {
        return reviews;
    }

    public void setReviews(ArrayList<Review> reviews) {
        this.reviews = reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public double getAverageRating() {

        if (reviews.isEmpty()) {
            return 0;
        }

        double sum = 0;

        for (Review review : reviews) {
            sum += review.getRating();
        }

        return sum / reviews.size();
    }

    public void purchase(User user) {

        if (stock > 0) {
            user.getPurchaseMediaList().add(this);
            stock--;
        } else {
            System.out.println("Out of stock: " + getTitle());
        }
    }

    public boolean isBestseller() {
        return getAverageRating() >= 4.5;
    }

    public void restock(int quantity) {

        if (quantity > 0) {
            stock += quantity;
            System.out.println("New stock: " + stock);
        }
    }

    public String getMediaType() {

        if (isBestseller()) {
            return "Bestselling Book";
        }

        return "Book";
    }

    public String toString() {
        return super.toString()
                + ", Stock: " + stock
                + ", Rating: " + getAverageRating();
    }
}