package Directors;
import EnumsPackage.Regions;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

public class LoadDirector {

    public static void addDirector(ArrayList<Director> directorList,String directorCsvFile){

        FileReader reader;
        Director adirector = null;
        int id =1;
        try{

            reader = new FileReader(directorCsvFile);
            BufferedReader bfrReader = new BufferedReader(reader);
            String basicLIne;
            while ((basicLIne = bfrReader.readLine()) != null){

                String[] directorInfo = basicLIne.split(",");
                int directorId = id;
                String directorFirstName = directorInfo[0].trim();
                String directorLastName = directorInfo[1].trim();
                LocalDate directorBirthDate = LocalDate.parse(directorInfo[2].trim());
                String directorGender = directorInfo[3].trim();
                String directorFavouriteMovies = directorInfo[4].trim();

                String[] directorFavouriteMoviesArray = directorFavouriteMovies.split("\\|");
                ArrayList<String> directorFavouriteMoviesList = new ArrayList<>();


                for(String token : directorFavouriteMoviesArray){
                    directorFavouriteMoviesList.add(token.trim());
                }

                adirector = new Director(directorId,directorFirstName,directorLastName,directorBirthDate,directorGender,directorFavouriteMoviesList);
                directorList.add(adirector);
                id++;
            }




        }catch(Exception e){


        }




    }



}
