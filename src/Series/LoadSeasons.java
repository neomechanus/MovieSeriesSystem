package Series;

import Movies.movie;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class LoadSeasons {

    public static void addSeasons(ArrayList<Season> seasons, String seasonCsvFile,ArrayList<Episode> episodes){

        FileReader reader = null;
        Season aSeason = null;

        try{
            reader = new FileReader(seasonCsvFile);
            BufferedReader bfrReader = new BufferedReader(reader);
            String basicLine;

            while ((basicLine = bfrReader.readLine()) != null) {
                String[] seasonData = basicLine.split(",");
                String seasonId = seasonData[0].trim();
                int seasonReleaseDate = Integer.parseInt(seasonData[1].trim());

                ArrayList<Episode> seasonEpisodes = new ArrayList<Episode>();

                for(Episode e: episodes){
                    if(e.getId().substring(0,6).equals(seasonId)){
                        //System.out.println(seasonId);
                        //System.out.println(e.getId().substring(0,6));
                        seasonEpisodes.add(e);
                    }

                }

                aSeason = new Season(seasonId,seasonReleaseDate,seasonEpisodes);
                seasons.add(aSeason);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }


}
