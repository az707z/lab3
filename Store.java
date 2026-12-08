import java.util.ArrayList;
import java.util.List;

public class Store {

    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Media> medias = new ArrayList<>();

    public Store() {
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public void setUsers(ArrayList<User> users) {
        this.users = users;
    }

    public ArrayList<Media> getMedias() {
        return medias;
    }

    public void setMedias(ArrayList<Media> medias) {
        this.medias = medias;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public ArrayList<User> displayUsers() {

        for (User user : users) {
            System.out.println(user);
        }

        return users;
    }

    public void addMedia(Media media) {
        medias.add(media);
    }

    public ArrayList<Media> displayMedias() {

        for (Media media : medias) {
            System.out.println(media);
        }

        return medias;
    }

    public Book searchBook(String title) {

        for (Media media : medias) {

            if (media instanceof Book &&
                    media.getTitle().equalsIgnoreCase(title)) {

                return (Book) media;
            }
        }

        return null;
    }
}