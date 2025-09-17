import Exceptions.myExceptions;
import Movies.movie;
import Series.Episode;
import Series.Season;
import Series.Series;

import javax.swing.plaf.synth.SynthTextAreaUI;
import java.time.LocalDate;
import java.util.*;

public class main{
    public static void main(String[] args) {

        /*
        String email;
        Scanner emailInput = new Scanner(System.in);
        email = emailInput.nextLine();




        try{
            actor myActor = new actor(1, "George", email,Regions.BLACK);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        Map<Integer, Integer> terminatorRatingsData = new HashMap<Integer, Integer>();
        terminatorRatingsData.put(1, 5);
        Map<Integer, Integer> starWarsRatingsData = new HashMap<Integer, Integer>();
        terminatorRatingsData.put(1, 9);

        try{
            movie terminator = new movie("terminator",9, terminatorRatingsData);
            movie staWars = new movie("staWars",7, starWarsRatingsData);
            System.out.println(terminator.getRatings(1));
        }catch(myExceptions e){
            System.out.println(e.getMessage());
        }

        */

        Map<Integer, Integer> terminatorRatingsData = new HashMap<Integer, Integer>();
        terminatorRatingsData.put(1, 5);

        Episode episode = new Episode(58,"Vince Gilligan", 9.1F, "George");
        ArrayList<Episode> myEpisodes = new ArrayList<Episode>();
        myEpisodes.add(episode);

        Season season = new Season(1,2008,myEpisodes);
        ArrayList<Season> mySeasons = new ArrayList<Season>();
        mySeasons.add(season);

        Series mySerie = new Series("Lord of Rings","Action",terminatorRatingsData,mySeasons);
        System.out.println(mySerie.getSeasons().get(0).getEpisodes().get(0).getEpisodeDirector());




        //movie mov = new movie(23);
        //System.out.println(mov.getMovieName());




        /*
        int year = 1924;
        LocalDate movieDate = LocalDate.of(year, 2, 11);
        System.out.println(movieDate);
        String email = "paparas@minaras.net";
        emailValidation emailValidation = new emailValidation();
        System.out.println(emailValidation.isValid(email));

        String data = "BLACK3";
        try{
            Regions myRegion = Regions.valueOf(data);
            System.out.println(myRegion);
        }catch (java.lang.IllegalArgumentException e){
            System.out.println("WRONG VALUE");
        }
        */


    }

}


