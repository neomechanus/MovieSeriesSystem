package Directors;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import EnumsPackage.Regions;
import Movies.movie;


public class Director {

        private int id;
        private String firstName;
        private String lastName;
        private LocalDate birthDate;
        private String gender;
        private ArrayList<String> famousMovies;
        //private ArrayList<movie> famousDirectorMovie = new ArrayList<>();

        public Director(int id, String firstName, String lastName, LocalDate birthDate, String gender,  ArrayList<String> famousMovies) {

                this.id = id;
                this.firstName = firstName;
                this.lastName = lastName;
                this.gender = gender;
                this.birthDate = birthDate;
                this.famousMovies = famousMovies;


        }

        //method to add to favorite movie of director
        public void addDirector (ArrayList<movie> movies){

                for(int i=0; i<movies.size(); i++){
                        double movieImdbRating = movies.get(i).getRatingIMDB();
                        if(movieImdbRating>7.5){
                                this.addFamousMovie(movies.get(i).getName());
                        }
                }
        }


    public void addFamousMovie(String movie){
            famousMovies.add(movie);
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }


    public ArrayList<String> getFamousMovies() {
        return famousMovies;
    }

    public void setFamousMovies(ArrayList<String> famousMovies) {
        this.famousMovies = famousMovies;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
