import java.util.ArrayList;
void main() {

    Store store = new Store();

    User user = new User("Abdulaziz", "az_707zhotmail.com");

    Book book = new Book("Java Basics", "Ahmed", "101", 50, 10);

    Movie movie = new Movie("The Dark Knight", "Nolan", "102", 30, 169);

    Movie movie2 = new Movie("Dunkirk", "Nolan", "103", 25, 148);

    Music music = new Music("Adele", "Hello", "104", 15, "Adele");

    Music music2 = new Music("Adele", "Easy On Me", "105", 8, "Adele");

    Novel novel = new Novel("The Lord of the Rings", "Tolkien", "106", 40, 5, "Fantasy");

    AcademicBook academic = new AcademicBook("Introduction to Algorithms", "Ali", "107", 70, 8, "CS");

    Book empty = new Book("Sold Out", "Ali", "108", 20, 0);


    store.addUser(user);


    store.addMedia(book);
    store.addMedia(movie);
    store.addMedia(movie2);
    store.addMedia(music);
    store.addMedia(music2);
    store.addMedia(novel);
    store.addMedia(academic);
    store.addMedia(empty);


    book.addReview(new Review("Abdulaziz", 5, "Excellent"));
    book.addReview(new Review("Sara", 4, "Good"));

    novel.addReview(new Review("Ali", 5, "Amazing"));

    academic.addReview(new Review("Mohammed", 5, "Useful"));


    System.out.println("Average rating: " + book.getAverageRating());

    System.out.println("Bestseller: " + book.isBestseller());


    System.out.println(book.getMediaType());
    System.out.println(movie.getMediaType());
    System.out.println(music.getMediaType());
    System.out.println(novel.getMediaType());
    System.out.println(academic.getMediaType());



    user.addToCart(book);
    user.addToCart(movie);
    user.addToCart(music);
    user.addToCart(music2);
    user.addToCart(novel);
    user.addToCart(academic);
    user.addToCart(empty);


    user.removeFromCart(music2);


    user.checkout();

    System.out.println("Purchased: " + user.getPurchaseMediaList());

    System.out.println("Remaining cart: " + user.getShoppingCart());


    System.out.println("Stock after purchase: " + book.getStock());

    book.restock(5);


    System.out.println("Search: " + store.searchBook("Java Basics"));

    System.out.println("Missing book: " + store.searchBook("Unknown"));


    ArrayList<Movie> movies = new ArrayList<>();

    movies.add(movie);
    movies.add(movie2);

    System.out.println("Similar movies: "
            + movie.recommendSimilarMovies(movies));


    ArrayList<Music> songs = new ArrayList<>();

    songs.add(music);
    songs.add(music2);

    System.out.println("Playlist: " + music.generatePlayList(songs));


    System.out.println("Users:");
    store.displayUsers();


    System.out.println("Media:");
    store.displayMedias();



}