package com.example.gridlayout;

public class MinesweeperExpert {

    // for minesweeper need 2d arrays
    // one to check where mines are placed, to check if square is flagged,
    // and another to dig
    private boolean[][] mine_locations;
    private boolean[][] location_dug;
    private boolean[][] flagged;
    private int random_mines;

    private boolean game_end;
    private boolean won;


    public void startGame() {
        mine_locations = new boolean[10][10];
        random_mines = 0;
        while (random_mines < 5) {
            // selects random row and column to place mine
            int row = (int) (Math.random() * 10);
            int col = (int) (Math.random() * 10);
            //if no mine is already placed there, put one
            if (!mine_locations[row][col]) {
                mine_locations[row][col] = true;
                random_mines++;
            }
        }
        location_dug = new boolean[10][10];
        flagged = new boolean[10][10];

    }

    public void toggleFlagOrDig(){

    }

    //lots of helpers
    public boolean hasMine(int row, int col) {
        return mine_locations[row][col];
    }
    public boolean isRevealed(int row, int col) {
        return location_dug[row][col];
    }
    public void setRevealed(int row, int col, boolean reveal) {
        location_dug[row][col] = reveal;
    }

    public void setFlag(int row, int col, boolean flag) {
        flagged[row][col] = flag;
    }

    public boolean isFlagged(int row, int col) {
        return flagged[row][col];
    }



    public int getNumber(int row, int col){
        int mines_around = 0;
        //check all squares around it
        for (int i = row-1; i<= row+1; i++){
            for (int j = col-1; j<= col+1; j++){
                if (i == row && j == col) continue;
                if (i >= 0 && i < 10 && j >= 0 && j<10){
                    if (hasMine(i, j)){
                        mines_around++;
                    }
                }
            }
        }
        return mines_around;
    }
}
