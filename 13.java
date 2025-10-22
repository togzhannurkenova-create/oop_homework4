public class ntn13 {
    public static void main(String[] args) {

        Movie movie = new Movie("The Lord of the Rings: The Return of the King", "Peter Jackson", 201);

        System.out.println(movie.getMovieDetails());
    }
}

class Movie {
    private String title;
    private String director;
    private int duration; 

    public Movie(String title, String director, int duration) {
        this.title = title;
        this.director = director;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getMovieDetails() {
        return "🎬 Movie Details:\n"
                + "Title: " + title + "\n"
                + "Director: " + director + "\n"
                + "Duration: " + duration + " minutes";
    }
}
