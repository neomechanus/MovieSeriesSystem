package Series;

public class Episode {

    private int episodeLength;
    private String episodeDirector;
    private float IMDBRating;
    private String protagonists;


    public Episode(int episodeLength, String episodeDirector, float IMDBRating, String protagonists) {

        this.episodeLength = episodeLength;
        this.episodeDirector = episodeDirector;
        this.IMDBRating = IMDBRating;
        this.protagonists = protagonists;

    }


    public int getEpisodeLength() {
        return episodeLength;
    }

    public void setEpisodeLength(int episodeLength) {
        this.episodeLength = episodeLength;
    }

    public String getEpisodeDirector() {
        return episodeDirector;
    }

    public void setEpisodeDirector(String episodeDirector) {
        this.episodeDirector = episodeDirector;
    }

    public float getIMDBRating() {
        return IMDBRating;
    }

    public void setIMDBRating(int IMDBRating) {
        this.IMDBRating = IMDBRating;
    }

    public String getProtagonists() {
        return protagonists;
    }

    public void setProtagonists(String protagonists) {
        this.protagonists = protagonists;
    }
}
