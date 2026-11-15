package model;

public class Vehicle {
    private final String id;
    private int row;
    private int col;
    private final int length;
    private final Orientation orientation;
    private final boolean hero;
    private final String owner;
    public Vehicle(String id, int row, int col, int length, Orientation orientation, boolean hero, String owner) {
        this.id = id;
        this.row = row;
        this.col = col;
        this.length = length;
        this.orientation = orientation;
        this.hero = hero;
        this.owner = owner;

    }
    public String getId() {return id;}
    public int getRow(){return row;}
    public int getCol(){return col;}
    public int getLength(){return length;}
    public Orientation getOrientation(){return orientation;}
    public boolean isHero(){return hero;}
    public String getOwner(){return owner;}

    public void setPosition(int row, int col){
        this.row = row;
        this.col = col;
    }
}
