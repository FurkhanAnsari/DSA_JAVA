package Recursion;

import java.util.ArrayList;
import java.util.Arrays;

public class Maze {
    public static void main(String[] args) {
//        System.out.println(countpaths(3,3));
//        printpaths("",3,3);
//        System.out.println(pathList("",4,4));
//        System.out.println(printpathsDiangonal("",3,3));
        boolean [][] board = {
                {true,true,true},
                {true,true,true},
                {true,true,true}
        };
//        printpathswithObstacles(board,"",0,0);
//        BacktrackingMaze(board,"",0,0);
        int [][] path =new int[board.length][board[0].length];
        BacktrackingMazepathprint(board,"",0,0,path,1);

    }
    static int countpaths(int r , int c){
        if(r==1 || c ==1){
            return 1;
        }
        int count =0;
        int left = countpaths(r-1,c);
        int right = countpaths(r,c-1);
        return left+right;
    }
    static void printpaths(String p ,int r , int c){
        if(r==1 && c ==1){
            System.out.println(p);
            return;
        }
        if(c >1){
            printpaths(p+'R',r,c-1);
        }
        if(r >1){
            printpaths(p+'D',r-1,c);
        }

    }
    static ArrayList<String> pathList(String p ,int r ,int c){
        if(r==1 && c ==1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if(c>1){
            ans.addAll(pathList(p+'R',r,c-1));
        }
        if(r>1){
            ans.addAll(pathList(p+'D',r-1,c));
        }
        return ans;
    }
    static ArrayList<String> printpathsDiangonal(String p , int r , int c){
        if(r==1 && c ==1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if(c>1 && r>1){
            ans.addAll(printpathsDiangonal(p+'D',r-1,c-1));
        }
        if(c>1){
            ans.addAll(printpathsDiangonal(p+'H',r,c-1));
        }
        if(r>1){
            ans.addAll(printpathsDiangonal(p+'V',r-1,c));
        }
        return ans;
    }
    static void printpathswithObstacles(boolean [][] maze ,String p ,int r , int c){
        if( r == maze.length-1  &&  c == maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(!maze[r][c]){
            return;
        }
        if(r < maze.length-1){
            printpathswithObstacles(maze,p+'D',r+1,c);
        }
        if(c < maze[0].length-1){
            printpathswithObstacles(maze,p+'R',r,c+1);
        }
    }
    static void BacktrackingMaze(boolean [][] maze ,String p ,int r , int c){
        if( r == maze.length-1  &&  c == maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(!maze[r][c]){
            return;
        }
        maze[r][c] = false;//marking visited by making it false
        if(r < maze.length-1){
            BacktrackingMaze(maze,p+'D',r+1,c);
        }
        if(c < maze[0].length-1){
            BacktrackingMaze(maze,p+'R',r,c+1);
        }
        if(r >0){
            BacktrackingMaze(maze,p+'U',r-1,c);
        }
        if(c> 0){
            BacktrackingMaze(maze,p+'L',r,c-1);
        }
        maze[r][c]=true;
    }
    static void BacktrackingMazepathprint(boolean [][] maze ,String p ,int r , int c,int [][]path,int step){
        if( r == maze.length-1  &&  c == maze[0].length-1){
            path[r][c] = step;
            for(int []arr : path){
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();
            return;
        }
        if(!maze[r][c]){
            return;
        }
        maze[r][c] = false;//marking visited by making it false
        path [r][c] = step;
        if(r < maze.length-1){
            BacktrackingMazepathprint(maze,p+'D',r+1,c,path,step+1);
        }
        if(c < maze[0].length-1){
            BacktrackingMazepathprint(maze,p+'R',r,c+1,path,step+1);
        }
        if(r >0){
            BacktrackingMazepathprint(maze,p+'U',r-1,c,path,step+1);
        }
        if(c> 0){
            BacktrackingMazepathprint(maze,p+'L',r,c-1,path,step+1);
        }
        maze[r][c]=true;
        path [r][c] = 0;
    }

}
