package Movies;
import EnumsPackage.MovieSerieGenre;
import Exceptions.myExceptions;
import java.util.*;

public class movie {
    private String name;
    private int year;
    private MovieSerieGenre genre;
    private int length;
    private String director;
    private double ratingIMDB;
    private String mainActor;
    private Map<Integer, Integer> ratingsMap = new HashMap<>();


    public movie(String name,int year,MovieSerieGenre genre,int length,String director,String mainActor, double ratingIMDB, Map<Integer, Integer> ratingsMap) throws myExceptions {



        if(ratingIMDB<0 || ratingIMDB>10){
            throw new myExceptions("wrong Imdb ratingIMDB");
        }
        this.name = name;
        this.year = year;
        this.genre = genre;
        this.length = length;
        this.director = director;
        this.ratingsMap = ratingsMap;
        this.ratingIMDB = ratingIMDB;
    }

    //Method to add a user rating
    public void userRatingAddition(int userID, int movieRating){
        ratingsMap.put(userID, movieRating);
    }



    //method to calculate the average rating of each movie based on userRating
    public  float calculateAverageUserRatingMovie() {
        float userAccumulator =0;
        float vathmologiaSum = 0;
        for(Integer rating : this.ratingsMap.keySet()){
            userAccumulator++;
            vathmologiaSum += (float)ratingsMap.get(rating);
        }
        return vathmologiaSum /userAccumulator;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRatingIMDB() {
        return ratingIMDB;
    }

    public void setRatingIMDB(double rating) {
        this.ratingIMDB = rating;
    }

    public void addRating(int userID,int rating){
        ratingsMap.put(userID, rating);
    }

    public Map<Integer, Integer> getRatings() {
        return ratingsMap;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public MovieSerieGenre getGenre() {
        return genre;
    }

    public void setGenre(MovieSerieGenre genre) {
        this.genre = genre;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getMainActor() {
        return mainActor;
    }

    public void setMainActor(String mainActor) {
        this.mainActor = mainActor;
    }

    public int getLenght() {
        return length;
    }

    public void setMainActor(int Lenght) {
        this.length = Lenght;
    }


}
