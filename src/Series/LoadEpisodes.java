package Series;

import Movies.movie;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;

public class LoadEpisodes {



    public static void addEpisodes(ArrayList<Episode> episodes, String episodeCsvFile) {
        FileReader reader = null;
        Episode aEpisode = null;
        String basicLine;
        String lastEpisodeID;

        try{
            reader = new FileReader(episodeCsvFile);
            BufferedReader bfrReader = new BufferedReader(reader);
            while((basicLine = bfrReader.readLine()) != null){
                String[] episodeInfo = basicLine.split(",");
                String episodeID = episodeInfo[0].trim();
                int episodeLength = Integer.parseInt(episodeInfo[1].trim());
                String episodeDirector = episodeInfo[2].trim();
                float episodeImdbRating = Float.parseFloat(episodeInfo[3].trim());
                String mainCharacter = episodeInfo[4].trim();

                aEpisode = new Episode(episodeID, episodeLength, episodeDirector, episodeImdbRating, mainCharacter);
                episodes.add(aEpisode);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
