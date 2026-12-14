package till.edu.baith08;

public class LandScape {
    private String imageUrl;
    private String landScapeFileName;
    private String landScapeCaption;
    private String location;
    private double rating;
    private String category;
    private String description;
    private boolean isFavorite;

    public LandScape(String imageUrl, String landScapeFileName, String landScapeCaption, String location, double rating, String category, String description) {
        this.imageUrl = imageUrl;
        this.landScapeFileName = landScapeFileName;
        this.landScapeCaption = landScapeCaption;
        this.location = location;
        this.rating = rating;
        this.category = category;
        this.description = description;
        this.isFavorite = false;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getLandScapeFileName() {
        return landScapeFileName;
    }

    public String getLandScapeCaption() {
        return landScapeCaption;
    }

    public String getLocation() {
        return location;
    }

    public double getRating() {
        return rating;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }
}
