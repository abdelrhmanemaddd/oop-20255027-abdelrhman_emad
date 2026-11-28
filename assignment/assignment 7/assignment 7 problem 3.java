
import java.util.Scanner;

class Movie {

    private String movieTitle;
    private String director;
    private double rating;

    public Movie() {
        movieTitle = "";
        director = "";
        rating = 0;
    }

    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    public void updateRating(double newRating) {
        rating = newRating;
    }
    public boolean isRecommended() {
        return rating >= 7.5;
    }
    public String getMovieTitle() {
        return movieTitle;
    }
    public String getDirector() {
        return director;
    }
    public double getRating() {
        return rating;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of movies: ");
        int n = input.nextInt();
        input.nextLine();

        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nMovie " + (i + 1));

            System.out.print("Enter movie title: ");
            String title = input.nextLine();

            System.out.print("Enter director: ");
            String director = input.nextLine();

            System.out.print("Enter rating: ");
            double rating = input.nextDouble();
            input.nextLine();

            movies[i] = new Movie(title, director, rating);
        }
        if (n > 0) {
            System.out.print("\nEnter new rating for the first movie: ");
            double newRating = input.nextDouble();

            movies[0].updateRating(newRating);
        }
        System.out.println("\nMovies Information:");

        for (int i = 0; i < n; i++) {

            System.out.println("\nMovie " + (i + 1));
            System.out.println("Title: " + movies[i].getMovieTitle());
            System.out.println("Director: " + movies[i].getDirector());
            System.out.println("Rating: " + movies[i].getRating());
            System.out.println("Recommended? " + movies[i].isRecommended());
        }
    }
}
