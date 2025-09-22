package Series;

import java.util.ArrayList;
import java.util.Map;

public class Season {

    private String id;
    private int seasonReleaseDate;
    private ArrayList<Episode> episodes = new ArrayList<>();

    public Season(String id, int seasonReleaseDate, ArrayList<Episode> episodes) {
        this.id = id;
        this.seasonReleaseDate = seasonReleaseDate;
        this.episodes = episodes;


    }
    public Season(String id, int seasonReleaseDate) {
        this.id = id;
        this.seasonReleaseDate = seasonReleaseDate;
    }


    public void addEpisdoe(Episode episode){
        episodes.add(episode);
    }



    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getSeasonReleaseDate() {
        return seasonReleaseDate;
    }

    public void setSeasonReleaseDate(int seasonReleaseDate) {
        this.seasonReleaseDate = seasonReleaseDate;
    }

    public ArrayList<Episode> getEpisodes() {
        return episodes;
    }

    public void setEpisodes(ArrayList<Episode> episodes) {
        this.episodes = episodes;
    }
}
