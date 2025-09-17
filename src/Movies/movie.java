package Movies;
import Exceptions.myExceptions;
import java.util.*;

public class movie {
    private String movieName;
    private int ratingIMDB;
    private Map<Integer, Integer> ratingsMap = new HashMap<>();

    public movie(String movieName, int ratingIMDB, Map<Integer, Integer> ratingsMap) throws myExceptions {



        if(ratingIMDB<0 || ratingIMDB>10){
            throw new myExceptions("wrong Imdb ratingIMDB");
        }

        this.ratingsMap = ratingsMap;
        this.movieName = movieName;
        this.ratingIMDB = ratingIMDB;

    }



    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public int getRating() {
        return ratingIMDB;
    }

    public void setRating(int rating) {
        this.ratingIMDB = rating;
    }

    public void addRating(int userID,int rating){
        ratingsMap.put(userID, rating);
    }

    public int getRatings(int userID) {
        return ratingsMap.get(userID);
    }
}
