package model;
import java.util.ArrayList;
import java.util.List;

public class Board {
    private final int rows;
    private final int cols;
    private final List<Vehicle> vehicles=new ArrayList<>();
    public Board(int rows, int cols)
    {this.rows=rows;
        this.cols=cols;}
    public int getRows()
    {return rows;}
    public int getCols()
    {return cols;}
    public List<Vehicle> getVehicles()
    {return vehicles;}
    public void addVehicle(Vehicle v) {
        if (v.getLength() < 1) {
            throw new IllegalArgumentException("Vehicle length must be at least 1");
        }
        for (Vehicle other : vehicles) {
            if (other.getId().equals(v.getId())) {
                throw new IllegalArgumentException("Duplicate vehicle id: " + v.getId());
            }
        }
        for (int i = 0; i < v.getLength(); i++) {
            int r = v.getRow() + (v.getOrientation() == Orientation.VERTICAL ? i : 0);
            int c = v.getCol() + (v.getOrientation() == Orientation.HORIZONTAL ? i : 0);
            if (!isInside(r, c)) {
                throw new IllegalArgumentException("Vehicle " + v.getId() + " is outside the board");
            }
            if (getVehicleAt(r, c) != null) {
                throw new IllegalArgumentException("Vehicle " + v.getId() + " overlaps another vehicle");
            }
        }
        vehicles.add(v);
    }
    public boolean isInside(int r,int c){
        return r>=0 && r<rows && c>=0 && c<cols;
    }
    public Vehicle getVehicleAt(int r,int c){
        for(Vehicle v:vehicles){
            if(v.getOrientation() == Orientation.HORIZONTAL){
                if(v.getRow()==r && c >= v.getCol() && c < v.getCol()+v.getLength())
                {return v;}
            }else{
                if(v.getCol() == c && r >=v.getRow() && r < v.getRow()+v.getLength()){
                    return v;
                }
            }
        }
        return null;
    }
    public boolean isCellEmpty(int r,int c){
        return isInside(r,c) && getVehicleAt(r, c)==null;
    }
    public void removeVehicle(String id) {
        vehicles.removeIf(v -> v.getId().equals(id));
    }

    public void clear() {
        vehicles.clear();
    }

}
