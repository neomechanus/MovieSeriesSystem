package Series;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Series {

    private String title;
    private String seriesGenre;
    private Map<Integer, Integer> seriesUserRating = new HashMap<>();
    private ArrayList<Season> seasons = new ArrayList<>();

    public Series(String title,String seriesGenre, Map<Integer, Integer> seriesUserRating, ArrayList<Season> seasons ) {
        this.title = title;
        this.seriesGenre = seriesGenre;
        this.seriesUserRating = seriesUserRating;
        this.seasons = seasons;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSeriesGenre() {
        return seriesGenre;
    }

    public void setSeriesGenre(String seriesGenre) {
        this.seriesGenre = seriesGenre;
    }


    public Map<Integer, Integer> getSeriesUserRating() {
        return seriesUserRating;
    }

    public void setSeriesUserRating(Map<Integer, Integer> seriesUserRating) {
        this.seriesUserRating = seriesUserRating;
    }

    public int getSeriesUserRating(int userID) {
        return seriesUserRating.get(userID);
    }

    public void setSeriesUserRating(int userID, int userRating) {
        seriesUserRating.put(userID, userRating);
    }

    public ArrayList<Season> getSeasons() {
        return seasons;
    }

    public void setSeasons(ArrayList<Season> seasons) {
        this.seasons = seasons;
    }
}
