package Series;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Series {
    private String id;
    private String title;
    private String seriesGenre;
    private Map<Integer, Integer> seriesUserRating = new HashMap<>();
    private ArrayList<Season> seasons = new ArrayList<>();

    public Series(String id,String title,String seriesGenre, Map<Integer, Integer> seriesUserRating, ArrayList<Season> seasons ) {
        this.id = id;
        this.title = title;
        this.seriesGenre = seriesGenre;
        this.seriesUserRating = seriesUserRating;
        this.seasons = seasons;
    }


    public float averageUserReviewSeriesCalculation() {
        float userCounter = 0;
        float userRatingAccumulator = 0;
        for (Map.Entry<Integer,Integer> mapElement : seriesUserRating.entrySet()){
            userRatingAccumulator += (float)mapElement.getValue();
            userCounter++;
        }
        return userRatingAccumulator/userCounter;
    }

    public void userRatingAddition(int userID, int movieRating){
        seriesUserRating.put(userID, movieRating);
    }

    public void userSeasonAddition(Season season){
        seasons.add(season);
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
