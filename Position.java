import java.util.Objects;

public class Position {
    private int row;
    private  int col;

    public Position(int row,int col){
        this.row=row;
        this.col=col;
    }
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof  Position)) return  false;
        Position p = (Position) o;
        return  row == p.row && col ==p.col;
    }
    @Override
    public int hashCode(){
        return Objects.hash(row,col);
    }

     public int getRow(){
        return  row;
     }
     public int getCol(){
        return  col;
     }

}
