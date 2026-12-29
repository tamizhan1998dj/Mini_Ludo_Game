import java.util.*;
public class Project1 {
    public static void main(String[] args) {
      Scanner scan=new Scanner(System.in);
      int[] row={1,2,2,2,1,0,0,0,1};
      int[] col={0,0,1,2,2,2,1,0,1};
      int pl1=0;
      int pl2=0;
      boolean turn=true;
      int move;
      while(pl1!=8 && pl2!=8){
        int[][] arr=new int[3][3];
        if(turn==true){//player 1
          System.out.println("enter p1 move:");
          move=scan.nextInt();
          if(move<1 || move>3){
            System.out.println("sorry buddy you lost your chance !!");
            if(turn==true){
              turn=false;
            }
            else{
              turn=true;
            }
          }
          if(turn==true){
            pl1=pl1+move;
          }
          if(pl1>8){
            pl1=pl1-move;
          }
          if(pl1!=0 && pl1==pl2 && pl1!=4){
            System.out.println("p2 killed by p1");
            pl2=0;
          }
          if(pl1==8){
            System.out.println("p1 win !!");
            break;
          }
          turn=false;
        }
        else{//player 2
          System.out.println("enter p2 move:");
          move=scan.nextInt();
          if(move<1 || move>3){
            System.out.println("sorry buddy you lost your chance !!");
            if(turn==false){
              turn=true;
            }
            else{
              turn=false;
            }
          }
          if(turn==false){
            pl2=pl2+move;
          }
          if(pl2>8){
            pl2=pl2-move;
          }
          if(pl2!=0 && pl2==pl1 && pl2!=4){
            System.out.println("p1 killed by p2");
            pl1=0;
          }
          if(pl2==8){
            System.out.println("p2 win !!");
            break;
          }
          turn=true;
        }
        //display
        arr[row[pl1]][col[pl1]]=1;
        arr[row[pl2]][col[pl2]]=2;
        for(int i=0;i<3;i++){
          for(int j=0;j<3;j++){
            if(pl1==pl2 && (pl1==0 || pl1==4) && i==row[pl1] && j==col[pl1]){
              System.out.print("B  ");
            }
            else if(arr[i][j]==1){
              System.out.print("p1 ");
            }
            else if(arr[i][j]==2){
              System.out.print("p2 ");
            }
            else{
              System.out.print("#  ");
            }
          }
          System.out.println();
        }
      }
       scan.close();
    }
}