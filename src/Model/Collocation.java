package Model;

public class Collocation {
    private String lane;

    private int shelf;

    public Collocation(String lane, int shelf) {
        this.lane = lane;
        this.shelf = shelf;
    }

    public String getLane() {
        return lane;
    }

    public void setLane(String lane) {
        this.lane = lane;
    }

    public int getShelf() {
        return shelf;
    }

    public void setShelf(int shelf) {
        this.shelf = shelf;
    }
}
