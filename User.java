import java.util.ArrayList;
public class User {

    private String username;
    private String email;
    private ArrayList<Media> purchasedMediaList = new ArrayList<>();
    private ArrayList<Media> shoppingCart = new ArrayList<>();

    public User() {
    }

    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }


    public void setUsername(String username) {
        this.username = username;
    }
           public String getUsername() {
        return username;
    }


    public void setEmail(String email) {
        this.email = email;
    }
           public String getEmail() {
        return email;
    }


    public void setPurchaseMediaList(ArrayList<Media> purchasedMediaList) {
                 this.purchasedMediaList = purchasedMediaList;
    }
           public ArrayList<Media> getPurchaseMediaList() {
        return purchasedMediaList;
    }


    public void setShoppingCart(ArrayList<Media> shoppingCart) {
        this.shoppingCart = shoppingCart;
    }
              public ArrayList<Media> getShoppingCart() {
        return shoppingCart;
    }

    public void addToCart(Media media) {
        shoppingCart.add(media);
    }

    public void removeFromCart(Media media) {
        shoppingCart.remove(media);
    }

    public void checkout() {

        ArrayList<Media> unavailable = new ArrayList<>();

        for (Media media : shoppingCart) {

            if (media instanceof Book) {

                Book book = (Book) media;

                if (book.getStock() > 0) {
                    book.purchase(this);
                } else {
                    System.out.println("Out of stock: " + book.getTitle());
                    unavailable.add(book);
                }

            } else if (media instanceof Movie) {

                Movie movie = (Movie) media;
                movie.watch(this);

            } else if (media instanceof Music) {

                Music music = (Music) media;
                music.listen(this);

            } else {

                purchasedMediaList.add(media);
            }
        }

        shoppingCart.clear();
        shoppingCart.addAll(unavailable);
    }

    public String toString() {
        return username + " - " + email;
    }
}