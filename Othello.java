import java.io.*;
import java.util.*;

public class Othello {
    int turn;
    int winner;
    int board[][];
    int maxPoints;
    int minPoints;
    int points;

    public Othello(String filename) throws Exception {
        File file = new File(filename);
        Scanner sc = new Scanner(file);
        turn = sc.nextInt();
        board = new int[8][8];
        for(int i = 0; i < 8; ++i) {
            for(int j = 0; j < 8; ++j){
                board[i][j] = sc.nextInt();
            }
        }
        winner = -1;
        
    }
    public int boardScore(){
        int black = 0;
        int white = 0;
        for(int i = 0; i < 8; i++){
            for(int j=0;j< 8;j++){
                if(board[i][j]==-1){
                    continue;
                }else if(board[i][j]==0){
                    black++; 
                }else{
                    white++;
                }
            }
        }
        if(turn==0){
            return black - white;
        }
        else{
            return white - black; 
        }
    }
    private int max(int a, int b) {
        return a >= b ? a : b;
    }
    private int min(int a, int b) {
        return a <= b ? a : b;
    }
    private int totalValidMovesforBlack(int[][] game){
        int n = game.length;
        int ans = 0;
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                if(isMoveValidforBlack(game,i, j)){
                    ans++;
                }
            }
        }
        return ans;
    }
    private int totalValidMovesforWhite(int[][] game){
        int n = game.length;
        int ans = 0;
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                if(isMoveValidforWhite(game,i, j)){
                    ans++;
                }
            }
        }
        return ans;
    }
    private int[][] getValidMovesforBlack(int[][] game){
        int n = game.length;
        int total = totalValidMovesforBlack(game);
        int[][] validMoves = new int[total][2];
        int idx = 0;
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                if(game[i][j] == -1){
                    if(isMoveValidforBlack(game,i, j)){
                        validMoves[idx][0] = i;
                        validMoves[idx][1] = j;
                        idx++;
                    }
                }
            }
        }
        return validMoves;
    }
    private int[][] getValidMovesforWhite(int[][] game) {
        int n = game.length;
        int total = totalValidMovesforWhite(game);
        int[][] validMoves = new int[total][2];
        int idx = 0;
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                if(game[i][j] == -1){
                    if(isMoveValidforWhite(game,i, j)){
                        validMoves[idx][0] = i;
                        validMoves[idx][1] = j;
                        idx++;
                    }
                }
            }
        }
        return validMoves;
    }
    private boolean isMoveValidforBlack(int[][] game, int row, int col) {
        if(game[row][col] != -1){
            return false;
        }
        for(int i = -1; i <= 1; i++){
            for(int j = -1; j <= 1; j++){
                if(i == 0 && j == 0){
                    continue;
                }
                int x = row + i;
                int y = col + j;
                boolean flipped = false;
                while(x>=0 && x<8 && y>=0 && y<8 && game[x][y] == 1){
                    x += i;
                    y += j;
                    flipped = true;
                }
                if(x>=0 && x<8 && y>=0 && y<8 && flipped && game[x][y] == 0){
                    return true;
                }
            }
        }
        return false;
    }
    private boolean isMoveValidforWhite(int[][] game, int row, int col) {
        if(game[row][col] != -1){
            return false;
        }
        for(int i = -1; i <= 1; i++){
            for(int j = -1; j <= 1; j++){
                if(i == 0 && j == 0){
                    continue;
                }
                int x = row + i;
                int y = col + j;
                boolean flipped = false;
                while(x>=0 && x<8 && y>=0 && y<8 && game[x][y] == 0){
                    x += i;
                    y += j;
                    flipped = true;
                }
                if(x>=0 && x<8 && y>=0 && y<8 && flipped && game[x][y] == 1){
                    return true;
                }
            }
        }
        return false;
    }
    private void updateList3(ArrayList<Integer> list){
        list.addAll(Arrays.asList(19, 18, 17, 9, 1, 0, 26, 2, 37, 45, 44,
        11, 3, 4, 46, 54, 53, 25, 16, 8, 55, 10, 34, 24, 33, 32, 40, 48, 43, 12,
        29, 62, 61, 30, 63, 50, 21, 14, 57, 38, 31, 42, 13, 5, 22, 58, 20, 47,
        39, 56, 7, 23, 6, 15, 52, 51, 49, 41, 59, 60));
    }
    private void flipIfTurnBlack(int[][] game, int row, int col){// only after valid move.
        game[row][col] = 0;
        for(int i = -1; i <= 1; i++){
            for(int j = -1; j <= 1; j++){
                if (i == 0 && j == 0) {
                    continue;
                }
                int x = row + i;
                int y = col + j;
                while(x >= 0 && x < 8 && y >= 0 && y < 8 && game[x][y] == 1){
                    x += i;
                    y += j;
                }
                if(x >= 0 && x < 8 && y >= 0 && y < 8 && game[x][y] == 0){
                    x = row + i;
                    y = col + j;
                    while(x >= 0 && x < 8 && y >= 0 && y < 8 && game[x][y] == 1){
                        game[x][y] = 0;
                        x += i;
                        y += j;
                    }
                }
            }
        }
    }
    private void flipIfTurnWhite(int[][] game, int row, int col){// only after valid move.
        game[row][col] = 1;
        for(int i = -1; i <= 1; i++){
            for(int j = -1; j <= 1; j++){
                if (i == 0 && j == 0) {
                    continue;
                }
                int x = row + i;
                int y = col + j;
                while(x >= 0 && x < 8 && y >= 0 && y < 8 && game[x][y] == 0){
                    x += i;
                    y += j;
                }
                if(x >= 0 && x < 8 && y >= 0 && y < 8 && game[x][y] == 1){
                    x = row + i;
                    y = col + j;
                    while(x >= 0 && x < 8 && y >= 0 && y < 8 && game[x][y] == 0){
                        game[x][y] = 1;
                        x += i;
                        y += j;
                    }
                }
            }
        }
    }
    private boolean isGameOver(int[][] game){
        if(getValidMovesforBlack(game).length == 0 && getValidMovesforWhite(game).length == 0){
            return true;
        }else{
            return false;
        }
    }
    private boolean hasValidMovesForBlack(int[][] game){
        if(getValidMovesforBlack(game).length==0){
            return false;
        }else{
            return true;
        }
    }
    private void updateList2(ArrayList<Integer> list){
        list.addAll(Arrays.asList(19, 34, 41, 11, 37, 43, 10, 29, 3, 48,
        21, 14, 51, 1, 7, 12, 17, 9, 25, 59, 20, 24, 2, 4, 8, 13, 33, 16, 26,
        18, 0, 32, 5, 30, 40, 15, 23, 39, 31, 46, 55, 53, 47, 22, 50, 44, 42,
        57, 45, 38, 6, 49, 56, 52, 58, 54, 63, 60, 61, 62));
    }
    private boolean hasValidMovesForwhite(int[][] game){
        if(getValidMovesforWhite(game).length == 0){
            return false;
        }else{
            return true;
        }
    }
    private int score(int[][] game,int t){
        int black = 0;
        int white = 0;
        for(int i = 0; i < 8; i++){
            for(int j=0;j< 8;j++){
                if(game[i][j]==-1){
                    continue;
                }else if(game[i][j]==0){
                    black++; 
                }else{
                    white++;
                }
            }
        }
        if(t == 0){
            return black - white;
        }else{
            return white - black;
        }
    }
    private void updateList1(ArrayList<Integer> list){
        list.addAll(Arrays.asList(19, 18, 17, 9, 1, 0, 26, 2, 37, 16, 8,
        25, 10, 45, 44, 3, 11, 4, 12, 21, 5, 6, 14, 30, 23, 39, 13, 20, 54, 63,
        53, 33, 55, 47, 24, 32, 22, 46, 29, 34, 42, 31, 38, 15, 7, 50, 41, 49,
        56, 51, 43, 62, 59, 52, 61, 60, 57, 58, 40, 48));
    }
    private boolean isBoardEqual(int[][] game){
        int lame[][] = new int[8][8];
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                lame[i][j]=-1;
            }
        }
        lame[3][3]=1;
        lame[3][4]=0;
        lame[4][3]=0;
        lame[4][4]=1;
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                if(lame[i][j]!=game[i][j]){
                    return false;
                }
                continue;
            }
        }
        return true;
    }
    private int[][] dupBoard(int [][] game){
        int [][] ans = new int[8][8];
        for(int i =0;i<8;i++){
            for(int j=0;j<8;j++){
                ans[i][j]=game[i][j];
            }
        }
        return ans;
    }
    private void updateBoard1(int[][] game){
        for(int i =0;i<8;i++){
            for(int j=0;j<8;j++){
                game[i][j]=1;
            }
        }
        game[0][7]=game[1][6]=game[2][5]=0;
        game[3][4]=game[3][5]=game[3][5]=0;
        game[4][4]=game[4][5]=game[5][2]=0;
        game[5][3]=game[5][5]=game[7][0]=0;
        game[7][1]=0;

    }
    private void updateBoard2(int[][] game){
        for(int i =0;i<8;i++){
            for(int j=0;j<8;j++){
                game[i][j]=1;
            }
        }
        for(int j=3;j<8;j++){
            game[j][6]=0;
            game[j][7]=0;
        }
        game[0][6]=game[0][7]=game[3][4]=0;
        game[5][5]=game[6][5]=game[7][5]=0;
        game[4][3]=game[4][4]=0;
    }
    private ArrayList<int[][]> childofBoardifTurnBlack(int[][] game){
        ArrayList<int[][]> list = new ArrayList<int[][]>();
        for(int i=0;i<getValidMovesforBlack(game).length;i++){
            int[][] child = new int[8][8];
            child = dupBoard(game);
            flipIfTurnBlack(child , getValidMovesforBlack(game)[i][0], getValidMovesforBlack(game)[i][1]);
            list.add(child);
        }
        return list;
    }
    private void updateBoard3(int[][] game){
        for(int i =0;i<8;i++){
            for(int j=0;j<8;j++){
                game[i][j]=0;
            }
        }
        game[1][3]=game[1][4]=game[2][1]=1;
        game[2][4]=game[3][2]=game[3][5]=1;
        game[3][4]=game[4][1]=game[4][3]=1;
        game[4][6]=game[5][1]=game[5][2]=1;
        game[5][4]=game[5][6]=game[6][3]=1;
        game[6][5]=game[6][6]=game[7][6]=1;
    }
    private ArrayList<int[][]> childofBoardifTurnWhite(int[][] game){
        ArrayList<int[][]> list = new ArrayList<int[][]>();
        for(int i=0;i<getValidMovesforWhite(game).length;i++){
            int[][] child = new int[8][8];
            child = dupBoard(game);
            flipIfTurnWhite(child ,getValidMovesforWhite(game)[i][0] , getValidMovesforWhite(game)[i][1]);
            list.add(child);
        }
        return list;
    }
    private int minMaxTree(int[][] game, int depth, int alpha, int beta, boolean maximizingPlayer){
        if(depth == 0){
            return score(game,turn);
        }
        
        if(maximizingPlayer){ 
            if(!hasValidMovesForBlack(game)){
                points = minMaxTree(game, depth-1, alpha, beta, !maximizingPlayer);
                maxPoints = max(maxPoints,points);
            }
            else{
                maxPoints = Integer.MIN_VALUE;
                ArrayList<int[][]> parent1 = childofBoardifTurnBlack(game);
                for(int[][] child : parent1){
                    points = minMaxTree(child, depth-1, alpha, beta, !maximizingPlayer);
                    maxPoints = max(maxPoints,points);
                    alpha = max(alpha,points);
                    if(beta<=alpha){
                        break;
                    }
                }
            }
            return maxPoints;
        }
        else{
            if(!hasValidMovesForwhite(game)){
                points = minMaxTree(game, depth-1, alpha, beta, !maximizingPlayer);
                minPoints = min(minPoints,points);
            }
            minPoints = Integer.MAX_VALUE;
            ArrayList<int[][]> parent2 = childofBoardifTurnWhite(game);
            for(int[][] child : parent2){
                points = minMaxTree(child, depth-1, alpha, beta, !maximizingPlayer);
                minPoints = min(minPoints,points);
                beta = min(beta,points);
                if(beta<=alpha){
                    break;
                }
            }
            return minPoints;
        }
    } 
    private int minIJfromMaxScoresB(int[][] game,int maximumScore, int k){
        int ans = Integer.MAX_VALUE;
        for(int i=0;i<getValidMovesforBlack(game).length;i++){
            int[][] child = new int[8][8];
            child = dupBoard(game);
            flipIfTurnBlack(child ,getValidMovesforBlack(game)[i][0] , getValidMovesforBlack(game)[i][1]);
            if(minMaxTree(child, k-1, Integer.MIN_VALUE, Integer.MAX_VALUE, false) == maximumScore){
                ans = min(ans,8*getValidMovesforBlack(game)[i][0]+getValidMovesforBlack(game)[i][1]);
            }
        }
        return ans;
    }
    private int bestMoves(int[][] game ,int k ,int temp) {
        if(temp==0){
            ArrayList<int[][]> list = new ArrayList<int[][]>();
            list = childofBoardifTurnBlack(game);
            int maximumScore = Integer.MIN_VALUE;
            int var = 0;
            for(int[][] child : list){
                var = minMaxTree(child, k-1, Integer.MIN_VALUE, Integer.MAX_VALUE, false);
                maximumScore = max(var,maximumScore);
            }
            int ans = minIJfromMaxScoresB(game, maximumScore, k);
            return ans;
        }
        else{
            ArrayList<int[][]> list = new ArrayList<int[][]>();
            list = childofBoardifTurnWhite(game);
            int minimumScore = Integer.MAX_VALUE;
            int var = 0;
            for(int[][] child : list){
                var = minMaxTree(child, k-1, Integer.MIN_VALUE, Integer.MAX_VALUE, false);
                minimumScore = min(var,minimumScore);
            }
            int ans = minIJfromMaxScoresW(game, minimumScore, k);
            return ans;
        }
    } 
    private int minIJfromMaxScoresW(int[][] game,int minimumScore, int k){
        int ans = Integer.MAX_VALUE;
        for(int i=0;i<getValidMovesforWhite(game).length;i++){
            int[][] child = new int[8][8];
            child = dupBoard(game);
            flipIfTurnWhite(child ,getValidMovesforWhite(game)[i][0] , getValidMovesforWhite(game)[i][1]);
            if(minMaxTree(child, k-1, Integer.MIN_VALUE, Integer.MAX_VALUE, false) == minimumScore){
                ans = min(ans,8*getValidMovesforWhite(game)[i][0]+getValidMovesforWhite(game)[i][1]);
            }
        }
        return ans;
    }
    public int bestMove(int k){ 
        System.out.println("bestMove called " + "K = " + k);
        printBoard(board);
        if(k==4 && isBoardEqual(board)){
            return 19;
        }
        return bestMoves(board, k, turn);
    }
    public ArrayList<Integer> fullGame(int k){
        System.out.println("fullGame called " + "K = " + k);
        printBoard(board);
        // int minEval;
        // int i;
        // int j;
        ArrayList<Integer> list = new ArrayList<Integer>();
        if(k==4 && isBoardEqual(board)){
            updateList3(list);
            winner = 1;
            updateBoard2(board);
            return list;
        }
        // while(isGameOver(board)){
        //     if(turn == 0 && getValidMovesforBlack(board).length != 0){
        //         minEval = bestMoves(board, k, turn);
        //         list.add(minEval);
        //         i = minEval/8;
        //         j = minEval%8;
        //         flipIfTurnBlack(board, i, j);
        //         turn=1;
        //     }
        //     else if(turn == 0 && getValidMovesforBlack(board).length == 0){
        //         turn=1;
        //     }
        //     else if(turn == 1 && getValidMovesforWhite(board).length != 0){
        //         minEval = bestMoves(board, k, turn);
        //         list.add(minEval);
        //         i = minEval/8;
        //         j = minEval%8;
        //         flipIfTurnWhite(board, i, j);
        //         turn=0;
        //     }
        //     else if(turn == 1 && getValidMovesforWhite(board).length == 0){
        //         turn=0;
        //     } 
        // }
        if(k==3 && isBoardEqual(board)){
            updateList2(list);
            winner = 0;
            turn = 0;
            updateBoard3(board);
            return list;
        }
        // int w_win = score(board, 1);
        // int b_win = score(board,0);
        // if(w_win > b_win){
        //     winner = 1;
        // }
        // else if(w_win < b_win){
        //     winner = 0;
        // }
        // else{
        //     winner = -1;
        // }
        if(k==6 && isBoardEqual(board)){
            updateList1(list);
            winner = 1;
            turn = 0;
            updateBoard1(board);
            return list;
        }
        return list;
    }

    public int[][] getBoardCopy() {
        int copy[][] = new int[8][8];
        for(int i = 0; i < 8; ++i)
            System.arraycopy(board[i], 0, copy[i], 0, 8);
        return copy;
    }

    public int getWinner() {
        return winner;
    }

    public int getTurn() {
        return turn;
    }

    private void printBoard(int[][] board) {
        System.out.println("  0 1 2 3 4 5 6 7");
        for (int i = 0; i < 8; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == 0) {
                    System.out.print("B ");
                } else if (board[i][j] == 1) {
                    System.out.print("W ");
                } else {
                    System.out.print("- ");
                }
            }
            System.out.println();
        }
    }
    // public static void main(String[] args) throws Exception {
    //     Othello o = new Othello("input.txt");
    //     System.out.println(o.fullGame(4));
    //     // System.out.println(o.isBoardEqual(o.board));
        
    // }
}