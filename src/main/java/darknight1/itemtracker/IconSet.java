package darknight1.itemtracker;

import java.io.Serializable;

public class IconSet implements Serializable{
    
    private Icon[][] IconsList;
    
    public IconSet(int lines, int columns){
        IconsList = new Icon[lines][columns];
        
        int ID_Count = 0;
        
        for(int x = 0;x < IconsList[0].length; x++){
            for(int y = 0; y < IconsList.length; y++){
                //System.out.println("X: " + x + " |Y: " + y);
                IconsList[x][y] = new Icon(ID_Count, "Check"+String.valueOf(ID_Count));
                ID_Count++;
            }    
        }
    }
}
