package Series;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class LoadSeries {

    public static void addSeries(ArrayList<Series> series, String seriesCsv, ArrayList<Season> seasons) {

        FileReader reader = null;
        Series aSerie= null;

        try{
            reader = new FileReader(seriesCsv);
            BufferedReader bfReader = new BufferedReader(reader);
            String basicLine;


            while ((basicLine = bfReader.readLine()) != null) {
                String[] serieInfo = basicLine.split(",");
                String serieID = serieInfo[0].trim();
                String serieTitle = serieInfo[1].trim();
                String serieGenre = serieInfo[2].trim();
                String usersRatingLine = serieInfo[3].trim();


                Map<Integer, Integer> serieUserRating = new HashMap<>();
                for(String token : usersRatingLine.split("\\|")){
                    if(token == null || token.isEmpty()) continue;

                    String[] parts = token.split(":");
                    if(parts.length != 2) continue;
                    int user = Integer.parseInt(parts[0]);
                    int rating = Integer.parseInt(parts[1]);
                    serieUserRating.put(user, rating);
                }
                ArrayList<Season> seasonList = new ArrayList<Season>();

                for(Season s : seasons){
                    if(s.getId().substring(0,4).equals(serieID)){
                        seasonList.add(s);
                    }
                }

                aSerie = new Series(serieID,serieTitle,serieGenre,serieUserRating,seasonList);
                series.add(aSerie);
            }




        }catch(Exception e){
            e.getStackTrace();
        }



    }

}
