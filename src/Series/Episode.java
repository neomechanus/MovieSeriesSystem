package Series;

public class Episode {

    private String id;
    private int length;
    private String episodeDirector;
    private float imdBRating;
    private String mainCharacter;


    public Episode(String id, int length, String episodeDirector, float imdBRating, String mainCharacter) {

        this.id = id;
        this.length = length;
        this.episodeDirector = episodeDirector;
        this.imdBRating = imdBRating;
        this.mainCharacter = mainCharacter;

    }



    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public String getEpisodeDirector() {
        return episodeDirector;
    }

    public void setEpisodeDirector(String episodeDirector) {
        this.episodeDirector = episodeDirector;
    }

    public float getImdBRating() {
        return imdBRating;
    }

    public void setImdBRating(int imdBRating) {
        this.imdBRating = imdBRating;
    }

    public String getMainCharacter() {
        return mainCharacter;
    }

    public void setMainCharacter(String mainCharacter) {
        this.mainCharacter = mainCharacter;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
