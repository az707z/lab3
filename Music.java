import java.util.ArrayList;
public class Music extends Media {
    private String artist;


    public Music() {

    }

    public Music(String artist, String title, String ISBN , int price , String adele1) {
this.artist=artist;
        super(artist , title , ISBN , price);

    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }


    public void listen(User user) {
        user.getPurchaseMediaList().add(this);
    }

    public ArrayList<Music> generatePlayList(ArrayList<Music> musicCatalog) {

        ArrayList<Music> playlist = new ArrayList<>();

        for (Music music : musicCatalog) {
            if (music.getArtist().equals(artist) && music != this) {
                playlist.add(music);
            }
        }

        return playlist;
    }

    public String getMediaType() {
        if (getPrice() >= 10) {
            return "Premium Music";
        } else {
            return "Music";
        }
    }


    public String toString() {
        return super.toString() + " " + artist;
    }
}