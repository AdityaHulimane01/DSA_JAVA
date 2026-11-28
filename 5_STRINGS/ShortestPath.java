public class ShortestPath {
    public static float findShortestPath(String path){
        int x = 0 , y = 0;
        for(int i = 0 ; i < path.length() ; i++){

            if(path.charAt(i) == 'S'){   // South
                y--;
            }
            else if(path.charAt(i) == 'N'){    // North
                y++;
            }
            else if(path.charAt(i) == 'W'){    // West
                x--;
            }
            else
                x++;     // East
        }

        int x2 = x*x;
        int y2 = y*y;
        return (float)Math.sqrt(x2 + y2);
    }
    public static void main(String[] args) {
     String path = "WNEENESENNN";
     System.out.println(findShortestPath(path));
    }
}
