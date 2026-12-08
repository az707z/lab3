import java.util.ArrayList;
import java.util.List;

    public class Movie extends Media {

        private int duration;

        public Movie() {
        }

        public Movie(String title, String auteur, String ISBN, double price, int duration) {

            super(title, auteur, ISBN, price);
            this.duration = duration;
        }

        public int getDuration() {
            return duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        public void watch(User user) {
            user.getPurchaseMediaList().add(this);
        }

        public List<Movie> recommendSimilarMovies(List<Movie> movieCatalog) {

            ArrayList<Movie> movies = new ArrayList<>();

            for (Movie movie : movieCatalog) {

                if (movie != this &&
                        getAuteur().equals(movie.getAuteur())) {

                    movies.add(movie);
                }
            }

            return movies;
        }

        public String getMediaType() {

            if (duration >= 120) {
                return "Long Movie";
            }

            return "Movie";
        }


        public String toString() {
            return super.toString()
                    + ", Duration: " + duration;
        }
    }