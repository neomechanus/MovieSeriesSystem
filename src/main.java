// imports from other packages made
import Directors.*;
import Movies.*;
import Series.*;
import Actor.*;
//import Resources.*;

import java.math.BigInteger;
import java.util.*;

public class main {
    public static void main(String[] args) {



        //create users data
        ArrayList<User> users = new ArrayList<>();
        String userCSV = "C:\\Users\\PC-R2\\Desktop\\JavaRevision\\JavaPractice\\src\\Resources\\actorData.csv";
        LoadUser.createUser(users, userCSV);
        //System.out.println(users.get(1).getEmail());


        //create movies
        String movieCSV = "src/Resources/moviesData.csv";
        ArrayList<movie> movies = new ArrayList<>();
        LoadMovies.addMovies(movies, movieCSV);


        //having movies in sort based on userRating
        TreeMap<String, Float> sortedMoviesRatings = new TreeMap<>();

        for (movie m : movies) {
            sortedMoviesRatings.put(m.getName(), m.calculateAverageUserRatingMovie());
        }
        System.out.println(sortedMoviesRatings);


        //Testing for adding new review to movie
        /*
        String searchMovieName = "The Shawshank Redemption";
        for (movie m : movies) {
            if (m.getName().contains(searchMovieName)) {
                //System.out.println(m.getName());
                m.userRatingAddition(1, 4);
                //System.out.println(m.getRatings());
            }
        }
        */

        //Director Creation Test
        ArrayList<Director> directors = new ArrayList<>();
        String directorCsv = "src/Resources/directorsData.csv";
        LoadDirector.addDirector(directors, directorCsv);
        //System.out.println(directors.get(0).getBirthDate());


        //Actor Creation Test
        ArrayList<actor> actors = new ArrayList<>();
        String actorCsv = "src/Resources/actorData.csv";
        LoadActor.addActor(actors, actorCsv);
        //System.out.println(actors.get(0).getLastName());

        //Test creation of episdoes
        ArrayList<Episode> episodes = new ArrayList<>();
        String episodesCsv = "src/Resources/episodesData.csv";
        LoadEpisodes.addEpisodes(episodes, episodesCsv);
        //System.out.println(episodes.getLast().getEpisodeDirector());


        //Test Creation of Seasons
        ArrayList<Season> seasons = new ArrayList<>();
        String seasonCsv = "src/Resources/seasonsData.csv";
        LoadSeasons.addSeasons(seasons, seasonCsv, episodes);
        //System.out.println(seasons.get(0).getEpisodes());


        //Creation of Series
        ArrayList<Series> series = new ArrayList<>();
        String seriesCsv = "src/Resources/seriesData.csv";
        LoadSeries.addSeries(series, seriesCsv, seasons);


        //Sorted Series by user ratings
        TreeMap<String, Float> sortedSeriesUserRating = new TreeMap<>();
        for (Series eachSeries : series) {
            sortedSeriesUserRating.put(eachSeries.getTitle(), eachSeries.averageUserReviewSeriesCalculation());
        }
        System.out.println(sortedSeriesUserRating);



        //User Episode Selection  -- Showing Episodes from series
        /*
        Scanner sc = new Scanner(System.in);
        for (Series s : series) {
            System.out.println(s.getTitle());
        }
        System.out.println("Enter the Serie Name: ");
        String seriesName = sc.nextLine();
        for(Series eachSeries : series){
            if(eachSeries.getTitle().equals(seriesName)){
                for(Season se : eachSeries.getSeasons()){
                    System.out.println(se.getSeasonReleaseDate());

                }
                System.out.println("Enter the serie ReleaseDate: ");
                String seriesReleaseDate = sc.nextLine();
                int seriesReleaseDateInt = Integer.parseInt(seriesReleaseDate);
                for(Season ser : seasons){
                    if(seriesReleaseDateInt==ser.getSeasonReleaseDate()){
                        for(Episode ep : ser.getEpisodes()){
                            System.out.println(ep.getId().substring(6,9));
                        }
                        //System.out.println(ser.getEpisodes());
                    }
                }

            }
        }
        */


        //Making something Like tree View for Series / Seasons / Episodes
        for(Series everySerie : series){
            System.out.println(everySerie.getTitle());
            for(Season season : everySerie.getSeasons()){
                System.out.println("\t"+"SeasonNumber "+season.getId().substring(4,6));
                for(Episode ep : season.getEpisodes()){
                    System.out.println("\t\t"+"Episode Number "+ep.getId().substring(6,9));
                }
            }
        }


        //User Episode Addtition To Existing Season
        Scanner scanner = new Scanner(System.in);
        for(Series s : series){
            System.out.println(s.getTitle());
        }
        String userSerieInput = scanner.nextLine();
        for(Series s : series){
            if(s.getTitle().equals(userSerieInput)){
                for(Season season : s.getSeasons()){
                    System.out.println(season.getId().substring(4,6));
                }
                String userSeasonInput = scanner.nextLine();
                for(Season season : s.getSeasons()){
                    if(userSeasonInput.equals(season.getId().substring(4,6))){
                        String getLastEpisodSeasonID = season.getEpisodes().getLast().getId();
                        BigInteger newEpisodeID = new BigInteger(getLastEpisodSeasonID);
                        newEpisodeID = newEpisodeID.add(BigInteger.ONE);
                        String newEpisodeIDString = newEpisodeID.toString();                         // "101008"
                        String sameWidth = String.format("%0" + getLastEpisodSeasonID.length() + "d", newEpisodeID); // "000101008"
                        //System.out.println(sameWidth);

                        System.out.println("Give episode Length");
                        int episodeLength = Integer.parseInt(scanner.nextLine());
                        System.out.println("Give episode Director");
                        String episodeDirector = scanner.nextLine();
                        System.out.println("Give episode imdb Rating");
                        float imdbRating = Float.parseFloat(scanner.nextLine());
                        System.out.println("Give episode main Character");
                        String mainCharacter = scanner.nextLine();
                        Episode episode = new Episode(sameWidth,episodeLength,episodeDirector,imdbRating,mainCharacter);
                        season.addEpisdoe(episode);
                    }
                }
            }
        }

        //Adding new Season to Existing Serie
        Scanner SerieSelectionScanner = new Scanner(System.in);
        for(Series s : series){
            System.out.println(s.getTitle());
        }
        String SerieSelection = scanner.nextLine();
        for(Series s : series){
            if(SerieSelection.equals(s.getTitle())){
                for(Season season : s.getSeasons()){
                    System.out.println(season.getId().substring(4,6));
                //to be continues tomorrow
                }

            }
        }






    }






}









        /*
        String email = "paparas@minaras.net";
        Exceptions.emailValidation Exceptions.emailValidation = new Exceptions.emailValidation();
        System.out.println(Exceptions.emailValidation.isValid(email));
        */







