package Series;

import java.util.ArrayList;
import java.util.Map;

public class Season {

    private int seasonNumber;
    private int seasonReleaseDate;
    private ArrayList<Episode> episodes = new ArrayList<>();

    public Season(int seasonNumber, int seasonReleaseDate, ArrayList<Episode> episodes) {
        this.seasonNumber = seasonNumber;
        this.seasonReleaseDate = seasonReleaseDate;
        this.episodes = episodes;


    }

    public int getSeasonNumber() {
        return seasonNumber;
    }

    public void setSeasonNumber(int seasonNumber) {
        this.seasonNumber = seasonNumber;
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
